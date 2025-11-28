# USBD15 - Register a Workstation

## 1. Requirements Engineering

### 1.1. User Story Description

As a Plant Floor Manager, I want to register a workstation in the system.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> No specifications were found.

**From the client clarifications:**

> **Question:** After reading the answers on the forum im confused in the us 14 do we need to see if a product uses all
> types of machines or all the types of workstations?
>
> **Answer:** We don't have machines in the project. Only workstations.

### 1.3. Acceptance Criteria

* A function should be used to create the workstation and
  to return success or an error.

### 1.4. Found out Dependencies

* There is a dependency on the existence of workstation types in the system, which should be handled by another user
  story or pre-existing data.

### 1.5 Input and Output Data
* Input: 
  * ws_idw: Workstation ID (NUMBER)
  * wt_idw: Workstation Type ID (VARCHAR2)
  * name_w: Workstation Name (VARCHAR2)
  * description: Workstation Description (VARCHAR2)
* Output: 
  * Success message if the workstation is registered successfully.
  * Error message if the workstation already exists or if the workstation type does not exist.
### 1.6 Other Relevant Remarks

* The procedure should be tested with various scenarios to ensure robustness.