# CacheLab – CPU Cache Simulator and Performance Analyzer

A Java-based CPU cache simulator that implements **FIFO (First-In, First-Out)** and **LRU (Least Recently Used)** cache replacement policies. It compares their performance across different memory access patterns using cache performance metrics.

## Features

- Simulates cache memory with configurable capacity.
- Implements FIFO and LRU cache replacement policies.
- Tracks cache hits, misses, and evictions.
- Calculates Hit Ratio and Miss Ratio.
- Calculates Average Memory Access Time (AMAT).
- Generates four types of memory access workloads:
  - Sequential
  - Random
  - Repeated
  - Locality-based
- Compares FIFO and LRU performance side by side.
- Handles invalid inputs and zero-access workloads.

## Project Structure

```text
CacheLab/
├── src/
│   ├── Cache.java
│   ├── CacheSimulator.java
│   ├── ComparisonRunner.java
│   ├── FIFOPolicy.java
│   ├── LRUPolicy.java
│   ├── Main.java
│   ├── ReplacementPolicy.java
│   └── WorkloadGenerator.java
├── README.md
└── .gitignore
```

## Performance Metrics

| Metric            | Description                                    |
|-------------------|------------------------------------------------|
| Cache Hits        | Number of memory accesses found in cache       |
| Cache Misses      | Number of memory accesses not found in cache   |
| Evictions         | Number of blocks removed from a full cache     |
| Hit Ratio         | Hits / Total Accesses                          |
| Miss Ratio        | Misses / Total Accesses                        |
| AMAT              | Hit Time + (Miss Ratio × Miss Penalty)         |

AMAT is calculated using configurable illustrative parameters (default: hit time = 1 ns and miss penalty = 100 ns). These values are for simulation purposes, not measurements of actual hardware.

## Technologies Used

- Java
- Object-Oriented Programming
- Java Collections Framework
- Data Structures: Queue, LinkedList, ArrayList

## How to Run

**Prerequisite:** Java JDK installed.

1. Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/CacheLab.git
```

2. Navigate to the project directory:

```bash
cd CacheLab
```

3. Compile the source files:

```bash
javac src/*.java
```

4. Run the application:

```bash
java -cp src Main
```

## Example Output

```text
========== CACHE MEMORY COMPARISON ==========

Workload access: 5
Cache capacity: 2

METRIC             FIFO            LRU
Hits               2               1
Misses             3               4
Evictions          1               2
Hit Ratio          0.4000          0.2000
Miss Ratio         0.6000          0.8000
AMAT               61.00           81.00

=============================================
```

## Learning Outcomes

- Understanding cache memory behavior and replacement strategies.
- Implementing FIFO and LRU using Java data structures.
- Applying object-oriented design through interfaces and classes.
- Analyzing cache performance using hit/miss statistics.
- Understanding the impact of memory access patterns on cache performance.

## Future Enhancements

- Support for additional replacement policies such as LFU.
- Configurable cache hit time and miss penalty through user input.
- Graphical performance visualization.
- Multi-level cache simulation (L1/L2).

---

**Status:** Core simulation and FIFO/LRU comparison implemented.