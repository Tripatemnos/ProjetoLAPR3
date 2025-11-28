# USBD07 - Know materials/components to be ordered to fulfill a given production order, including the quantity


## 1. Requirements Engineering

### 1.1. User Story Description

As a Production Manager, I want to know the materials/components
to be ordered to fulfill a given production order, including the quantity of each
material/component.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> In the production planning module, customer orders are considered, with each order
potentially including multiple items.

> To simplify, all items are assumed to be delivered on the same date and location.

> An order can lead to one or more production orders (there may be more than one
production order for the same item, but different items must have distinct production
orders).

> When generating production orders, it is essential to consider the BOM (Bill
of Materials) defined in Product Engineering, as this structure outlines the components/raw materials needed for producing the item.

**From the client clarifications:**

> **Question:** Não será importante no dataset fornecido, nas ordem ter a família do produto? Ou esta família é apenas algo referenciado e agrupado para a produção interna da empresa?
> 
> **Answer:** Uma encomenda nada tem a ver com o ProductFamily. O ProductFamily é importante para efeitos de planeamento da produção, uma vez que a BOO corresponde ao ProductFamily.

> **Question:** Boa tarde, a minha dúvida era a seguinte, sabendo que uma BOM tem um ou vários materiais, um mesmo material (component, raw material) pode fazer parte de várias BOM?
> 
> **Answer:** Claro!

> **Question:** No dataset fornecido é suposto sabermos a quantidade de raw material a usar ou termos de supor, ou seja, escolher números pra tal efeito?
> 
> **Answer:** Não sei se um quadrado de aço inox é material ou componente. Pode ser os dois.
Parafusos garantidamente que são componentes.

> **Question:** No csv que foi fornecido, na coluna BOM, um dos parâmetros é PartNumber, isso seria referente a uma entidade Parte Produto que representa os Componentes e Materiais que compõe o Produto (uma vez que parece me que neste sprint ainda não ha distinção entre eles)
> 
> **Answer:** Dizer que um produto só tinha um componente seria uma simplificação inaceitável.
O documento de requisitos refere que um produto pode ser composto de materiais e componentes. Mas naturalmente que também pode incluir produtos (entendendo-se estes últimos como subassemblies vendidas pela empresa). Em BDDAD, podemos dizer que um produto pode ser constituído por muitas "parts" (um componente é uma "part", uma matéia prima é uma "part", etc.).
Para perceberem melhor a forma de lidar com isto, recomendo a análise do problema do aeroporto, em que um controlador e um mecânico/técnico são colaboradores.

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
  * The ID of the production order to filter the query

**Output Data:**

* Production Order
* Part Description (Material or Component)
* Quantity

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks

* Nothing yet