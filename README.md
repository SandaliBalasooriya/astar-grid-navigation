# Custom Pathfinding Algorithm for Autonomous Robot Navigation

A Java implementation of a custom A* pathfinding algorithm designed for autonomous robot navigation in obstacle-rich grid environments. Built for CM1602 – Data Structures and Algorithms for Artificial Intelligence at IIT in collaboration with Robert Gordon University.

## Overview

The system simulates a robot navigating from a start position to a goal on a configurable grid. It supports both manual data entry and file-based input, handles linear and diagonal movement, and visualizes the path directly in the console. The algorithm correctly identifies when no path exists due to obstacles fully blocking the route.

## How it works

The grid is represented as a 2D array where each cell is either empty, an obstacle, or part of the path. The A* algorithm maintains a priority queue of nodes ordered by fCost, which combines the actual path cost from the start (gCost) and the Manhattan Distance heuristic estimate to the goal (hCost). A HashMap tracks the cheapest path to each node and reconstructs the route using a LinkedList once the goal is reached.

Diagonal movement is supported with a higher cost (14) compared to orthogonal movement (10) to reflect realistic distance. The heuristic is admissible and consistent, so the algorithm always finds the shortest available path without unnecessary exploration.

## Data structures used

- **2D Array** for grid representation
- **Enumerations** for cell types and robot directions
- **PriorityQueue** for open set management ordered by fCost
- **HashMap** for path tracking and gScore storage
- **LinkedList** for path reconstruction in reverse from goal to start
- **ArrayList** for managing neighboring nodes during exploration

## Input modes

The program accepts input in two ways. Manual entry prompts for grid dimensions, start and goal positions, and obstacle coordinates through the console. File input reads the same configuration from a text file, which is useful for repeatable test scenarios.

## Test coverage

15 test plans were executed covering empty grids, single and multiple obstacle avoidance, edge and corner navigation, fully blocked grids, minimum path verification, dynamic obstacle placement, start/goal swapping, non-square grids, immediate obstacles, paths adjacent to obstacles, enclosed goals, invalid inputs, and external file loading. All core scenarios passed.

## Grid legend

```
S  Start position
G  Goal position
X  Obstacle
*  Path taken
   Empty cell
```

## Author

Sandali Balasooriya - AI & Data Science undergraduate at IIT  
[LinkedIn](https://www.linkedin.com/in/sandalibalasooriya) 