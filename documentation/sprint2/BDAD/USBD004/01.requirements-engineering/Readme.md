# USBD04 - Import data from a legacy system


## 1. Requirements Engineering

### 1.1. User Story Description

As a Product Owner, I want to import data from a legacy system, on a spreadsheet, and load it into the new system.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> In this component, a Database should be designed to model an industrial facility that would support the following
User Stories (USs).

**From the client clarifications:**

> **Question:**  did not find it clear what is supposed to be done. Should we be capable of exporting the DB contents to excel/spreadsheet? And i do not understand with "Automatic generation of SQL input code from the spreadsheet", are we supposed to import data from or to a spreadsheet?
> 
> **Answer:** You will be provided a spreedsheet with data from a legacy system and you will have to import that data into the new database model you are developing. The data will not be normalized and will not fit directly into the new model. You will be required to process that data in order to be able to load it into the new system.

> **Question:** Hello, in the BOM sheet provided in the legacy system file the parts don't have a name, only a description. Assuming that the parts are also products, how are we able to turn them into products in the new data base system without knowing their name?
>
> **Answer:** Not all parts are products. If a part is also a product, I would design the model so that the ProductID of that product is the same as the PartNumber (one to one relationship between Product and Part).

> **Question:** Good afternoon, we are having some trouble understanding how we should import the data from the legacy system. So, basically, in the assignment, we were told that a customer should have their contact information, which is not present in the datasheet, we were also told that the identifier of a customer should be the "VAT"/"NIF", should we completely ignore the clientID? We were also told that the customers could be individuals or enterprises, and the datasheet also lacks that information.
> 
> **Answer:** Do whatever you have to do to load the data into the new system. If some data is mandatory in the new system and is absent in the legacy data, you may have to add it.

> **Client Email:**<br> Boa tarde,<br>
Junto envio algumas notas sobre o modelo de dados do sprint 1 do projeto:<br><br>
-As operações não têm  qualquer referência a inputs/outputs, daqui resultando que a BOO e a BOM são completamente independentes.<br>
-A BOO é uma lista de operações para construir produtos de uma família, pelo que todos os produtos da mesma família têm a mesma BOO.<br>
-Uma Production Order está relacionada com uma linha da encomenda, nunca diretamente com um produto ou família de produto.<br>
-Não tentem representar o escalonamento da produção, isto é, modelar o conjunto das operações realizadas para dar cumprimento às diferentes Production Orders. Obrigava a definir os inputs/outputs das operações.
<br>-Materiais e componentes são garantidamente coisas diferentes.<br>
-A BOM de um produto inclui todos os elementos incorporados no produto, sejam eles componentes, materiais ou outros produtos.
<br>-Se um produto é uma variante doutro então isso quer dizer que é outro produto com a sua própria BOM.
<br>-A demonstração em BDDAD terá de usar o Dataset01_v2. Por favor verifiquem que o conseguem processar.
<br><br>Se não concordarem com algumas das notas acima, por favor estejam à vontade para as ignorar. Mas deverão justificar as vossas escolhas na defesa.
Cumprimentos,
Angelo Martins
<br><br>**Nota adicional sobre este email - "A demonstração em BDDAD terá de usar o Dataset01_v2" foi alterado num email com data superior a indicar que para avaliação seria o template do ficheiro mais recente "Dataset02_v2.xlsx"**

> **Client Email:**<br> Peço desculpa, mas a versão correta do dataset é Dataset02_v2.

> **Client Email:**<br> O ProductFamily é importante para efeitos de planeamento da produção, uma vez que a BOO corresponde ao ProductFamily.

> **Client Email:**<br> The Dataset 02 v2 (available in moodle) will be the one used in the sprint 1 assessment.

> **Client Email:**<br> Não sei se um quadrado de aço inox é material ou componente. Pode ser os dois.
Parafusos garantidamente que são componentes.

> **Client Email:**<br> Considerar que apenas o tamanho e cor poderão ser as únicas variantes de um produto é duma pobreza extrema. Trata-se de um exemplo muito simples. Na prática, pode variar imensa coisa entre produtos.
<br><br>Para tornar a coisa minimamente gerível, considera-se que um produto é uma variante de uma família de produtos, porque tem algo que o diferencia do resto da família (tamanho, material, cor, etc.).


### 1.3. Acceptance Criteria

* **AC1:** Minimum expected requirement: manual creation of the data input scripts.
* **AC2:** Minimum requirement above the expected: automatic generation of SQL
  input code from the spreadsheet (e.g., Excel formulas, scripts in any other
  language, etc.).
* **AC3:** Data from legacy system must be adapted to fit into the new database.
* **AC4:** It's not normalized and it should not be used as a template for the new system. It may not be completely correct
* **AC5:** The input script must follow the SQL rules.
* **AC6:** The dataset template is alike "Dataset02_v2" (latest version)
* **AC7:** If there is data missing on the Dataset and its mandatory on the new system, it must be added manually.
* **AC8:** Not all parts are products. May also be components or materials
* **AC9:** The products are a variant of a product family with some characteristics that differentiate it from the rest of the family
* **AC10:** Regarding the development of the database, one operation is related with one or more workstation type.

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Relational model to be instantiated (physical level) as the database must be operational in order to receive data from a legacy system.
* There is a dependency on "USBD02 - relational model to be created (logical level) since it is the first step to develop a database that works as expected.

### 1.5 Input and Output Data

**Input Data:**

* An excel file with legacy system data to be imported to the new system

**Output Data:**

* .sql file with all SQL input code to be imported to the new database

### 1.6. System Sequence Diagram (SSD)

* No diagram


### 1.7 Other Relevant Remarks

* The automatic generation of SQL input code from the spreadsheet will be done through a program developed in Java language.