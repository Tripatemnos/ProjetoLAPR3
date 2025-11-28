# USBD02 - Create Logical Model

## 1. Requirements Engineering

### 1.1. User Story Description

As a Product Owner, I want the relational model to be created (logical level).

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> In this component, a Database should be designed to model an industrial facility that would support the following
User Stories (USs).

**From the client clarifications:**
> **Question:** <br>Boa noite, uma das frases do "Announcements Esclarecimentos sobre PI" foi a seguinte:
"Para já, podemos dizer que o produto é uma variante da família de produtos." <br><br>
Uma vez que no enunciado do projeto fala em produtos terem variantes que diferem em tamanho e cores, fiquei confuso com
a frase anterior. É suposto considerar parametros como tamanho e cores em Produto sendo esses variante da Familia de Produtos? Ou haver Familia de Produtos, Produto e ainda Variante do Produto?
>
> **Answer:** Considerar que apenas o tamanho e cor poderão ser as únicas variantes de um produto é duma pobreza extrema.
Trata-se de um exemplo muito simples.<br><br> Na prática, pode variar imensa coisa entre produtos.
Para tornar a coisa minimamente gerível, considera-se que um produto é uma variante de uma família de produtos, porque
tem algo que o diferencia do resto da família (tamanho, material, cor, etc.).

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

> **Client Email:**<br> Dear students,
If the legacy system supported exactly the same concepts that the new one and the databases were the same, what would be the point of designing a new database?!
So, the legacy system didn't have the "Product Family" concept. Welcome to real life! <br><br>
You have to take these differences in account when importing data to the new system. "Product Family" is a central concept in the new system, so that the BOO applies this concept, not the product.
Best regards,

> **Client Email:**<br> O ProductFamily é importante para efeitos de planeamento da produção, uma vez que a BOO corresponde ao ProductFamily.

> **Client Email:**<br>
Há uma relação 1:N entre WorkstationType e Workstation. É o normal quando nos referimos a um "tipo" de qualquer coisa. Pode haver várias workstations do mesmo tipo.<br><br>
Também é óbvio que as operações são realizadas por workstations, não WorkstationType. O contrário não fazia qualquer sentido, não é verdade?<br><br>
Mas não fazia qualquer sentido alguém dizer que uma operação da BOO seria realizada numa Workstation em particular, porque estaria a fazer-se escalonamento na fase de projeto do produto. Uma operação está relacionada com uma ou mais entidades do tipo WorkstationType e, aquando do escalonamento da produção, faz-se a atribuição a uma workstation em concreto. Mas o escalonamento da produção nada tem a ver com o trabalho de BDDAD do sprint 1.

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

### 1.3. Acceptance Criteria

* **AC1:** The data model should cover the industrial facility’s activity described in the document, as well as any
  additional requirements resulting from the provided user stories.
* **AC2:** Minimum expected requirement: a complete model in Visual Paradigm, including all connections and constraints,
  which allows the physical model script to be automatically generated.
* **AC3:** Minimum requirement above the expected: the presentation of a conceptual model developed in Visual Paradigm
  in addition to the expected level.
* **AC4:** The products are a variant of a product family with some characteristics that differentiate it from the rest of the family
* **AC5:** One operation is related with one or more workstation type.
* **AC6:** For sprint1, BOO and BOM are considered lists.
* **AC7:** Production order corresponds to a part of a client order for only one product
* **AC8:** The Bill of Materials may contain Materials, components and/or Product parts
* **AC9:** The logical model must include primary keys, foreign keys and relationships between tables

### 1.4. Found out Dependencies

* There is a dependency on "USLP01 - Create a Domain Model" in order to better understand the business model context first.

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