set shell := ["bash", "-euo", "pipefail", "-c"]

typst-fmt:
  if command -v typstyle >/dev/null 2>&1; then \
    typstyle --check .; \
  else \
    echo "typstyle not found; downloading a prebuilt binary..."; \
    install_root="$PWD/.cache/typstyle"; \
    bin="$install_root/bin/typstyle"; \
    mkdir -p "$install_root/bin"; \
    arch="$(uname -m)"; \
    if [[ "$arch" == "arm64" || "$arch" == "aarch64" ]]; then \
      asset="typstyle-aarch64-apple-darwin"; \
    else \
      asset="typstyle-x86_64-apple-darwin"; \
    fi; \
    curl -fsSL -o "$bin" "https://github.com/typstyle-rs/typstyle/releases/latest/download/${asset}"; \
    chmod +x "$bin"; \
    "$bin" --check .; \
  fi

typst-build:
  mkdir -p typst-out
  while IFS= read -r src; do \
    out="typst-out/${src%.*}.pdf"; \
    mkdir -p "$(dirname "$out")"; \
    echo "Compiling $src -> $out"; \
    typst compile --root "$PWD" "$src" "$out"; \
  done < <(git ls-files '*.typ' '*.TYP')

ci: typst-fmt typst-build
