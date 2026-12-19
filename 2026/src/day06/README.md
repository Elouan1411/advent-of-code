# My Strategy for Day 6

## Part 1
First, I found the 4 corners of the graph (a corner is a node that only has 2 neighbors). Then, I used Breadth-First Search (BFS) from each corner to find the node that is at the same distance from all 4 corners of the square.

## Part 2
Since I did not use coordinates in Part 1, I first had to build the grid coordinates from the graph (difficult part):
1. I started from one corner at `(0, 0)` and built the first row of the square. At each step, I picked a neighbor that did not have coordinates yet and had at most 3 neighbors (instead of 4, so I knew it stayed on the edge and did not go inside the grid).
2. Once the first row was complete, I went through the nodes I already knew (row by row) to build the rest of the grid: for each known node, its only neighbor without coordinates had to be right below it, so I gave it its position.
3. After placing all nodes, I tested the possible transformations of the square (rotations and flips, with a translation) to find the one that matched the 3 given reference points. Finally, I applied this transformation to the goal node to get the answer.

## Thoughts
I found this day quite hard, especially finding the strategy to build the coordinates, and it took a long time to code. Maybe I did not find the best solution, especially because my approach for Part 1 did not help me for Part 2.
