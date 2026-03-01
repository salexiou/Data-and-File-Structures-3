# 🌲 Advanced Trees: B-Tree, B+-Tree & AVL-Tree Performance Analysis

A project developed for the **Data Structures and Files** course at the **School of Electrical and Computer Engineering, Technical University of Crete**.

This project evaluates and contrasts the performance of advanced tree data structures across two distinct environments: disk-based storage and main memory execution.

---

## 🚀 Features & Architecture

### 💾 Part 1: Disk-Based Execution (B-Tree & B+-Tree)
Evaluates the performance of B-Trees and B+-Trees tailored for disk storage. 

* **Implementations:** Uses standard implementations capable of disk I/O.
* **Node Architecture:** Each page/node contains only keys and pointers to other pages, omitting standard info fields.
* **Page Sizes:** The trees are tested with disk page sizes configured to 128 Bytes and 256 Bytes.
* **Dynamic Degree:** The degree of each tree is dynamically calculated based on the designated disk page size.
* **Primary Metric:** Performance is strictly measured by the number of physical disk page accesses.

### 🧠 Part 2: Main Memory Execution (B-Tree & AVL-Tree)
Evaluates in-memory implementations of a B-Tree and an AVL-Tree.

* **Implementations:** Standard memory-based structures where disk paging is not applicable.
* **Node Architecture:** Similar to the disk version, nodes contain only keys and pointers.
* **Tree Degrees:** The memory B-Tree is specifically tested with degrees of 3 and 64.
* **Primary Metric:** Performance is measured by the total number of key operations/comparisons.

---

## 📊 Benchmarking & Methodology

The benchmark process is designed to handle large datasets and generate precise performance curves:

* **Dataset:** Structures are populated using a primary file containing $10^6$ keys.
* **Operations Tested:** Random Key Insertion, Random Key Search, and Random Key Deletion.
* **Test Batches:** Measurements are taken using 3 separate files, each containing 100 keys specifically for inserts, searches, and deletes.
* **Scalability Steps:** The experiments measure the average cost of operations across growing datasets, stepping from $1 \times 10^5$, $2 \times 10^5$, all the way up to $10 \times 10^5$ keys.
* **State Isolation:** For memory tests, the structure is completely rebuilt from an empty state for each scalability step (e.g., loading 100k, testing, then rebuilding from scratch to 200k) to ensure independent and accurate measurements without overlap.

---

## 💻 Technical Details & Execution

* **Environment:** Cross-platform compilation supported for Linux and Windows.
* **Efficiency:** The entire benchmarking cycle is optimized to complete in just a few seconds.
* **Documentation:** Accompanied by a technical report that includes generated charts (Y-axis: Cost, X-axis: Number of keys) and detailed justifications for why certain tree structures and configurations outperform others.
