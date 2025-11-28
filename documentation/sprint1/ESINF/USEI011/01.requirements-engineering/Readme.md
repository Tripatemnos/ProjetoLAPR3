# USEI011 - Prioritize Quality Checks (Heap Priority Queue)

## 1. Requirements Engineering

### 1.1. User Story Description

Prioritize quality checks based on their position in the production process to ensure that critical quality control operations closer to the final product are performed first.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The user should be able to view quality checks in order of priority and perform them one at a time from highest to lowest priority.

> Quality checks are managed using a priority queue, where each node's priority is determined by its position in the production process.

**From the client clarifications:**

> **Question:** Na USEI11 onde são feitos os pontos de controlo de qualidade? É o utilizador que escolhe ou assumimos que no final de cada operação há um ponto de controlo de qualidade?
>
> **Answer:** Qualquer uma das opções é válida, efectivamente a diferença entre ambas é uma questão de UX.


### 1.3. Acceptance Criteria
* **AC1:** Use a priority queue to manage quality check operations, assigning a priority level based on production stage proximity to the final product.
* **AC2:** The system should allow users to view and execute quality checks in order of priority, from highest to lowest.

### 1.4. Found out Dependencies

* There is a dependency on **USEI08 - Build the complete production tree** as the tree's structure will be required to prioritize quality checks.

### 1.5 Input and Output Data

**Input Data:**

* Data retrieved from the production tree:
    * Operations performed at each stage of production.

**Output Data:**

* Quality checks prioritized based on their position in the production process.
* Ordered quality checks:
    * Priority view of all checks in descending order.
    * Confirmation of completed quality checks in sequence.

### 1.6. System Sequence Diagram (SSD)
* No SSD provided.

### 1.7 Other Relevant Remarks

* The solution should be implemented using a heap-based priority queue for efficiency.
