# USEI03 - Calculate the total production time for the items.


## 1. Requirements Engineering

### 1.1. User Story Description

Calculate the total production time for the items.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> In its production, each item is subject to a set of sequential operations (e.g., cutting, drilling, polishing, painting, labelling, inspection). These
operations are carried out by machines/stations installed in the factory.

> Simulation tools generate statistical
information that allows for the quick identification of relevant concepts such as machine/station utilization, time spent on operations, bottlenecks in the production flow,
and underutilized resources.

**From the client clarifications:**

> **Question:** Calculate the total production time for the items, the objective is to calculate individually the production time for each item in the csv file, or the total operation time of all items, or the time between the start of the first machine and the end of the last one?
> 
> **Answer:** the total operation time of all items but the time between the start of the first machine and the end of the last one would be nice to have.

> **Question:** Should the output be the time that passes since the beginning of production until the end of the last operation of the last item, or the time that each item takes since its first operation to it's last to be processed?
> 
> **Answer:** The time difference between the start instant and the end instant of the simulation.

### 1.3. Acceptance Criteria

* **AC1:** There must be at least one simulation done before.
* **AC2:** The workstation csv and articles csv must not be empty.

### 1.4. Found out Dependencies

* There is a dependency on "USEI01 - Define the adequate data structures to store the information imported from the files" and "USEI02 - Implement a simulator that processes all the items" because in order to calculate the total production time for the items, the simulator has to run first.


### 1.5 Input and Output Data

**Input Data:**

* Selected data:
  * A .csv file containing the articles, including the article name, priority and sequence of operations
  * A .csv file containing the workstations, including the workstation id, the operation performed by the machine and the execution time.

**Output Data:**

* Total production time for the items

### 1.6. System Sequence Diagram (SSD)

* No SSD


### 1.7 Other Relevant Remarks

* Nothing yet