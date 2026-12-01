# Contributing

Bug reports, ideas, and pull requests are welcome.

## Setup

1. Install JDK 17+ and sbt.
2. Clone the repo and run `sbt test`.
3. Format before committing: `sbt scalafmtAll`.

## Guidelines

- Keep changes focused; match existing Scala 3 style.
- Prefer extending `Rule`, `Neighborhood`, `BoundaryCondition`, or `BoardInitializer` over one-off forks of the engine.
- Add or update munit tests for core behavior changes.
- Do not commit secrets, IDE metadata, or `target/`.

## License

By contributing, you agree your work is licensed under the [GNU GPL v3](LICENSE) (or later), same as the rest of the project.
