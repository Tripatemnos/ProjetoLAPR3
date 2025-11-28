# USBD15 - Register a workstation in the system.


## 1. Requirements Engineering

### 1.1. User Story Description

As a Plant Floor Manager, I want to register a workstation in the system.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The system must allow the registration of a workstation by validating its type and ensuring it does not already exist in the system.


**From the client clarifications:**

> **Question:** 
>
> **Answer:** 

### 1.3. Acceptance Criteria

* **AC1:**  A function should be used to create the workstation and
  to return success or an error.

### 1.4. Found out Dependencies

* Workstation registration requires a valid workstation type (WORKSTATIONTYPE table).
* Existing workstation IDs must be validated against the WORKSTATION table. 


### 1.5 Input and Output Data

**Input Data:**

* Typed data:
    * ws_idw (Workstation ID - NUMBER)
    * wt_idw (Workstation Type ID - VARCHAR2)
    * name_w (Workstation Name - VARCHAR2)
    * description (Workstation Description - VARCHAR2)

**Output Data:**

* On Success: A success message confirming the workstation was registered.
  On Failure: An error message explaining the failure (e.g., invalid workstation type, duplicate workstation ID).

### 1.6. System Sequence Diagram (SSD)

* No diagram

### 1.7 Other Relevant Remarks

* Nothing yet