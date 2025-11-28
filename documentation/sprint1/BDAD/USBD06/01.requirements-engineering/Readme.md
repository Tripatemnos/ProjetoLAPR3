# USBD006 - As a Production Manager, I want to know the types of workstations used in a given order.


## 1. Requirements Engineering

### 1.1. User Story Description

As a Production Manager, I want to know the types of workstations used in a given order.
### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

>The plant floor comprises a set of stations organized according to the layout (see figure 4
for an example).
> These stations can be composed of robotic units, automated machines,
machines operated by human operators, or human operators’ workstations. 
 
>The stations are capable of performing a set of manufacturing operations that depend on the type of
industry; for example, in the furniture industry, the most common operations include
cutting, drilling, gluing, assembly, polishing, varnishing, and painting.

**From the client clarifications:**

> **Question:** As a Production Manager, I want to know the types of workstations used in a given order.\
This "order" means in a given sequence, or a order of products?
> 
> **Answer:** Dear Xu,\
Order means the business entity "Order".\
Best regards,


### 1.3. Acceptance Criteria

* **AC1:** Minimum acceptance criteria: only the User Stories with data allowing their
  proper functioning will be evaluated.
* **AC2:** Minimum expected requirement: demonstrated with data imported from the
  legacy system.
* **AC3:** Minimum requirement above the expected: demonstrated with data provided
  for Sprint 1 evaluation.  

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" as the database must exist before querying the data.
* There is a dependency on "USBD04 - Import Data from Legacy System" as the database must have data in it for the queries to run.

### 1.5 Input and Output Data

**Input Data:**

* Typed data: The order to search for

* Selected data: n/a
    

**Output Data:**

* A list of the types of workstations used in a given order

### 1.7 Other Relevant Remarks

* Nothing yet