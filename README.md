# circom-dsl

A **domain-specific language (DSL)** for specifying and generating **arithmetic circuits** used in **zero-knowledge proof** protocols, with safe compilation to **Circom**.

The repository combines formal modeling (EMF/Ecore, OCL, FODA), a textual syntax (Xtext), written specification and presentation (Typst), and headless CI checks that keep these artifacts aligned.

## Overview

The goal is to let engineers describe circuits at a higher level of abstraction than raw Circom: signals, types, constraints, sub-circuits, and compiler annotations. The language is designed to enforce safety properties (range checks, constraint operators, visibility rules) through the metamodel and transformations, rather than relying on the user to remember low-level Circom pitfalls.

The solution is structured in three layers (see `spec/spec.typ` for the full specification (in Serbian)):

1. **Abstract syntax (metamodel)**: EMF/Ecore model of circuits, signals, constraint blocks, and related concepts, with OCL constraints for validation.
2. **Concrete syntax (Xtext)**: Textual DSL (`MyDsl.xtext`) that maps to the same Ecore model.
3. **Model transformations**: Generation of valid, safe Circom from the internal representation.

## Repository layout

```
domij-projekat/
├── spec/                          # Written project specification (Typst)
│   ├── spec.typ                   # Main specification document
│   └── FODA/
│       └── FeatureModel.yafm      # Feature model (variability / product lines)
│
├── metamodel/                     # EMF metamodel (Eclipse plugin project)
│   ├── model/
│   │   ├── My.ecore               # Source of truth for domain concepts
│   │   ├── My.genmodel            # EMF generator configuration
│   │   ├── My.aird                # Sirius diagram definitions
│   │   └── Circuit.xmi            # Example instance model (validated in CI)
│   └── src/mymetamodel/           # Java generated from My.ecore (+ OCL Pivot)
│
├── xtext/                         # Xtext DSL (Eclipse plugin projects)
│   └── org.xtext.example.mydsl/   # Grammar, parser, generator stubs
│       └── src/.../MyDsl.xtext    # Concrete syntax definition
│
├── metamodel-validator/           # Headless Maven test suite (CI)
│   └── src/test/java/domij/       # JUnit tests (no Eclipse UI required)
│
├── presentation/                  # A presentation comparing ATL and ETL languages (Typst slides)
│   ├── slides.typ
│   └── refs.bib
│
├── .github/workflows/             # GitHub Actions CI
├── Justfile                       # Local commands mirroring CI
└── LICENSE                        # MIT
```

## Metamodel (`metamodel/`)

The Ecore package `mymetamodel` (`nsURI: mymetamodel1`, prefix `mymm`) defines the core domain:

| Concept | Description |
|--------|-------------|
| `Circuit` | Root program unit: signals, constraint block, sub-circuits, annotations |
| `SubCircuit` | Reusable fragment (cannot be a compilation entry point) |
| `Signal` | Named value with visibility, direction, optional type (`u8`–`u128`, `Boolean`, `Field`, `Bits`, `Array`) |
| `ConstraintBlock` | Container for comparisons, mux expressions, let bindings, sub-circuit calls |
| `Comparison`, `MuxExpression`, `LetBinding`, `SubCircuitCall`, `UnsafeBlock` | Constraint-block statements |
| `Annotation` | Optional curve / hash-function metadata for the compiler |

**OCL constraints** on the metamodel encode safety and consistency rules (e.g. output signals must be public, ordering comparisons require non-`Field` types, sub-circuits cannot nest, unique signal names). These are authored in `My.ecore` and compiled into Java via Eclipse OCL Pivot when you regenerate code in the IDE.

**Generated Java** lives under `metamodel/src/mymetamodel/`. After changing `My.ecore`, regenerate from Eclipse (EMF Generator + OCL) and commit both the `.ecore` and updated Java sources.

**Example model:** `metamodel/model/Circuit.xmi` is a sample circuit loaded and validated in CI.

## Xtext DSL (`xtext/`)

`MyDsl.xtext` defines the textual syntax imported from `metamodel/model/My.ecore`. Example shape:

