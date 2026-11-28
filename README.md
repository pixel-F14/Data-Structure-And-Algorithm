# Data Structures and Algorithms (Java)

Hand-written implementations of classic data structures in plain Java, built for a **Data Structures and Algorithms** university course. Everything is written from scratch so the focus stays on how each structure works internally.

> **Status:** work in progress. The repository currently contains **linked lists** (singly and doubly linked). More structures and algorithms will be added as the course continues.

---

## Table of Contents

- [What is inside](#what-is-inside)
- [Project structure](#project-structure)
- [Requirements and how to compile](#requirements-and-how-to-compile)
- [Singly Linked List](#singly-linked-list)
- [Doubly Linked List](#doubly-linked-list)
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
| Stack (helper) | `Stack.Stack` | A small LIFO stack, used internally by `LinkedList.reverseList()` |

## Project structure

```
src/
|-- LinkedList/
|   |-- LinkedList.java        # singly linked list
|   `-- LinkedList2way.java    # doubly linked list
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

A linked list stores elements in separate **nodes** instead of one block of memory. Each node holds its data and a reference to the next node, so inserting or removing does not require shifting other elements, but reaching the n-th element means walking through the list. `LinkedList.LinkedList` keeps both a `head` and a `tail` reference, so adding at either end is quick. The `Node` class is private and hidden from users.

| Method | Description |
|---|---|
| `LinkedList(Object data)` | Creates a list that starts with one node |
| `insertEnd(value)` | Appends a node at the end (uses `tail`, so no traversal is needed) |
| `insertBeginning(value)` | Adds a node before the current head |
| `deleteNode(value)` | Removes the first node equal to `value` (uses `Objects.equals`, so `null` values work too). Returns `true` if something was removed |
| `searchNode(value)` | Returns `true` if the value exists in the list |
| `printList()` | Prints every element from first to last |
| `printReverse()` | Reverses the list, prints it, then reverses it back |
| `reverseList()` | Reverses the list in place by pushing all nodes onto a stack and relinking them in pop order |

## Doubly Linked List

`LinkedList.LinkedList2way` adds a `previous` reference to every node. That costs a little more memory per node, but it lets you walk backward from the tail and unlink a node without tracking the node before it.

| Method | Description |
|---|---|
| `LinkedList2way(Object value)` | Creates a list that starts with one node |
| `insertEnd(value)` / `insertBeginning(value)` | Constant-time insertion at either end |
| `deleteNode(value)` | Finds the first matching node, then unlinks it and updates `head` or `tail` when needed. Returns `true` on success |
| `printList()` | Forward traversal |
| `printReverse()` | Backward traversal from the tail, without modifying the list |

## Complexity summary

| Operation | Singly list | Doubly list |
|---|---|---|
| Insert at end | O(1) | O(1) |
| Insert at beginning | O(1) | O(1) |
| Delete by value | O(n) | O(n) to find, O(1) to unlink |
| Search | O(n) | O(n) |
| Reverse | O(n) time, O(n) extra space (uses a stack) | Printing backward is O(n) with no extra space |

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
- **`printReverse()` on the singly linked list changes the list temporarily** (it reverses and then re-reverses), so it is not safe if another thread reads the list at the same time.
- Elements are stored as `Object`, so there is no compile-time type safety.
- No unit tests yet.

## Roadmap

- [ ] Stack (full implementation and documentation)
- [ ] Queue and circular queue
- [ ] Infix to postfix conversion and evaluation
- [ ] Fix the known issues and add JUnit tests
- [ ] Make the classes generic (`LinkedList<T>`) and add `size()` and an `Iterator`
- [ ] Binary search tree, heap, hash table, sorting and searching algorithms, graph traversals
