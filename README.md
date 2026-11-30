[README-DataStructureAndAlgorithm-final.md](https://github.com/user-attachments/files/35611217/README-DataStructureAndAlgorithm-final.md)
# Data Structures and Algorithms (Java)

Hand-written implementations of classic data structures in plain Java, built for a **Data Structures and Algorithms** university course. Everything is written from scratch so the focus stays on how each structure works internally.

> **Status:** work in progress. The repository currently contains **linked lists** (singly and doubly linked) and a **queue**. More structures and algorithms will be added as the course continues.

---

## Table of Contents

- [What is inside](#what-is-inside)
- [Project structure](#project-structure)
- [Requirements and how to compile](#requirements-and-how-to-compile)
- [Singly Linked List](#singly-linked-list)
- [Doubly Linked List](#doubly-linked-list)
- [Queue](#queue)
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
| Queue | `Queue.Queue` | FIFO (first in, first out), backed by a fixed-size array |
| Stack (helper) | `Stack.Stack` | A small LIFO stack, used internally by `LinkedList.reverseList()` |

## Project structure

```
src/
|-- LinkedList/
|   |-- LinkedList.java        # singly linked list
|   `-- LinkedList2way.java    # doubly linked list
|-- Queue/
|   `-- Queue.java             # array-based queue
`-- Stack/
    `-- Stack.java             # helper stack (required by LinkedList.reverseList)
```

Each folder is a Java package with the same name. `Stack.java` is included only because the singly linked list depends on it for reversing; it will get its own full section when stacks are added.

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

You can also open the `src` folder in IntelliJ IDEA and mark it as the sources root.

## Singly Linked List

A linked list stores elements in separate **nodes** instead of one block of memory. Each node holds its data and a reference to the next node, so inserting or removing does not require shifting other elements, but reaching a particular node means walking through the list. `LinkedList.LinkedList` keeps both a `head` and a `tail` reference, so adding at either end is quick. Each node contains `data` and `next`, and the internal `Node` class is private.

```text
head                         tail
  |                            |
  v                            v
[A | next] -> [B | next] -> [C | null]
```

### Constructors

| Constructor | Description |
|---|---|
| `LinkedList()` | Creates an empty list. |
| `LinkedList(Object data)` | Creates a list that starts with one node. |

### Methods

| Method | Description |
|---|---|
| `insertEnd(Object value)` | Appends a node at the end using the `tail` reference. |
| `insertBeginning(Object value)` | Adds a node before the current head. |
| `deleteNode(Object value)` | Removes the first node equal to `value`. Uses `Objects.equals`, so `null` values can be compared. Returns `true` if a node was removed; otherwise, `false`. |
| `searchNode(Object value)` | Returns `true` if a node containing the value exists; otherwise, `false`. |
| `printList()` | Prints every element from the first node to the last. |
| `printReverse()` | Reverses the list, prints it, and reverses it again to restore the original order. |
| `reverseList()` | Reverses the list in place by pushing its nodes onto `Stack.Stack` and relinking them in pop order. |

`reverseList()` requires the `Stack.Stack` implementation to be present in the project.

## Doubly Linked List

`LinkedList.LinkedList2way` stores each element in a node with references to both the next and previous nodes. This requires an additional reference per node, but it allows traversal in both directions. The list maintains `head` and `tail` references, and the internal `Node2Way` class is private.

```text
head                                      tail
 |                                          |
 v                                          v
null <- [A] <-> [B] <-> [C] -> null
```

### Constructors

| Constructor | Description |
|---|---|
| `LinkedList2way()` | Creates an empty doubly linked list. |
| `LinkedList2way(Object value)` | Creates a list that starts with one node. |

### Methods

| Method | Description |
|---|---|
| `insertEnd(Object value)` | Adds a node at the end and updates the links between the old tail and the new node. |
| `insertBeginning(Object value)` | Adds a node at the beginning and updates the old head's `previous` reference. |
| `deleteNode(Object value)` | Finds and removes the first matching node, updating neighboring links and `head` or `tail` when necessary. Returns `true` on success; otherwise, `false`. |
| `printList()` | Prints all values from head to tail. |
| `printReverse()` | Prints all values from tail to head by following `previous` references. The list itself is not modified. |

The private `searchNode(Object value)` method returns the matching node or `null` and is used internally by `deleteNode()`. Value comparisons use `Objects.equals`.

## Queue

A queue works like a line of people: the first element added is the first one removed (**FIFO**, first in, first out). `Queue.Queue` stores its elements in a fixed-size `Object[]`. The field `first` points to the next element that will leave, and `last` points to the next free slot. When `first == last` the queue is empty, and when `last` reaches the array length it is full.

| Method | Description |
|---|---|
| `Queue(int capacity)` | Creates a queue that can accept `capacity` elements |
| `enqueue(value)` | Adds an element at the end. Throws `IllegalStateException("queue is full")` when there is no space left |
| `dequeue()` | Removes and returns the first element. Throws `IllegalStateException("queue is empty")` on an empty queue |
| `pick()` | Returns the first element without removing it (what many textbooks call `peek`). Throws on an empty queue |

All three operations run in O(1) time.

## Complexity summary

| Operation | Singly list | Doubly list |
|---|---|---|
| Insert at end | O(1) | O(1) |
| Insert at beginning | O(1) | O(1) |
| Search by value | O(n) | O(n) |
| Delete by value | O(n) | O(n) to find, O(1) to unlink |
| Print forward | O(n) | O(n) |
| Print backward | O(n) time, O(n) extra space (temporarily reverses the list) | O(n) time, O(1) extra space |
| Reverse list | O(n) time, O(n) extra space (uses a stack) | Not implemented |

Queue operations (`enqueue`, `dequeue`, `pick`) are all O(1).

## Usage example

```java
import LinkedList.LinkedList;
import LinkedList.LinkedList2way;

public class Demo {
    public static void main(String[] args) {
        LinkedList list = new LinkedList("B");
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
    }
}
```

## Known issues

This is a learning project. These behaviors were checked by compiling and running the code:

- **Both lists break if you delete every element.** `head` and `tail` become `null`, and the next `insertEnd` throws a `NullPointerException`. There is also no constructor for an empty list.
- **`Queue` never reuses freed slots.** `first` and `last` only move forward, so after `capacity` total `enqueue` calls the queue reports "full" even if every element was already removed. A circular queue solves this by wrapping the indexes around with modulo.
- **`printReverse()` on the singly linked list changes the list temporarily** (it reverses and then re-reverses), so it is not safe if another thread reads the list at the same time.
- Elements in the lists and the queue are stored as `Object`, so there is no compile-time type safety. `Queue` also has no `size()` method.
- No unit tests yet.

## Roadmap

- [x] Stack (full implementation and documentation)
- [x] Queue (simple array-based)
- [ ] Circular queue
- [ ] Infix to postfix conversion and evaluation
- [ ] Fix the known issues and add JUnit tests
- [ ] Make the classes generic (`LinkedList<T>`) and add `size()` and an `Iterator`
- [ ] Binary search tree, heap, hash table, sorting and searching algorithms, graph traversals
