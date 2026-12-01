# Cellular Automata in Scala

Generic 2D cellular automata library and live visualizer, written in Scala 3.

The core is typed and pluggable: swap rules, neighborhoods, boundary conditions, and board initializers without changing the simulator. A ScalaFX app lets you run demos interactively.

## Features

- **Rules**: Conway’s Game of Life, parity, diffusion (`Double`)
- **Neighborhoods**: Moore, von Neumann
- **Boundaries**: periodic, fixed-value
- **Initializers**: random, centered square
- **UI**: ScalaFX view with color maps, rule/size controls, pause/resume

## Requirements

- JDK 17+ (JavaFX via ScalaFX)
- [sbt](https://www.scala-sbt.org/) 1.x

## Run

```bash
sbt run
```

Opens a window with a control bar (rule, board size, Start/Pause). Default: **Parity**, Moore neighborhood, periodic boundaries, centered square seed, 256×256 cells (3 px each).

| Key / control | Action |
|---------------|--------|
| **Start** | Apply selected rule/size and run |
| **Pause** | Freeze simulation |
| Space | Pause / resume |
| R | Re-initialize the board |

## Test

```bash
sbt test
```

## Project layout

```
src/main/scala/
  Core/     # Board, CA engine, rules, neighborhoods, boundaries
  view/     # Color maps and rendering helpers
  ui/       # ScalaFX application
  Main.scala
src/test/scala/
  Core/     # Unit tests (munit)
```

## Library usage

```scala
import Core.*

val ca = CellularAutomata[Int](
  xSize = 64,
  ySize = 64,
  neighborhood = MooreNeighborhood(),
  rule = ConwayRule(),
  boundaryCondition = PeriodicBoundaryCondition[Int](),
  initializer = SquareInitializer(1, 8),
  initial = 0
)
ca.init()
ca.evolve(100)
val grid: Array[Array[Int]] = ca.snapshot()
```

Custom rules implement `Rule[T]`; custom neighborhoods implement `Neighborhood`.

## Build

```bash
sbt compile
sbt "scalafmtCheckAll"
```

## License

[GNU General Public License v3.0](LICENSE) or later.
Copyright (C) 2025–2026 Daniel Lagrava.
