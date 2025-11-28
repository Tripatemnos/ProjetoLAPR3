# USBD03 - Instantiate Physical Model


## 1. Requirements Engineering

### 1.1. User Story Description

As a Product Owner, I want the relational model to be instantiated(physical level).

### 1.2. Customer Specifications and Clarifications 

**From the specifications document:**

> In this component, a Database should be designed to model an industrial facility that
would support the following User Stories (USs).

**From the client clarifications:**

> **Question:** A dúvida anteriormente colocada por outro colega é a mesma que a minha:<br>
No csv que foi fornecido, na coluna BOM, um dos parâmetros é PartNumber, isso seria referente a uma entidade Parte Produto que representa os Componentes e Materiais que compõe o Produto (uma vez que parece me que neste sprint ainda não ha distinção entre eles)
>
> **Answer:**  Dizer que um produto só tinha um componente seria uma simplificação inaceitável.<br>
O documento de requisitos refere que um produto pode ser composto de materiais e componentes. Mas naturalmente que também pode incluir produtos (entendendo-se estes últimos como subassemblies vendidas pela empresa). Em BDDAD, podemos dizer que um produto pode ser constituído por muitas "parts" (um componente é uma "part", uma matéia prima é uma "part", etc.).
Para perceberem melhor a forma de lidar com isto, recomendo a análise do problema do aeroporto, em que um controlador e um mecânico/técnico são colaboradores.
<br>Cumprimentos,
Angelo Martins

### 1.3. Acceptance Criteria

* **AC1:** It will be shown on Oracle LiveSQL.
* **AC2:** Minimum expected requirement: automatic generation from Visual Paradigm (centralized change management).
* **AC3:** Physical model specify details such as specific data types for a particular DBMS

### 1.4. Found out Dependencies

* There is a dependency on "USBD02 - Create Logical Model" as the Physical Model of the database derives from the Logical.


### 1.5 Input and Output Data

**Input Data:**

* Typed data: n/a

* Selected data: n/a

**Output Data:**
n/a

### 1.6. System Sequence Diagram (SSD)

* No diagram

### 1.7 Other Relevant Remarks

* Nothing yet.