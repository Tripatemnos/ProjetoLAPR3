# USBD25 - a list of a product’s operations necessary for the production plan module

## 1. Requirements Engineering

### 1.1. User Story Description

> As a Production Manager, I want to get a list of a product’s operations necessary for the production plan module.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The system must ensure that the expected execution time of an operation does not exceed the maximum execution time of any workstation type where it may be run.
> This validation should be enforced through a database trigger that checks the execution time during both insert and update operations.

**From the client clarifications:**

> **Question:** Should the trigger handle both insert and update operations for the `Operation` table?
>
> **Answer:** Yes, the trigger should validate the execution time during both insert and update operations to ensure data integrity.

### 1.3. Acceptance Criteria

* **AC1:**  A function should return a cursor with all product operations. When a part is a subproduct made at the factory, its list of operations
  should be included. For each operation, the execution time, inputs and outputs
  should be included.

### 1.4. Found out Dependencies


### 1.5 Input and Output Data

**Input Data:**

* Operation ID
* Expected Execution Time

**Output Data:**

*  list of a product’s operations

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks
