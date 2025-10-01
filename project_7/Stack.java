/*
 * Author: Simon Lartey
 * Date: 11/21/2024
 * Project: Project 7
 * Description: This interface defines the structure of a generic Stack, 
 *              supporting standard stack operations such as size retrieval, 
 *              peeking at the top item, popping the top item, and pushing 
 *              an item onto the stack.
 * How to run: N/A
 */

public interface Stack<T> {

    /**
     * Returns the number of items in the stack.
     * 
     * @return the number of items in the stack.
     */
    public int size();

    /**
     * Returns the item on the top of the stack.
     * 
     * @return the item on the top of the stack.
     */
    public T peek();

    /**
     * Returns and removes the item on the top of the stack.
     * 
     * @return the item on the top of the stack.
     */
    public T pop();

    /**
     * Adds the given {@code item} to the top of the stack.
     * 
     * @param item the item to be added.
     */
    public void push(T item);
}
