# USBD23 - Ensure Operation Execution Time Does Not Exceed Workstation Limits

## 1. Requirements Engineering

### 1.1. User Story Description

> As a Production Manager, I want to make sure that the expected execution time of an operation is not greater than the maximum execution time of every workstation type where it may be run. A trigger should be developed to avoid this issue in both insert and update operations.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The system must ensure that the expected execution time of an operation does not exceed the maximum execution time of any workstation type where it may be run.
> This validation should be enforced through a database trigger that checks the execution time during both insert and update operations.

**From the client clarifications:**

> **Question:** Should the trigger handle both insert and update operations for the `Operation` table?
>
> **Answer:** Yes, the trigger should validate the execution time during both insert and update operations to ensure data integrity.

### 1.3. Acceptance Criteria

* **AC1:** A trigger must be implemented to validate the execution time of operations.
* **AC2:** The trigger should raise an error if the expected execution time exceeds the maximum execution time of any workstation type where the operation may be run.
* **AC3:** The trigger should handle both insert and update operations on the `Operation` table.

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" since the database must exist for storing operations and workstation types.
* There is a dependency on "USBD04 - Import Data from Legacy System" to ensure data availability for the queries.

### 1.5 Input and Output Data

**Input Data:**

* Operation ID
* Expected Execution Time

**Output Data:**

* Error message (if the expected execution time exceeds the maximum execution time)

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks

* The trigger should validate that the expected execution time is in the correct format (`HH24:MI:SS`) before performing the comparison.
* The system should handle potential errors such as invalid execution time format.