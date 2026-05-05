set shell := ["bash", "-euo", "pipefail", "-c"]

typst-fmt:
  typstyle --check .

typst-build:
  mkdir -p typst-out
  while IFS= read -r src; do \
    out="typst-out/${src%.*}.pdf"; \
    mkdir -p "$(dirname "$out")"; \
    echo "Compiling $src -> $out"; \
    typst compile --root "$PWD" "$src" "$out"; \
  done < <(git ls-files '*.typ' '*.TYP')

ci: typst-fmt typst-build
