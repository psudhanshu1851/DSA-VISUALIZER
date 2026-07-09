# DSA Visualizer

A modern, dark-themed Java Swing desktop application for visualizing sorting
and searching algorithms in real time. Built with Java 25, Java2D, and a
clean MVC / Strategy / Factory / Observer architecture.

![Dashboard preview](screenshots/dashboard-preview.png)

## Features

- **9 sorting algorithms**: Bubble, Selection, Insertion, Merge, Quick, Heap,
  Shell, Radix, and Counting Sort.
- **4 searching algorithms**: Linear, Binary, Jump, and Interpolation Search.
- **Smooth 60 FPS animation engine** built on a `javax.swing.Timer`, decoupled
  from the algorithms themselves so any strategy can be visualized identically.
- **Color-coded bars**: blue (default), yellow (comparing), red (swapping),
  green (sorted) for sorting; blue/yellow/green/red for searching (default,
  current, found, not found).
- **Array settings**: random, reverse, nearly sorted, duplicate values,
  negative values, and custom (typed) arrays.
- **Full controls**: Generate, Shuffle, Start, Pause, Resume, Reset, Exit,
  array-size slider, speed slider.
- **Dark & Light themes**, toggleable fullscreen, live statistics
  (comparisons, swaps, elapsed time, memory usage, FPS counter).
- **Menu bar**: File (New, Open, Save Screenshot, Exit), Algorithms
  (Sorting/Searching submenus), View (theme, fullscreen), Help (About).
- **JUnit 5 test suite** validating sort/search correctness against
  `java.util.Arrays` on edge cases (empty, single-element, duplicates,
  negatives, reverse/near-sorted input).

## Screenshots

Screenshots live in [`screenshots/`](screenshots). `File → Save Screenshot`
inside the running app will save a PNG of the current visualization to any
folder you choose.

## Requirements

- **Java 25** (JDK) or newer
- **Maven 3.8+**

## Installation & How to Run

```bash
git clone https://github.com/psudhanshu1851/DSA-Visualizer.git
cd DSA-Visualizer

# Build (compiles, and runs the JUnit test suite)
mvn clean install

# Run the desktop app
mvn exec:java
```

Alternatively, after `mvn clean install`, you can run the shaded/executable
jar directly:

```bash
java -jar target/dsa-visualizer.jar
```

## Project Structure

```
DSA-Visualizer/
├── pom.xml
├── README.md
├── .gitignore
├── assets/
│   ├── images/
│   └── animations/
├── screenshots/
└── src/
    ├── main/java/com/dsavisualizer/
    │   ├── App.java                  # Entry point
    │   ├── ui/                       # MainFrame, SidebarPanel, VisualizationPanel, StatusBarPanel
    │   ├── models/                   # ArrayModel, AnimationStep, ElementState, ActionType (MVC "Model")
    │   ├── algorithms/                # SortAlgorithm / SearchAlgorithm strategy interfaces + abstract bases
    │   ├── sorting/                   # 9 concrete sorting strategies
    │   ├── searching/                 # 4 concrete searching strategies
    │   ├── animations/                # AnimationEngine (60 FPS Timer-based playback)
    │   ├── controllers/               # VisualizerController (MVC "Controller")
    │   ├── factories/                 # AlgorithmFactory (Factory pattern)
    │   ├── themes/                    # Theme, DarkTheme, LightTheme
    │   ├── components/                # RoundedButton (custom Java2D Swing component)
    │   └── utils/                     # ArrayGenerator, ArrayMode, VisualizerMode
    └── test/java/com/dsavisualizer/
        ├── SortingAlgorithmsTest.java
        └── SearchingAlgorithmsTest.java
```

## Architecture & Design Patterns

- **MVC**: `models` (data + Observer-based change notification),
  `ui` (view), `controllers` (glue logic).
- **Strategy Pattern**: every sorting/searching algorithm implements a
  common interface (`SortAlgorithm` / `SearchAlgorithm`), so the UI and
  animation engine work identically regardless of which algorithm runs.
- **Factory Pattern**: `AlgorithmFactory` centralizes creation of algorithm
  instances by name, decoupling the UI from concrete algorithm classes.
- **Observer Pattern**: `ArrayModel` notifies registered `ArrayModelListener`s
  whenever the array or statistics change.
- **OOP principles**: abstraction (`AbstractSortAlgorithm` /
  `AbstractSearchAlgorithm` share bookkeeping logic), inheritance, interfaces,
  polymorphism, and encapsulation are used throughout; algorithms only expose
  what they must (`generateSteps`, complexity strings) and never touch Swing.

## Algorithms Included

**Sorting** — Bubble, Selection, Insertion, Merge, Quick, Heap, Shell, Radix,
Counting.

**Searching** — Linear, Binary, Jump, Interpolation (the latter three assume
the array is sorted first; the app sorts automatically when you switch to
one of them).

## Testing

```bash
mvn test
```

`SortingAlgorithmsTest` and `SearchingAlgorithmsTest` run every registered
algorithm against a battery of edge cases and assert the result matches
`java.util.Arrays.sort` / `Arrays.binarySearch`.

## Future Improvements

- Additional algorithms (Tim Sort, Cocktail Shaker Sort, Exponential Search)
- Step-by-step "single-step" mode with a scrub bar
- Graph and tree data-structure visualizations
- Persisting user preferences (theme, last-used algorithm) between sessions
- Exporting an animation as a GIF/MP4

## License

MIT License. See below.

```
MIT License

Copyright (c) 2026 DSA Visualizer Contributors

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to
deal in the Software without restriction, including without limitation the
rights to use, copy, modify, merge, publish, distribute, sublicense, and/or
sell copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in
all copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING
FROM, OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS
IN THE SOFTWARE.
```
