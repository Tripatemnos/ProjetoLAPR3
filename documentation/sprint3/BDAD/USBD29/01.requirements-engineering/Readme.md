### USBD29 - Identify Unused Workstation Types in BOO

## 1. Requirements Engineering

### 1.1. User Story Description

> As a Factory Manager, I want to know the workstation types not used in any Bill of Operations (BOO).

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The system must identify workstation types that are not used in any Bill of Operations (BOO). This involves checking the `WorkstationType` table against the `WorkstationTypesOP` table to find workstation types that do not have any associated operations in the `BOO` table.

**From the client clarifications:**

> **Question:** Should the query handle both active and inactive workstation types?
>
> **Answer:** Yes, the query should consider all workstation types regardless of their status.

### 1.3. Acceptance Criteria

* **AC1:** A query must be implemented to identify workstation types not used in any BOO.
* **AC2:** The query should return the `wtID` and `OperationType` of the unused workstation types.

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" since the database must exist for storing workstation types and BOOs.
* There is a dependency on "USBD04 - Import Data from Legacy System" to ensure data availability for the queries.

### 1.5 Input and Output Data

**Input Data:**

* Workstation Type ID (`wtID`)
* Operation Type (`OperationType`)

**Output Data:**

* List of unused workstation types (`wtID`, `OperationType`)

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks

* The query should ensure that all workstation types are included, even if they do not have a corresponding entry in the `WorkstationTypesOP` table.
* The system should handle potential errors such as invalid workstation type IDs.
