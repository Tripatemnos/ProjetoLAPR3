# 18 As a Production Manager, I want to deactivate a customer from the system


## 1. Requirements Engineering

### 1.1. User Story Description

As a Production Manager, I want to deactivate a customer from the system
### 1.2. Customer Specifications and Clarifications

**From the specifications document:**


**From the client clarifications:**

### 1.3. Acceptance Criteria

* **AC1:** Minimum acceptance criteria: only the User Stories with data allowing their proper functioning will be evaluated.
* **AC2:** Minimum expected requirement: demonstrated with data imported from the legacy system.
* **AC3:** Minimum requirement above the expected: demonstrated with data provided for Sprint 1 evaluation.

  Functions should e use to eactivatet e customer
  and return success or an error. A customer with orders that have not yet been
  delivered/fulfilled cannot be deactivated.
### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" as the database must exist before querying the data."
* There is a dependency on "USBD04 - Import Data from Legacy System" as the database must have data in it for the queries to run."

### 1.5 Input and Output Data

**Input Data:**

* Typed data: Operations
* Selected data: n/a

**Output Data:**

* Operation ID
* Operation Name

### 1.6. System Sequence Diagram (SSD)

* No diagram

### 1.7 Other Relevant Remarks

* Nothing yet