```text
circuit MyCircuit {
  private in x : u64;
  constrain {
    let y = 42;
    x >= y;
  }
}
```

The `xtext/` tree contains standard Xtext plugin projects (runtime, IDE, UI, tests). These are **Eclipse/PDE projects** — open them in an Eclipse IDE with Xtext and EMF tooling to edit the grammar, run the generator (`GenerateMyDsl.mwe2`), and launch an Eclipse runtime.

> **Note:** Xtext is not compiled in CI today. CI only checks that the grammar stays aligned with `My.ecore` and that key `src-gen` artifacts are present.

## FODA feature model (`spec/FODA/`)

`FeatureModel.yafm` captures language variability (signal types, constraint forms, sub-circuit usage, etc.) and cross-feature constraints (e.g. `MuxExpression IMPLIES Boolean`, `Output IMPLIES Public`). CI checks that the boolean constraint subset is satisfiable and that referenced features are consistent.

## Specification & presentation

| Path | Purpose |
|------|---------|
| `spec/spec.typ` | Full project specification (Serbian) — domain, goals, concepts, syntax examples |
| `presentation/slides.typ` | Presentation slides (ATL vs ETL comparison and related MDSE topics) |
| `presentation/refs.bib` | Bibliography for slides |

Compile locally with [Typst](https://typst.app/) or `just typst-build` (PDFs go to `typst-out/`).

## Validation (`metamodel-validator/`)

A standalone **Maven** module runs JUnit tests without Eclipse. This is what **metamodel CI** executes on every push/PR.

| Test | What it checks |
|------|----------------|
| `MetamodelValidationTest` | All `*.xmi` under `metamodel/model/` load against `My.ecore` and pass EMF/OCL validation |
| `MetamodelGeneratedJavaTest` | Every `EClass`/`EEnum` in `My.ecore` has matching generated `.java` (and `*Impl.java` for classes) |
| `XtextGrammarEcoreAlignmentTest` | `MyDsl.xtext` references only existing metamodel types; grammar imports `My.ecore`; `src-gen` artifacts exist |
| `FodaFeatureModelTest` | FODA feature model constraints are satisfiable (boolean subset) |

**Requirements:** Java 17+, Maven 3.x.

```bash
mvn -f metamodel-validator/pom.xml test
```

The generated metamodel Java is **not** `javac`-compiled in CI (it depends on Eclipse OCL Pivot plugins). The alignment test catches drift after an Ecore refactor without needing the full Eclipse stack.

## Local development

Install [just](https://github.com/casey/just) for convenient recipes (optional but recommended):

```bash
just ci                 # Full local CI: Typst format + build + metamodel tests
just metamodel-ci       # Metamodel / FODA / Java / Xtext alignment only
just typst-fmt          # Check Typst formatting (typstyle)
just typst-build        # Compile all tracked .typ files to typst-out/
just metamodel-validate
just metamodel-java-validate
just xtext-grammar-validate
just foda-validate
```

**Typst formatting:** CI uses `typstyle --check`. To fix formatting locally:

```bash
typstyle --inplace .
```

**Eclipse workflow** (metamodel + Xtext):

1. Import `metamodel/` and `xtext/*` as Eclipse plugin projects.
2. Edit `metamodel/model/My.ecore` (and Sirius diagrams in `My.aird` if needed).
3. Regenerate Java (EMF Generator) and OCL Pivot code.
4. Update `MyDsl.xtext` if concepts renamed; run Xtext generator (`GenerateMyDsl.mwe2`).
5. Update `Circuit.xmi` / FODA / spec if the model shape changed.
6. Run `just metamodel-ci` (or `just ci`) before pushing.

## Continuous integration

Two GitHub Actions workflows run on every push and pull request:

| Workflow | Job | Command / action |
|----------|-----|------------------|
| **Typst CI** | Format | `typstyle --check .` |
| **Typst CI** | Build | `typst compile` on all tracked `*.typ` |
| **Metamodel CI** | Validate | `mvn -f metamodel-validator/pom.xml test` |

Workflow files: `.github/workflows/typst-ci.yml`, `.github/workflows/metamodel-ci.yml`.
