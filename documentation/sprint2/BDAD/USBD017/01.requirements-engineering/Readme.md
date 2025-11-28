### USBD24 - Prevent Circular References in Bill of Operations (BOO)

## 1. Requirements Engineering

### 1.1. User Story Description

> As a Production Manager, I don’t want it to be possible to add a product as an input in its own BOO. A trigger should be developed to avoid such circular references. This doesn’t apply to the BOOs of subproducts.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The system must ensure that a product cannot be added as an input in its own Bill of Operations (BOO) to prevent circular references.
> This validation should be enforced through a database trigger that checks for circular references during both insert and update operations.

**From the client clarifications:**

> **Question:** Should the trigger handle both insert and update operations for the `BOO` table?
>
> **Answer:** Yes, the trigger should validate the circular references during both insert and update operations to ensure data integrity.

### 1.3. Acceptance Criteria

* **AC1:** A trigger must be implemented to validate the circular references in BOOs.
* **AC2:** The trigger should raise an error if a product is added as an input in its own BOO.
* **AC3:** The trigger should handle both insert and update operations on the `BOO` table.

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" since the database must exist for storing BOOs.
* There is a dependency on "USBD04 - Import Data from Legacy System" to ensure data availability for the queries.

### 1.5 Input and Output Data

**Input Data:**

* BOO ID
* Product ID
* Input Product ID

**Output Data:**

* Error message (if a circular reference is detected)

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks

* The trigger should validate that a product is not added as an input in its own BOO.
* The system should handle potential errors such as invalid product IDs.

