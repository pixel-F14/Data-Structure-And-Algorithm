[README-DataStructureAndAlgorithm.md](https://github.com/user-attachments/files/35610539/README-DataStructureAndAlgorithm.md)
# Linked Lists in Java

A small, from-scratch Java project containing implementations of two fundamental linked-list data structures:

- **Singly linked list** — each node points to the next node.
- **Doubly linked list** — each node points to both the next and previous nodes.

The project is intended for learning and practicing data structures and algorithms. It focuses on how nodes are connected and how common operations update those connections.

> **Status:** Work in progress. This README documents the two linked-list implementations currently provided.

---

## Table of Contents

- [Project Structure](#project-structure)
- [Requirements](#requirements)
- [Singly Linked List](#singly-linked-list)
- [Doubly Linked List](#doubly-linked-list)
- [Complexity Summary](#complexity-summary)
- [Usage Example](#usage-example)
- [Notes and Limitations](#notes-and-limitations)
- [Possible Improvements](#possible-improvements)

---

## Project Structure

```text
src/
└── LinkedList/
    ├── LinkedList.java       # Singly linked list
    └── LinkedList2way.java   # Doubly linked list
```

Both classes belong to the `LinkedList` Java package.

---

## Requirements

- **JDK:** A standard Java Development Kit.
- `LinkedList.java` imports `Stack.Stack` and uses that stack in `reverseList()`. To compile and use the singly linked-list class as it is currently written, the corresponding `Stack` package and `Stack` class must also be available in the project.
- `LinkedList2way.java` has no dependency on the stack implementation.

These classes do not include a `main` method. They are data-structure implementations intended to be used from another Java class or from tests.

---

## Singly Linked List

The `LinkedList.LinkedList` class stores each element in a node containing:

- `data` — the value stored in the node.
- `next` — a reference to the next node.

The list maintains two references:

- `head` — the first node.
- `tail` — the last node.

Keeping a `tail` reference allows insertion at the end without traversing the entire list. The internal `Node` class is private, so callers work with the list through its public methods.

### Constructors

| Constructor | Description |
|---|---|
| `LinkedList()` | Creates an empty list. |
| `LinkedList(Object data)` | Creates a list containing one node with the given value. |

### Methods

| Method | Description |
|---|---|
| `insertEnd(Object value)` | Adds a new node at the end of the list. |
| `insertBeginning(Object value)` | Adds a new node at the beginning of the list. |
| `deleteNode(Object value)` | Removes the first node whose value matches the given value. Returns `true` if a node was removed; otherwise, returns `false`. |
| `searchNode(Object value)` | Checks whether a node containing the given value exists. Returns a boolean. |
| `printList()` | Prints the values from the head to the tail, one per line. |
| `reverseList()` | Reverses the node links in place by pushing the nodes onto a stack and relinking them in pop order. |
| `printReverse()` | Calls `reverseList()`, prints the list, and reverses it again to restore its original order. |

`deleteNode` and `searchNode` compare values with `Objects.equals`, so `null` values can be compared safely.

### How the singly linked list works

For example, after inserting `A`, `B`, and `C` in that order, the links look like this:

```text
head                         tail
  |                            |
  v                            v
[A | next] -> [B | next] -> [C | null]
```

Each node only knows about the next node. Moving backward is therefore not directly supported by the node structure.

---

## Doubly Linked List

The `LinkedList.LinkedList2way` class stores each element in a node containing:

- `data` — the value stored in the node.
- `next` — a reference to the next node.
- `previous` — a reference to the previous node.

Like the singly linked list, it maintains `head` and `tail` references. The additional `previous` reference uses more memory per node, but it allows traversal in both directions and makes it possible to unlink a known node by updating its neighboring links.

### Constructors

| Constructor | Description |
|---|---|
| `LinkedList2way()` | Creates an empty list. |
| `LinkedList2way(Object value)` | Creates a list containing one node with the given value. |

### Methods

| Method | Description |
|---|---|
| `insertEnd(Object value)` | Adds a new node at the end and connects its `previous` reference to the old tail. |
| `insertBeginning(Object value)` | Adds a new node at the beginning and updates the old head's `previous` reference. |
| `deleteNode(Object value)` | Finds and removes the first matching node. Returns `true` if a node was removed; otherwise, returns `false`. |
| `printList()` | Prints the values from head to tail, one per line. |
| `printReverse()` | Prints the values from tail to head without changing the list. |

The internal `Node2Way` class is private. The `searchNode` method is also private and is used internally by `deleteNode`.

Values are compared using `Objects.equals`, which also supports comparison with `null`.

### How the doubly linked list works

For example, a list containing `A`, `B`, and `C` has links in both directions:

```text
head                                      tail
 |                                          |
 v                                          v
null <- [A] <-> [B] <-> [C] -> null
```

The `next` references support forward traversal, while the `previous` references support backward traversal.

---

## Complexity Summary

Let **n** be the number of nodes in the list.

| Operation | Singly Linked List | Doubly Linked List |
|---|---:|---:|
| Insert at beginning | O(1) | O(1) |
| Insert at end | O(1) | O(1) |
| Search by value | O(n) | O(n) |
| Delete by value | O(n) | O(n) to find the node; O(1) to unlink it once found |
| Print from beginning to end | O(n) | O(n) |
| Print in reverse order | O(n) time and O(n) extra space; temporarily changes the links | O(n) time and O(1) extra space; traverses from `tail` using `previous` |
| Reverse the list | O(n) time and O(n) extra space, using a stack | Not implemented |

The insertion methods are O(1) because both implementations maintain a `tail` reference.

---

## Usage Example

The following example demonstrates the public operations of both classes:

```java
import LinkedList.LinkedList;
import LinkedList.LinkedList2way;

public class Main {
    public static void main(String[] args) {
        // Singly linked list
        LinkedList list = new LinkedList();

        list.insertEnd("B");
        list.insertBeginning("A");
        list.insertEnd("C");

        list.printList();          // A, B, C (one per line)
        System.out.println(list.searchNode("B")); // true

        list.deleteNode("B");
        list.printList();          // A, C

        list.reverseList();
        list.printList();          // C, A

        // Doubly linked list
        LinkedList2way twoWayList = new LinkedList2way(1);

        twoWayList.insertEnd(2);
        twoWayList.insertEnd(3);
        twoWayList.insertBeginning(0);

        twoWayList.printList();    // 0, 1, 2, 3 (one per line)
        twoWayList.printReverse(); // 3, 2, 1, 0 (one per line)

        twoWayList.deleteNode(2);
        twoWayList.printList();    // 0, 1, 3
    }
}
```

---

## Notes and Limitations

- Both implementations store values as `Object`. This allows different object types to be stored, but does not provide compile-time type safety.
- The singly linked list's `reverseList()` depends on the separate `Stack.Stack` implementation. That stack source file must be included in the project for the class to compile.
- The singly linked list's `printReverse()` temporarily reverses the list, prints it, and reverses it back. It does not use a backward pointer because singly linked nodes only point forward.
- The doubly linked list's `printReverse()` starts at `tail` and follows `previous` references. It does not modify the list.
- Neither class currently provides a `size()` method, an iterator, or indexed access.
- No unit tests are included in the files documented here.

---

## Possible Improvements

- Make the implementations generic, for example `LinkedList<T>` and `LinkedList2way<T>`.
- Add a `size()` method and an iterator.
- Add unit tests for empty lists, single-node lists, duplicate values, `null` values, and deletion at the head or tail.
- Add a stack implementation and document it separately.
- Add additional data structures and algorithms as the project develops.
