[Uploading README-DataStructureAndAlgorithm.md…]()
# Data Structures and Algorithms (Java)

Hand-written implementations of classic data structures and algorithms in plain Java, built for a **Data Structures and Algorithms** university course. Everything is written from scratch so the focus stays on how each structure works internally.

> **Status:** work in progress. The repository currently contains **generic linked lists** (singly and doubly linked), a **stack**, a **queue**, an **infix to postfix converter**, the **Tower of Hanoi** solver, and **merge sort**. More structures and algorithms will be added as the course continues.

---

## Table of Contents

- [What is inside](#what-is-inside)
- [Project structure](#project-structure)
- [Requirements and how to compile](#requirements-and-how-to-compile)
- [Singly Linked List](#singly-linked-list)
- [Doubly Linked List](#doubly-linked-list)
- [Stack](#stack)
- [Queue](#queue)
- [Infix to Postfix](#infix-to-postfix)
- [Tower of Hanoi](#tower-of-hanoi)
- [Merge Sort](#merge-sort)
- [Complexity summary](#complexity-summary)
- [Usage example](#usage-example)
- [Known issues](#known-issues)
- [Roadmap](#roadmap)

---

## What is inside

| Structure / algorithm | Class | Idea |
|---|---|---|
| Singly linked list | `LinkedList.LinkedList<T>` | Nodes linked in one direction, with `head` and `tail` pointers |
| Doubly linked list | `LinkedList.LinkedList2way<T>` | Nodes linked in both directions, so traversal can also go backward |
| Stack | `Stack.Stack<T>` | LIFO (last in, first out), backed by an `ArrayList` |
| Queue | `Queue.Queue` | FIFO (first in, first out), backed by a fixed-size array |
| Expression converter | `Stack.InfixToPostfix` | Converts infix expressions to postfix and evaluates them using a stack |
| Tower of Hanoi | `SortAlgorithm.HanoiTower` | Recursive puzzle solver that moves discs between three stacks |
| Merge sort | `SortAlgorithm.MergeSort` | Divide-and-conquer sorting of a list of integers |

## Project structure

```
src/
|-- LinkedList/
|   |-- LinkedList.java        # generic singly linked list
|   `-- LinkedList2way.java    # generic doubly linked list
|-- Queue/
|   `-- Queue.java             # array-based queue
|-- SortAlgorithm/
|   |-- HanoiTower.java        # Tower of Hanoi solver
|   `-- MergeSort.java         # merge sort for List<Integer>
`-- Stack/
    |-- Stack.java             # generic stack
    `-- InfixToPostfix.java    # infix -> postfix conversion and evaluation
```

Each folder is a Java package with the same name. The singly linked list uses `Stack` to reverse itself, `InfixToPostfix` uses it to hold operators and operands, and `HanoiTower` uses three stacks as the three pegs.

## Requirements and how to compile

- **JDK 21 or newer.** `Stack.java` and `MergeSort.java` use `getFirst()`, `removeFirst()`, `getLast()`, and `removeLast()` on lists, which were added in Java 21.
- The project has no `main` method. It is a library of data structures, so you use it from your own class or from tests.

Compile from the project root:

```bash
# Linux / macOS
javac -d out src/*/*.java

# Windows (cmd)
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
```

You can also open the `src` folder in IntelliJ IDEA and mark it as the sources root.

## Singly Linked List

A linked list stores elements in separate **nodes** instead of one block of memory. Each node holds its data and a reference to the next node, so inserting or removing does not require shifting other elements, but reaching the n-th element means walking through the list. `LinkedList.LinkedList<T>` is **generic**: a `LinkedList<String>` holds only strings and the compiler checks it. It keeps both a `head` and a `tail` reference, so adding at either end is quick. The `Node` class is private and hidden from users.

| Method | Description |
|---|---|
| `LinkedList()` | Creates an empty list |
| `LinkedList(T data)` | Creates a list that starts with one node |
| `insertEnd(value)` | Appends a node at the end (uses `tail`, so no traversal is needed) |
| `insertBeginning(value)` | Adds a node before the current head |
| `deleteNode(value)` | Removes the first node equal to `value` (uses `Objects.equals`, so `null` values work too). Returns `true` if something was removed |
| `searchNode(value)` | Returns `true` if the value exists in the list |
| `printList()` | Prints every element from first to last |
| `printReverse()` | Reverses the list, prints it, then reverses it back |
| `reverseList()` | Reverses the list in place by pushing all nodes onto a stack and relinking them in pop order |

Both inserting methods and `deleteNode` handle the empty-list case, so you can delete every element and keep using the list.

## Doubly Linked List

`LinkedList.LinkedList2way<T>` adds a `previous` reference to every node. That costs a little more memory per node, but it lets you walk backward from the tail and unlink a node without tracking the node before it.

| Method | Description |
|---|---|
| `LinkedList2way()` | Creates an empty list |
| `LinkedList2way(T value)` | Creates a list that starts with one node |
| `insertEnd(value)` / `insertBeginning(value)` | Constant-time insertion at either end, including into an empty list |
| `deleteNode(value)` | Finds the first matching node, then unlinks it and updates `head` or `tail` when needed. Returns `true` on success |
| `printList()` | Forward traversal |
| `printReverse()` | Backward traversal from the tail, without modifying the list |

## Stack

A stack works like a pile of plates: you can only add or remove at the top, so the last element added is the first one removed (**LIFO**, last in, first out). `Stack.Stack<T>` is generic, so a `Stack<Integer>` only accepts integers. The end of the internal `ArrayList` is the top of the stack.

| Method | Description |
|---|---|
| `push(value)` | Adds an element on top |
| `pop()` | Removes and returns the top element (throws `NoSuchElementException` if the stack is empty) |
| `peek()` | Returns the top element without removing it (throws `ArrayIndexOutOfBoundsException` if empty) |
| `isEmpty()` | Tells whether the stack is empty |

## Queue

A queue works like a line of people: the first element added is the first one removed (**FIFO**, first in, first out). `Queue.Queue` stores its elements in a fixed-size `Object[]`. The field `first` points to the next element that will leave, and `last` points to the next free slot. When `first == last` the queue is empty, and when `last` reaches the array length it is full.

| Method | Description |
|---|---|
| `Queue(int capacity)` | Creates a queue that can accept `capacity` elements |
| `enqueue(value)` | Adds an element at the end. Throws `IllegalStateException("queue is full")` when there is no space left |
| `dequeue()` | Removes and returns the first element. Throws `IllegalStateException("queue is empty")` on an empty queue |
| `pick()` | Returns the first element without removing it (what many textbooks call `peek`). Throws on an empty queue |

## Infix to Postfix

People write math in **infix** form (`2+3*4`), where the operator sits between its operands. **Postfix** form (`234*+`) puts the operator after its operands, which needs no parentheses and no precedence rules to evaluate: a program reads left to right, pushes numbers on a stack, and each operator takes the top two numbers. `Stack.InfixToPostfix` implements the conversion with the **shunting-yard** idea.

| Method | Description |
|---|---|
| `precedence(char)` | Returns the priority of an operator: `2` for `*` and `/`, `1` for `+` and `-`, `-1` for anything else |
| `isOperator(char)` | Tells whether a character is an operator |
| `toPostfix(String infix)` | Converts an infix expression to postfix. Accepts letters, digits, `+ - * /`, and parentheses. Throws `IllegalArgumentException` for an empty expression, an invalid character, or an unclosed `(` |
| `calculate(String infix)` | Converts the expression to postfix, evaluates it with a stack, and returns the integer result |

How the conversion works: operands go straight to the output; an operator waits on the stack until no operator of higher or equal priority stands above it; `(` is pushed and `)` pops operators back to the matching `(`. All methods are package-private (no `public`), so they are called from code inside the `Stack` package, for example a test class placed there.

## Tower of Hanoi

The Tower of Hanoi is a classic puzzle with three pegs and a pile of discs of different sizes, stacked with the largest at the bottom. The goal is to move the whole pile to another peg, moving one disc at a time and never placing a larger disc on a smaller one. It is the standard example of **recursion** (a method that solves a problem by calling itself on a smaller version of the same problem).

`SortAlgorithm.HanoiTower.solve(discs, source, destination, auxiliary)` uses three `Stack<Integer>` objects as the three pegs, where a bigger number means a bigger disc. To move `n` discs from the source to the destination:

1. Move the top `n - 1` discs from the source to the auxiliary peg (a recursive call).
2. Move the largest disc from the source to the destination.
3. Move the `n - 1` discs from the auxiliary peg onto the destination (another recursive call).

The recursion stops at the **base case**: with one disc, it is moved directly. The puzzle takes exactly `2^n - 1` moves, so the running time grows exponentially.

| Parameter | Meaning |
|---|---|
| `discs` | How many discs to move from the top of the source stack |
| `source` | The stack holding the discs, largest at the bottom. It must not be empty |
| `destination` | The stack the discs are moved onto |
| `auxiliary` | The spare stack used as a helper |

## Merge Sort

Merge sort is a **divide-and-conquer** algorithm: it splits a problem into smaller pieces, solves each piece, and combines the answers. To sort a list, it cuts the list in half, sorts each half by calling itself (recursion), and then **merges** the two sorted halves into one sorted list by repeatedly taking the smaller of the two front elements. A list with zero or one element is already sorted, which is the stopping case of the recursion.

`SortAlgorithm.MergeSort` sorts a `List<Integer>` in ascending order.

| Method | Description |
|---|---|
| `sort(List<Integer> list)` | Public and static. Returns a new sorted list and leaves the original list unchanged (a list with at most one element is returned as is) |
| `mergeArray(first, second)` | Private helper that merges two already sorted lists into one sorted list |

Good to know: the sort is **stable**. Equal numbers keep their original relative order, because the merge takes from the first list when the two front elements are equal (`<=`). By design merge sort runs in O(n log n) time and uses O(n) extra memory; see [Known issues](#known-issues) for how this implementation behaves on large lists.

## Complexity summary

| Operation | Singly list | Doubly list | Stack | Queue |
|---|---|---|---|---|
| Insert at end / push / enqueue | O(1) | O(1) | O(1) amortized | O(1) |
| Insert at beginning | O(1) | O(1) | n/a | n/a |
| Delete by value | O(n) | O(n) to find, O(1) to unlink | n/a | n/a |
| Remove (pop / dequeue) | n/a | n/a | O(1) | O(1) |
| Search | O(n) | O(n) | n/a | n/a |
| Reverse | O(n) time, O(n) extra space (uses a stack) | Printing backward is O(n) with no extra space | n/a | n/a |

`toPostfix` and `calculate` run in O(n) for an expression of length n. `HanoiTower.solve` makes `2^n - 1` moves, so it runs in O(2^n) time and uses O(n) space for the recursion. Merge sort is O(n log n) in time and O(n) in extra space by design (see the note about `removeFirst()` in Known issues).

## Usage example

```java
import LinkedList.LinkedList;
import LinkedList.LinkedList2way;
import Queue.Queue;
import SortAlgorithm.HanoiTower;
import Stack.Stack;
import SortAlgorithm.MergeSort;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();   // empty list
        list.insertEnd("B");
        list.insertBeginning("A");
        list.insertEnd("C");
        list.printList();        // A B C (one per line)
        list.reverseList();
        list.printList();        // C B A
        list.deleteNode("B");    // returns true

        LinkedList2way<Integer> two = new LinkedList2way<>(1);
        two.insertEnd(2);
        two.insertEnd(3);
        two.printReverse();      // 3 2 1

        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        System.out.println(stack.pop());     // 2

        Queue queue = new Queue(3);
        queue.enqueue("x");
        queue.enqueue("y");
        System.out.println(queue.dequeue()); // x

        // Tower of Hanoi with 3 discs: move them from peg a to peg c
        Stack<Integer> a = new Stack<>(), b = new Stack<>(), c = new Stack<>();
        for (int disc = 3; disc >= 1; disc--) {
            a.push(disc);                    // 3 (largest) ends up at the bottom
        }
        HanoiTower.solve(3, a, c, b);
        System.out.println(c.pop());         // 1 (smallest disc is on top)

        List<Integer> sorted = MergeSort.sort(List.of(5, 2, 9, 1));
        System.out.println(sorted);          // [1, 2, 5, 9]
    }
}
```

## Known issues

This is a learning project. These behaviors were checked by compiling and running the code.

- **`MergeSort` is much slower than it should be on large lists.** The merge step calls `removeFirst()` on an `ArrayList`, and every call shifts all remaining elements one place to the left, so one removal costs O(n) instead of O(1). In a test, sorting 400,000 random integers took about 6.8 seconds, while `Collections.sort` needed about 0.1 seconds. A merge that walks both lists with two index variables (`i` and `j`) instead of removing elements sorted the same input in about 0.2 seconds with identical results.
- `MergeSort` works only on `List<Integer>` (not generic) and throws a `NullPointerException` if the list contains `null`.
- The folder and package for `HanoiTower` is named `SortAlgorithm`, although the Tower of Hanoi is a recursion puzzle and not a sorting algorithm. A name such as `Recursion` or `Algorithms` would describe it better.
- A closing parenthesis without an opening one (`1+2)`) throws `NoSuchElementException` instead of the `IllegalArgumentException` used for the other input errors.
- `calculate` supports only single-digit numbers and integer division. Letters are accepted by `toPostfix`, but `calculate` reads them as numbers (`a` becomes 10).
- `Stack.peek()` throws `ArrayIndexOutOfBoundsException` while `Stack.pop()` throws `NoSuchElementException`, so the two behave inconsistently on an empty stack. The Javadoc of `peek()` also still says it returns `-1`, but it throws.
- **`Queue` never reuses freed slots.** `first` and `last` only move forward, so after `capacity` total `enqueue` calls the queue reports "full" even if every element was already removed. A circular queue solves this by wrapping the indexes around with modulo.
- `printReverse()` on the singly linked list changes the list temporarily (it reverses and then re-reverses), so it is not safe if another thread reads the list at the same time.
- `Queue` stores `Object` instead of a generic type and has no `size()` method.
- No unit tests yet.

## Roadmap

- [x] Singly and doubly linked lists (generic)
- [x] Stack (generic)
- [x] Queue (simple array-based)
- [x] Infix to postfix conversion and evaluation
- [x] Tower of Hanoi
- [ ] Fix the known issues above and add JUnit tests
- [ ] Circular queue
- [ ] Make the queue generic, and add `size()` and an `Iterator` to the structures
- [x] Merge sort
- [ ] More sorting algorithms (quick sort, heap sort), searching algorithms, binary search tree, heap, hash table, graph traversals
