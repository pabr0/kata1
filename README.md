# Kata 1 · Getting Started with IntelliJ IDEA and Git Workflow

Software Engineering 2 · School of Computer Engineering (ULPGC)

Pablo Campos Rico

## Goal

A Java micro-project to practise the everyday use of IntelliJ IDEA (create, run, navigate, debug and refactor) and the basic Git/GitHub workflow (`develop` → `master` → push). The domain is a `Person` class that computes two derived values: **age** and **BMI**.

## Structure

```text
kata1/
├── pom.xml
├── .gitignore
└── src/main/java/
    ├── Main.java                      # Entry point: only orchestrates the example
    └── software/ulpgc/
        └── Person.java                # Domain class
```

- **Base package:** `software.ulpgc`.
- **`Person`** (`record`): private, immutable fields `name`, `birthday`, `weigh`, `high`.
    - `age()`: years elapsed from `birthday` to today.
    - `imc()`: body mass index = `weight / height²`.
- **`Main`**: creates a `Person`, calls its methods and prints the results to the console.

Expected output (age depends on the current date):

```text
26
27.70083102493075
```

Commits:

| Commit | Description |
|---|---|
| `project created and configurated` | Maven project setup |
| `class person finished` | `Person` implementation |
| `example Main created` | `Main` orchestrating the example |
| `docs: add README` | Documentation |

## Video

▶ [Watch the video](https://youtu.be/las_KGJYuSQ)
