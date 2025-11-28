# USEI014 - Identify and Prioritize Critical Path Operations (Heap and Binary Tree)

## 1. Requirements Engineering

### 1.1. User Story Description

Identify and prioritize operations that have the longest sequence or are the most essential in the production process to optimize resource allocation and planning.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> Operations in the production tree should be analyzed and prioritized based on their dependency levels (depth in the tree).

> The system should present critical path operations in order of their importance and allow the user to view them sequentially.

**From the client clarifications:**

> **Question:** Na USEI14, a ordenação é suposto ser feita das folhas para a raíz ou da raíz para as folhas ?
Isto é, começar nas folhas devido a serem estas as primeiras operações a ser feitas na construção do objeto, ou começar na raíz, pois seria a última operação a ser feita e para isso deveriamos dar prioridade dos recursos para não faltar no fim ?

> **Answer:** A ordenação deve ser feita da raíz para as folhas, pois a raíz é a operação mais importante e a primeira a ser feita.
### 1.3. Acceptance Criteria
* **AC1:** Use a heap-based priority queue to manage operations, where priority is determined by the dependency level (depth in the production tree).
* **AC2:** Display the critical path operations in descending order of importance (highest dependency level first).
* **AC3:** Allow users to view the critical path as a sequential list of operations.

### 1.4. Found out Dependencies

* There is a dependency on **USEI08 - Build the complete production tree**, as the tree structure provides the foundation for identifying dependencies.

### 1.5 Input and Output Data

**Input Data:**

* Data derived from the production tree:
  * Operations and their dependency levels.

**Output Data:**

* Ordered critical path operations:
  * List of operations prioritized by dependency level.
  * Sequential view of the critical path.

### 1.6. System Sequence Diagram (SSD)
* No SSD provided.

### 1.7 Other Relevant Remarks

* The implementation should utilize a combination of a heap-based priority queue and a binary tree to efficiently manage and display operations.
