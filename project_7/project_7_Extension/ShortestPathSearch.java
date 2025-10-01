/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This class implements a Shortest Path Search algorithm that extends AbstractMazeSearch.
 *              The algorithm incorporates penalties for turns to simulate realistic movement costs,
 *              such as in scenarios like the Micro Mouse game. Priority is given to paths with minimal
 *              distance and fewer turns to determine the optimal path to the target.
 */

import java.util.Comparator;

public class ShortestPathSearch extends AbstractMazeSearch {

    private PriorityQueue<Cell> priorityQueue;

    public ShortestPathSearch(Maze maze) {
        super(maze);
        Comparator<Cell> comparator = new Comparator<Cell>() {

            @Override
            public int compare(Cell cell1, Cell cell2) {
                int costCell1 = calculateCost(cell1);
                int costCell2 = calculateCost(cell2);
                return Integer.compare(costCell1, costCell2);
            }

            private int calculateCost(Cell cell) {
                // Base cost is the Manhattan distance to the target
                int distance = Math.abs(getTarget().getRow() - cell.getRow())
                             + Math.abs(getTarget().getCol() - cell.getCol());

                int turnPenalty = 0;

                if (cell.getPrev() != null) {
                    Cell prev = cell.getPrev();
                    if (prev.getPrev() != null) {
                        // Determine if a turn occurred by checking the direction of movement
                        int dx1 = prev.getRow() - prev.getPrev().getRow();
                        int dy1 = prev.getCol() - prev.getPrev().getCol();
                        int dx2 = cell.getRow() - prev.getRow();
                        int dy2 = cell.getCol() - prev.getCol();

                        if (dx1 != dx2 || dy1 != dy2) {
                            // A turn occurred, apply a penalty
                            turnPenalty = 10; // Adjust this value as needed
                        }
                    }
                }

                return distance + turnPenalty;
            }
        };

        this.priorityQueue = new Heap<>(comparator, false);
    }

    @Override
    public Cell findNextCell() {
        return this.priorityQueue.poll();
    }

    @Override
    public void addCell(Cell next) {
        this.priorityQueue.offer(next);
    }

    @Override
    public int numRemainingCells() {
        return this.priorityQueue.size();
    }

    @Override
    public void updateCell(Cell next) {
        this.priorityQueue.updatePriority(next);
    }
}
