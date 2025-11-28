# USBD09 - Get the Operations Sequence and WorkstationType from BOO


## 1. Requirements Engineering

### 1.1. User Story Description

As a Plant Floor Manager, I want to get the operations sequence as
well as get the respective type of workstation, from a BOO of a given product.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> A particular product is subjected to several operations with one or more possible
sequences throughout its production process. The different sequences can be represented by a tree-like structure known as the Bill of Operations (BOO).

> These stations can be composed of robotic units, automated machines,
machines operated by human operators, or human operators’ workstations. The stations
are capable of performing a set of manufacturing operations that depend on the type of
industry; for example, in the furniture industry, the most common operations include
cutting, drilling, gluing, assembly, polishing, varnishing, and painting.

**From the client clarifications:**

> **Question:** Boa tarde
Relativamente a esta user story, é nos pedido para indicar também o respetivo tipo de workstation.<br>
No entanto, no dataset atualizado, na TAB "Operations", por exemplo, para o produto 5647 existem 3 tipos de Workstation Types diferentes para essa operação.
Assim sendo, no resultado desta query, é suposto aparecer esses três tipos de workstation quando chega a essa operação na sequência?
> 
> **Answer:** Claro. E antes de andarem a inventar, nas aulas falou-se no "select" com "group by".

### 1.3. Acceptance Criteria

* **AC1:** Minimum acceptance criteria: only the User Stories with data allowing their
  proper functioning will be evaluated
* **AC2:** Minimum expected requirement: demonstrated with data imported from the
  legacy system.
* **AC3:** Minimum requirement above the expected: demonstrated with data provided
  for Sprint 1 evaluation.

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" as the database must exist before querying the data.
* There is a dependency on "USBD04 - Import Data from Legacy System" as the database must have data in it for the queries to run.

### 1.5 Input and Output Data

**Input Data:**

* Typed data:
  * The product id to filter the query.

**Output Data:**

* Product
* Operation
* Order of Operation
* Workstation Type

### 1.6. System Sequence Diagram (SSD)

* No diagram

### 1.7 Other Relevant Remarks

* Nothing yet