[README-DataStructureAndAlgorithm.md](https://github.com/user-attachments/files/35746067/README-DataStructureAndAlgorithm.md)
# Data Structures and Algorithms (Java)

Hand-written implementations of classic data structures in plain Java, built for a **Data Structures and Algorithms** university course. Everything is written from scratch so the focus stays on how each structure works internally.

> **Status:** work in progress. The repository currently contains **linked lists** (singly and doubly linked), a **stack**, a **queue**, and an **infix to postfix converter**. More structures and algorithms will be added as the course continues.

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
- [Complexity summary](#complexity-summary)
- [Usage example](#usage-example)
- [Known issues](#known-issues)
- [Roadmap](#roadmap)

---

## What is inside

| Structure | Class | Idea |
|---|---|---|
| Singly linked list | `LinkedList.LinkedList` | Nodes linked in one direction, with `head` and `tail` pointers |
| Doubly linked list | `LinkedList.LinkedList2way` | Nodes linked in both directions, so traversal can also go backward |
| Stack | `Stack.Stack<T>` | LIFO (last in, first out), generic, backed by an `ArrayList` |
| Queue | `Queue.Queue` | FIFO (first in, first out), backed by a fixed-size array |
| Expression converter | `Stack.InfixToPostfix` | Converts infix expressions to postfix and evaluates them using a stack |

## Project structure

```
src/
|-- LinkedList/
|   |-- LinkedList.java        # singly linked list
|   `-- LinkedList2way.java    # doubly linked list
|-- Queue/
|   `-- Queue.java             # array-based queue
`-- Stack/
    |-- Stack.java             # generic stack
    `-- InfixToPostfix.java    # infix -> postfix conversion and evaluation
```

Each folder is a Java package with the same name. The singly linked list uses `Stack` to reverse itself, and `InfixToPostfix` uses it to hold operators and operands.

## Requirements and how to compile

- **JDK 21 or newer.** `Stack.java` uses `ArrayList.removeLast()` and `getLast()`, which were added in Java 21.
- The project has no `main` method. It is a library of data structures, so you use it from your own class or from tests.

Compile from the project root:

```bash
# Linux / macOS
javac -d out src/*/*.java

# Windows (cmd)
dir /s /b src\*.java > sources.txt
javac -d out @sources.txt
```

You can also open the `src` folder in IntelliJ IDEA and mark it as the sources root. The compiler prints a note about "unchecked or unsafe operations"; this is explained in [Known issues](#known-issues) and does not stop the build.

## Singly Linked List

A linked list stores elements in separate **nodes** instead of one block of memory. Each node holds its data and a reference to the next node, so inserting or removing does not require shifting other elements, but reaching the n-th element means walking through the list. `LinkedList.LinkedList` keeps both a `head` and a `tail` reference, so adding at either end is quick. The `Node` class is private and hidden from users.

| Method | Description |
|---|---|
| `LinkedList()` | Creates an empty list |
| `LinkedList(Object data)` | Creates a list that starts with one node |
| `insertEnd(value)` | Appends a node at the end (uses `tail`, so no traversal is needed) |
| `insertBeginning(value)` | Adds a node before the current head |
| `deleteNode(value)` | Removes the first node equal to `value` (uses `Objects.equals`, so `null` values work too). Returns `true` if something was removed |
| `searchNode(value)` | Returns `true` if the value exists in the list |
| `printList()` | Prints every element from first to last |
| `printReverse()` | Reverses the list, prints it, then reverses it back |
| `reverseList()` | Reverses the list in place by pushing all nodes onto a stack and relinking them in pop order |

Both inserting methods and `deleteNode` handle the empty-list case, so you can delete every element and keep using the list.

## Doubly Linked List

`LinkedList.LinkedList2way` adds a `previous` reference to every node. That costs a little more memory per node, but it lets you walk backward from the tail and unlink a node without tracking the node before it.

| Method | Description |
|---|---|
| `LinkedList2way()` | Creates an empty list |
| `LinkedList2way(Object value)` | Creates a list that starts with one node |
| `insertEnd(value)` / `insertBeginning(value)` | Constant-time insertion at either end, including into an empty list |
| `deleteNode(value)` | Finds the first matching node, then unlinks it and updates `head` or `tail` when needed. Returns `true` on success |
| `printList()` | Forward traversal |
| `printReverse()` | Backward traversal from the tail, without modifying the list |

## Stack

A stack works like a pile of plates: you can only add or remove at the top, so the last element added is the first one removed (**LIFO**, last in, first out). `Stack.Stack<T>` is generic, so a `Stack<Integer>` only accepts integers and the compiler checks it. The end of the internal `ArrayList` is the top of the stack.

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
| `toPostfix(String infix)` | Converts an infix expression to postfix. Accepts letters, digits, `+ - * /`, and parentheses. Throws `IllegalArgumentException` for an empty expression, an invalid character, or unclosed `(` |
| `calculate(String infix)` | Converts the expression to postfix, evaluates it with a stack, and returns the integer result |

How the conversion works: operands go straight to the output; an operator waits on the stack until an operator of higher priority no longer stands above it; `(` is pushed and `)` pops operators back to the matching `(`. All methods are package-private (no `public`), so they are called from code inside the `Stack` package, for example a test class placed there.

## Complexity summary

| Operation | Singly list | Doubly list | Stack | Queue |
|---|---|---|---|---|
| Insert at end / push / enqueue | O(1) | O(1) | O(1) amortized | O(1) |
| Insert at beginning | O(1) | O(1) | n/a | n/a |
| Delete by value | O(n) | O(n) to find, O(1) to unlink | n/a | n/a |
| Remove (pop / dequeue) | n/a | n/a | O(1) | O(1) |
| Search | O(n) | O(n) | n/a | n/a |
| Reverse | O(n) time, O(n) extra space (uses a stack) | Printing backward is O(n) with no extra space | n/a | n/a |

`toPostfix` and `calculate` run in O(n) for an expression of length n.

## Usage example

```java
import LinkedList.LinkedList;
import LinkedList.LinkedList2way;
import Queue.Queue;
import Stack.Stack;

public class Demo {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();   // empty list
        list.insertEnd("B");
        list.insertBeginning("A");
        list.insertEnd("C");
        list.printList();        // A B C (one per line)
        list.reverseList();
        list.printList();        // C B A
        list.deleteNode("B");    // returns true

        LinkedList2way two = new LinkedList2way(1);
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
    }
}
```

## Known issues

This is a learning project. These behaviors were checked by compiling and running the code.

- A closing parenthesis without an opening one (`1+2)`) throws `NoSuchElementException` instead of the `IllegalArgumentException` used for the other input errors.
- `calculate` supports only single-digit numbers and integer division. Letters are accepted by `toPostfix`, but `calculate` reads them as numbers (`a` becomes 10).
- `Stack.peek()` throws `ArrayIndexOutOfBoundsException` while `Stack.pop()` throws `NoSuchElementException`, so the two behave inconsistently on an empty stack. The Javadoc of `peek()` also still says it returns `-1`, but it throws.
- **`Queue` never reuses freed slots.** `first` and `last` only move forward, so after `capacity` total `enqueue` calls the queue reports "full" even if every element was already removed. A circular queue solves this by wrapping the indexes around with modulo.
- `LinkedList.reverseList()` creates a `Stack` without a type argument (a raw type), which causes the compiler's "unchecked" note. It works, but `Stack<Object>` would be cleaner.
- `printReverse()` on the singly linked list changes the list temporarily (it reverses and then re-reverses), so it is not safe if another thread reads the list at the same time.
- The lists and the queue store `Object`, so they have no compile-time type safety, and `Queue` has no `size()` method.
- No unit tests yet.

## Roadmap

- [x] Singly and doubly linked lists
- [x] Stack
- [x] Queue (simple array-based)
- [x] Infix to postfix conversion and evaluation
- [ ] Fix the known issues above and add JUnit tests
- [ ] Circular queue
- [ ] Make the lists and the queue generic, and add `size()` and an `Iterator`
- [ ] Binary search tree, heap, hash table, sorting and searching algorithms, graph traversals
