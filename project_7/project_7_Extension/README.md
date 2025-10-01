This project contains two extensions to enhance the functionality of the Maze Search algorithms:

Realistic Path Search: Simulates realistic movement through a maze by accounting for the number of steps required to navigate between cells.
Shortest Path Search: Implements a pathfinding algorithm that prioritizes paths with minimal distance and fewer turns, incorporating penalties for direction changes.
How to Run.
Compile the .java files using javac.
Running Realistic Path Search:

Execute RealisticPathSearchTest:
javac RealisticPathSearchTest.java && java RealisticPathSearchTest
The output will display the average number of realistic steps taken by DFS, BFS, and A* algorithms.
Running Shortest Path Search:




Execute ShortestPathSearchRunner:
javac ShortestPathSearchRunner.java && java ShortestPathSearchRunner
The output will display the shortest path found, including step-by-step details of the cells traversed.