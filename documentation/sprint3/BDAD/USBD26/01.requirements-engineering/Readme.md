# USBD26 - Check stock to fulfil a given order

## 1. Requirements Engineering

### 1.1. User Story Description

> As a Production Manager, I want to know if we have the necessary materials and components in stock to fulfil a given order.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The system must ensure that the expected execution time of an operation does not exceed the maximum execution time of any workstation type where it may be run.
> This validation should be enforced through a database trigger that checks the execution time during both insert and update operations.

**From the client clarifications:**

> **Question:** Should the trigger handle both insert and update operations for the `Operation` table?
>
> **Answer:** Yes, the trigger should validate the execution time during both insert and update operations to ensure data integrity.

### 1.3. Acceptance Criteria

no one found

### 1.4. Found out Dependencies


### 1.5 Input and Output Data

**Input Data:**

* Operation ID


**Output Data:**

*  confirmation messages

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks
