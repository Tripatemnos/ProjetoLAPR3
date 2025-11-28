# USEI04 - Calculate execution times by each operation


## 1. Requirements Engineering

### 1.1. User Story Description

Calculate execution times by each operation.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> Simulation tools generate statistical information that allows for the quick identification of relevant concepts such 
> as machine/station utilization, time spent on operations, bottlenecks in the production flow, and underutilized resources.

> The stations are capable of performing a set of manufacturing operations that depend on the type of industry.

> A particular product is subjected to several operations with one or more possible sequences throughout its production process.
 
> The production order must include the list of operations necessary for completing the respective item.

**From the client clarifications:**

> **Question:** Calculate execution times by each operation, is for each operation and item or for the total operation time(each operation) for all the items of the csv file?
> 
> **Answer:** It's for each operation type (like CUT).

> **Question:** The USEI04 states that we should calculate execution times by each operation. Does it mean that we should calculate the total time needed for each operation to be concluded? So if 2 operations of the same type like "cutting" was concluded it should be both of the times added to each other?
> 
> **Answer:** It means labour time for an operation type.


### 1.3. Acceptance Criteria

* **AC1:** The time accounted for is the labour time of that type of operation.
* **AC2:** Two machines performing the same operation simultaneously must have the time of each one accounted for.
* **AC3:** There must be at least one simulation done before.
* **AC4:** The workstation csv and articles csv must not be empty.

### 1.4. Found out Dependencies

* There is a dependency on "USEI01 - Define the adequate data structures to store the information imported from the files" and "USEI02 - Implement a simulator that processes all the items" because in order to obtain the execution times by each operation, the simulator has to run first.

### 1.5 Input and Output Data

**Input Data:**

* A .csv file containing the articles, including the article name, priority and sequence of operations
* A .csv file containing the workstations, including the workstation id, the operation performed by the machine and the execution time.

**Output Data:**

* Execution time by each operation.

### 1.6. System Sequence Diagram (SSD)

* No SSD


### 1.7 Other Relevant Remarks

* No relevant remarks for this US.