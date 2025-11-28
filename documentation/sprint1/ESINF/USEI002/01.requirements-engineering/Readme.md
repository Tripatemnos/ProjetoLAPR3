# USEI02 - Implement Simulator to Process Items


## 1. Requirements Engineering

### 1.1. User Story Description

Implement a simulator that processes all the items according to the following criteria

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> In the Product Engineering process within Production Management, planning and evaluating production capacity is of great importance. Simulation tools generate statistical
information that allows for the quick identification of relevant concepts such as machine/station utilization, time spent on operations, bottlenecks in the production flow,
and underutilized resources.

**From the client clarifications:**

> **Question:** Can an item have the same operation applied to it more than once? Or can we assume that any operation only shows once in the list?
> 
> **Answer:** You can assume, at least for now, that an operation applies to an item just once.

### 1.3. Acceptance Criteria

* **AC1:** The simulator should create a preliminary queue for each operation, containing all the 
items, whose next operation (according to the sequential production process) is that of the 
specified queue.
* **AC2:** The items in the queue should be assigned based on the processing
availability to the available machine capable of performing the required operation faster, in the
order of their entry into the queue.

### 1.4. Found out Dependencies

* There is a dependency on "USEI01 - Define the Data Structure for csv Files" as the structures defined in USEI01 will be
the ones used in USEI02.

### 1.5 Input and Output Data

**Input Data:**

* Selected data:
    * a csv file containing the items to be processed
    * a csv file containing the workstations available

**Output Data:**

* the queues for each operation containing the items to be processed 
* the times and the status of the items being processed


### 1.6. System Sequence Diagram (SSD)

#### Alternative One

* No SSD

### 1.7 Other Relevant Remarks

* Nothing yet