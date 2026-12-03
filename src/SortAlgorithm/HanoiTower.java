package SortAlgorithm;

import Stack.Stack;

public class HanoiTower {

    /**
     * solve hanoi tower and transfer element from source into destination.
     * @param discs the number of all discs or elements in the first source stack.
     * @param source the source of the element. shouldn't be empty.
     * @param destination the Stack that elements going into.
     * @param auxiliary help for transfer.
     */
    public static void solve(int discs,
                             Stack<Integer> source,
                             Stack<Integer> destination,
                             Stack<Integer> auxiliary) {

        if (discs == 1) {
            destination.push(source.pop());
            return;
        }

        solve(discs - 1, source, auxiliary, destination);

        destination.push(source.pop());

        solve(discs - 1, auxiliary, destination, source);
    }
}