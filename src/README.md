# Sorting and Searching Algorithm Analysis System

## A. Project Overview

This project implements and analyzes three algorithms:

* **Bubble Sort** (basic sorting)
* **Quick Sort** (advanced sorting)
* **Binary Search** (searching)

The purpose of this experiment is to compare the performance of different algorithms using execution time and analyze how they behave with different input sizes and data types.

The project demonstrates the use of Big-O notation in practice and shows how algorithm efficiency changes depending on conditions.

---

## B. Algorithm Descriptions

### 1. Bubble Sort

Bubble Sort is a simple sorting algorithm that repeatedly compares adjacent elements and swaps them if they are in the wrong order.

* Time Complexity:

    * Best: O(n)
    * Average: O(n²)
    * Worst: O(n²)

---

### 2. Quick Sort

Quick Sort is a divide-and-conquer algorithm that selects a pivot element and partitions the array into smaller parts.

* Time Complexity:

    * Best: O(n log n)
    * Average: O(n log n)
    * Worst: O(n²)

---

### 3. Binary Search

Binary Search works by repeatedly dividing a sorted array in half to find a target value.

* Time Complexity:

    * Best: O(1)
    * Average: O(log n)
    * Worst: O(log n)

---

## C. Experimental Results

### Test Setup

* Array sizes:

    * Small: 10 elements
    * Medium: 100 elements
    * Large: 5000 elements
* Data types:

    * Random arrays
    * Sorted arrays
* Time measured using:

    * `System.nanoTime()`

---

### Results Table

| Array Size | Data Type | Bubble Sort (ns) | Quick Sort (ns) | Binary Search (ns) |
| ---------- | --------- | ---------------- | --------------- | ------------------ |
| 10         | Random    | 12700            | 10000           | 2700               |
| 10         | Sorted    | 2900             | 3300            | 800                |
| 100        | Random    | 117000           | 19400           | 500                |
| 100        | Sorted    | 46400            | 203800          | 1100               |
| 5000       | Random    | 17818800         | 409100          | 3900               |
| 5000       | Sorted    | 9185300          | 3248600         | 2700               |

---

### Analysis

* **Which sorting algorithm performed faster? Why?**
  Quick Sort performed faster than Bubble Sort in most cases, especially for large arrays, because it has better average complexity (O(n log n)).

* **How does performance change with input size?**
  As the array size increases, Bubble Sort becomes much slower, while Quick Sort remains efficient.

* **How does sorted vs unsorted data affect performance?**
  Bubble Sort works faster on sorted arrays. Quick Sort can sometimes be slower on sorted arrays due to poor pivot selection.

* **Do the results match Big-O complexity?**
  Yes, the results mostly match the expected theoretical complexities.

* **Which searching algorithm is more efficient? Why?**
  Binary Search is very efficient because it reduces the search range by half each step.

* **Why does Binary Search require a sorted array?**
  Because it compares the middle element and decides which half of the array to search next.

---

## D. Screenshots

![1](../Docs/Screenshots/Output1.png)


![2](../Docs/Screenshots/Output2.png)

---

## E. Reflection

In this project, I learned how algorithms work and how their speed depends on data size. Bubble Sort is simple but slow, while Quick Sort is faster and more efficient.

I also learned that real results can differ from theory. One challenge was measuring time correctly and understanding how data affects performance.
