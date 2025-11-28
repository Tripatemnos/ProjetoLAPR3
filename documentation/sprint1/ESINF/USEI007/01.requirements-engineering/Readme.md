# USEI07 - Flow dependency between workstations


## 1. Requirements Engineering

### 1.1. User Story Description

Produce a listing representing the flow dependency between workstations. The listing should be sorted in descending order of processed items.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> A particular product is subjected to several operations with one or more possible
sequences throughout its production process.

> The different sequences can be represented by a tree-like structure known as the Bill of Operations (BOO). Products can
be organized into families, where a family consists of products with similar operation
sequence.
 
> The stations are capable of performing a set of manufacturing operations that depend on the type of
industry

> The most common operations include
cutting, drilling, gluing, assembly, polishing, varnishing, and painting.


**From the client clarifications:**

> **Question:** Uma operação pode ser performada por mais de uma workstation?
> 
> **Answer:** Sim, como pode depreender do exemplo fornecido no simulador.

> **Question:** In the example in the assignment, is the list already sorted in descending order of processed items? If the answer is yes, then I really don't understand the grading criteria.
> 
> **Answer:** 
> In this example,<br>
m1 : [(m2,2),(m5,1),(m3,1),(m4,1)]<br>
m2 : [(m4,1),(m3,1)]<br>
m3 : [(m5,2)]<br>
m4 : [(m5,1),(m3,1)]<br>
the number of items processed is:<br>
5<br>
2<br>
2<br>
2<br>
so, I believe it is sorted.


### 1.3. Acceptance Criteria

* **AC1:** There must be at least one simulation done before.
* **AC2:** The workstation csv and articles csv must not be empty.
* **AC3:** The listing should be sorted in descending order of processed items.
* **AC4:** The sort must be applied over the total of processed items (mandatory)
* **AC5:** The sort can also be applied over the total on each workstation (not mandatory, but facilitates analysis of information)

### 1.4. Found out Dependencies

* There is a dependency on "USEI01 - Define the adequate data structures to store the information imported from the files" and "USEI02 - Implement a simulator that processes all the items" because in order to obtain the execution times by each operation, the simulator has to run first.

### 1.5 Input and Output Data

**Input Data:**

* Selected data:
  * A .csv file containing the articles, including the article name, priority and sequence of operations
  * A .csv file containing the workstations, including the workstation id, the operation performed by the machine and the execution time.


**Output Data:**

* Sorted list representing the flow dependency between workstations

### 1.6. System Sequence Diagram (SSD)

* No SSD

### 1.7 Other Relevant Remarks

* This User story must produce a similar output as the example on assignment:<br>
* Consider the following example: the items a, b, c, d and e were processed in the
   workstation m1, m2, m3, m4, m5: <br>
   a: m1 -> m5<br>
   b: m1 -> m2 -> m4 -> m5<br>
   c: m1 -> m2 -> m3 -> m5<br>
   d: m1 -> m4 -> m3<br>
   e: m1 -> m3 -> m5<br>
  <br>
   After the complete processing of these items, the following listing should be produced:<br>
   m1 : [(m2,2),(m5,1),(m3,1),(m4,1)]<br>
   m2 : [(m4,1),(m3,1)]<br>
   m3 : [(m5,2)]<br>
   m4 : [(m5,1),(m3,1)]<br>
