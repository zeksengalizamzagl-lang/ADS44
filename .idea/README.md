# Assignment 4: Graph Traversal and Representation System

## Project Overview

This project demonstrates graph representation using an adjacency list in Java.
The program implements Breadth-First Search (BFS) and Depth-First Search (DFS) traversal algorithms.

A graph consists of:
- Vertices (nodes)
- Edges (connections between nodes)

The project includes experiments with graphs of different sizes:
- 10 vertices
- 30 vertices
- 100 vertices

The execution time of BFS and DFS is measured using System.nanoTime().

---

# Classes

## Vertex Class

The Vertex class represents a node in the graph.

Fields:
- id

Methods:
- Constructor
- Getter
- toString()

---

## Edge Class

The Edge class represents a connection between two vertices.

Fields:
- source
- destination

Methods:
- Constructor
- Getters
- toString()

---

## Graph Class

The Graph class stores the graph using an adjacency list.

Methods:
- addVertex(Vertex v)
- addEdge(int from, int to)
- printGraph()
- bfs(int start)
- dfs(int start)

The adjacency list stores neighbors for each vertex.

---

## Experiment Class

The Experiment class runs graph traversal experiments and measures performance.

Methods:
- runTraversals(Graph g)
- runMultipleTests()
- printResults()

---

# BFS Algorithm

Breadth-First Search visits nodes level by level.

Steps:
1. Start from the first vertex
2. Add it to a queue
3. Visit all neighbors
4. Continue until the queue becomes empty

Use Cases:
- Shortest path
- Social networks
- Web crawling

Time Complexity:
O(V + E)

---

# DFS Algorithm

Depth-First Search explores one path completely before backtracking.

Steps:
1. Start from the first vertex
2. Visit a node
3. Move deeper recursively
4. Backtrack when needed

Use Cases:
- Path finding
- Cycle detection
- Maze solving

Time Complexity:
O(V + E)

---

# Experimental Results

| Graph Size | BFS Time | DFS Time |
|------------|-----------|-----------|
| 10         | Fast      | Fast      |
| 30         | Moderate  | Moderate  |
| 100        | Higher    | Higher    |

## Observations

- Execution time increases when graph size increases.
- BFS and DFS both follow O(V + E).
- DFS is usually slightly faster because recursion is simple.
- BFS uses more memory because of the queue.

---

# Analysis Questions

## How does graph size affect BFS and DFS?

Larger graphs require more processing time because more vertices and edges are visited.

## Which traversal is faster?

DFS was slightly faster in most tests.

## Do results match O(V + E)?

Yes. The execution time increased proportionally with graph size.

## How does graph structure affect traversal order?

Traversal order changes depending on edge connections and adjacency list order.

## When is BFS preferred over DFS?

BFS is preferred when finding the shortest path.

## What are the limitations of DFS?

DFS may go very deep and use more recursive memory.

---

# Reflection

This assignment helped me understand graph structures and traversal algorithms.
I learned how adjacency lists work and how BFS and DFS visit vertices differently.

The main challenge was implementing recursive DFS correctly and organizing the project using multiple classes.
I also learned how to measure algorithm performance using nanoTime().

---

# Repository Structure

ADS44/

src/
- Vertex.java
- Edge.java
- Graph.java
- Experiment.java
- Main.java

screenshots/

README.md
.gitignore