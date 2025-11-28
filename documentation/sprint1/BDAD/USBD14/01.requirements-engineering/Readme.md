# 8 As a Production Manager, I want to deactivate a customer from the system


## 1. Requirements Engineering

### 1.1. User Story Description

As a Production Manager, I want to deactivate a customer from the system
### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The operations supported by the factory include all operations defined in the Bill of Operations (BOO) structure and may vary depending on the type of product being manufactured.

> The structure of operations depends on the type of industry and the required sequence of operations to produce the desired item.
 
> Products can be organized into families, where similar products share operation sequences.

**From the client clarifications:**

> **Client Email:**<br>
Relativamente ao PI, na perspectiva de BDDAD, temos os seguintes conceitos:<br><br>
1.Cliente<br>
2.Encomenda<br>
3.Família de produto<br>
4.Produto<br>
5.BOM de um produto<br>
6.BOO de uma família de produtos<br>
7.Operação da BOO (tipo de operação)<br>
8.Tipo de workstation onde uma operação pode ser realizada<br>
9.Ordem de fabrico de um conjunto de produtos iguais (mesmo produto, exatamente) correspondente a parte de uma encomenda<br>
10.Operação de uma ordem de fabrico<br>
11.Workstation onde a operação da ordem de fabrico é realizada <br><br>
Para já, podemos dizer que o produto é uma variante da família de produtos. Os pontos 10 e 11, bem como os inputs de uma operação da BOO não são para considerar no modelo de dados do sprint 1.<br><br>
Para efeitos da modelação de dados do sprint1, assume-se que a BOM e a BOO são listas:<br><br>
-BOM: Lista de todos os materiais, componentes e produtos (desenvolvidos pelo fabricante) que fazem parte do produto, incluindo a respetiva quantidade.<br>
-BOO: Lista de tipos de operações necessárias para produzir um produto.

> **Client Email:**<br> Relativamente ao PI, na perspectiva de BDDAD, temos os seguintes conceitos: <br>
[Cliente, Encomenda, Família de produto, Produto, BOM de um produto, BOO de uma família de produtos, Operação da BOO (tipo de operação), Tipo de workstation onde uma operação pode ser realizada, Ordem de fabrico de um conjunto de produtos iguais (mesmo produto, exatamente) correspondente a parte de uma encomenda, Operação de uma ordem de fabrico, Workstation onde a operação da ordem de fabrico é realizada] <br><br>
Para já, podemos dizer que o produto é uma variante da família de produtos. Os pontos 10 e 11, bem como os inputs de uma operação da BOO não são para considerar no modelo de dados do sprint 1.
Para efeitos da modelação de dados do sprint1, assume-se que a BOM e a BOO são listas:
BOM – Lista de todos os materiais, componentes e produtos (desenvolvidos pelo fabricante) que fazem parte do produto, incluindo a respetiva quantidade.
BOO – Lista de tipos de operações necessárias para produzir um produto.
Lembro que a invenção de requisitos é um erro.<br>
Cumprimentos, Angelo Martins

> **Client Email:**<br> Relativamente ao PI, na perspectiva de BDDAD, temos os seguintes conceitos: <br>
[Cliente, Encomenda, Família de produto, Produto, BOM de um produto, BOO de uma família de produtos, Operação da BOO (tipo de operação), Tipo de workstation onde uma operação pode ser realizada, Ordem de fabrico de um conjunto de produtos iguais (mesmo produto, exatamente) correspondente a parte de uma encomenda, Operação de uma ordem de fabrico, Workstation onde a operação da ordem de fabrico é realizada] <br><br>
Para já, podemos dizer que o produto é uma variante da família de produtos. Os pontos 10 e 11, bem como os inputs de uma operação da BOO não são para considerar no modelo de dados do sprint 1.
Para efeitos da modelação de dados do sprint1, assume-se que a BOM e a BOO são listas:
BOM – Lista de todos os materiais, componentes e produtos (desenvolvidos pelo fabricante) que fazem parte do produto, incluindo a respetiva quantidade.
BOO – Lista de tipos de operações necessárias para produzir um produto.
Lembro que a invenção de requisitos é um erro.<br>
Cumprimentos, Angelo Martins

> **Client Email:**<br> O ProductFamily é importante para efeitos de planeamento da produção, uma vez que a BOO corresponde ao ProductFamily.

> **Client Email:**<br>
Regarding sprint 1 of your DBDDA project, if you feel that you should use any of the following concepts, please don't: <br><br>
machine<br>
machine operator<br>
employee<br>
shopping cart<br>
invoice<br>
payment<br>
workstation schedule<br>
any type of schedule<br><br>
Furthermore, BOM and BOO are two completely independent lists. Yes, lists, not trees nor graphs. The BOO has no reference to inputs and outputs (materials, products, etc.). The BOM has no reference to operations. In the next sprint this will evolve and become more complicated.

> **Client Email:**<br> O ProductFamily é importante para efeitos de planeamento da produção, uma vez que a BOO corresponde ao ProductFamily.

### 1.3. Acceptance Criteria

* **AC1:** Minimum acceptance criteria: only the User Stories with data allowing their proper functioning will be evaluated.
* **AC2:** Minimum expected requirement: demonstrated with data imported from the legacy system.
* **AC3:** Minimum requirement above the expected: demonstrated with data provided for Sprint 1 evaluation.

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" as the database must exist before querying the data."
* There is a dependency on "USBD04 - Import Data from Legacy System" as the database must have data in it for the queries to run."     

### 1.5 Input and Output Data

**Input Data:**

* Typed data: Operations
* Selected data: n/a

**Output Data:**

* Operation ID
* Operation Name

### 1.6. System Sequence Diagram (SSD)

* No diagram

### 1.7 Other Relevant Remarks

* Nothing yet
