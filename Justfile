set shell := ["bash", "-euo", "pipefail", "-c"]

mvn-validator *ARGS:
  if command -v mvn >/dev/null 2>&1; then \
    mvn -f metamodel-validator/pom.xml --no-transfer-progress {{ARGS}}; \
  else \
    echo "mvn not found. Install Maven (or add mvnw) to run metamodel validation locally."; \
    exit 1; \
  fi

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

# Mirrors .github/workflows/typst-ci.yml + metamodel-ci.yml.
ci: typst-fmt typst-build metamodel-ci

# Mirrors .github/workflows/metamodel-ci.yml (XMI, generated Java, Xtext grammar, FODA).
metamodel-ci:
  just mvn-validator test

validate-all: metamodel-ci

metamodel-validate:
  just mvn-validator -Dtest=domij.metamodel.MetamodelValidationTest test

metamodel-java-validate:
  just mvn-validator -Dtest=domij.metamodel.MetamodelGeneratedJavaTest test

xtext-grammar-validate:
  just mvn-validator -Dtest=domij.metamodel.XtextGrammarEcoreAlignmentTest test

foda-validate:
  just mvn-validator -Dtest=domij.foda.FodaFeatureModelTest test
