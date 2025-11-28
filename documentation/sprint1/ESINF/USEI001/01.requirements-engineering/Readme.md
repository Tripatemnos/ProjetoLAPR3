# USEI001 - Define the Data Structure for csv Files


## 1. Requirements Engineering

### 1.1. User Story Description

Define the adequate data structures to store the information imported from the files.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> In the Product Engineering process within Production Management, planning and evaluating production capacity is of great importance. Simulation tools generate statistical information that allows for the quick identification of relevant concepts such as machine/station utilization, time spent on operations, bottlenecks in the production flow, and underutilized resources.

**From the client clarifications:**

> **Question:** Dear client,Can a machine have multiple type of operations associated with it?The machine id which format does it have? is it a numerial serial number or does it include letters and special charsThe Priority how is it defined? does it have a specific Nomenclatures (pex Low, Medium, High) or it is numeric?
> 
> **Answer:** Also, is it possible for an article to go though the same operation twice?

### 1.3. Acceptance Criteria

* **AC1:** The data structures must be capable of efficiently storing all the information from the csv files.
* **AC2:** The data structures must allow easy manipulation and access to the information necessary for the production simulation.

### 1.4. Found out Dependencies

* There is no dependencies found.

### 1.5 Input and Output Data

**Input Data:**

* Typed data: n/a

* Selected data:
    * a csv file containing the items to be processed.
    * a csv file containing the available workstations.

**Output Data:**
* n/a

### 1.6. System Sequence Diagram (SSD)
No SSD

### 1.7 Other Relevant Remarks

* Nothing yet