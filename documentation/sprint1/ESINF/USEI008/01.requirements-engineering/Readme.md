# USEI008 - Improved version of simulator (by priorities)


## 1. Requirements Engineering

### 1.1. User Story Description

Consider an improvement to the simulator developed in USEI02 that takes into account a processing order based on priority.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> The Priority Queue is divided into 3 types : High, Normal and Low.

> A processing order is based into a structured sequence in which production tasks are executed, taking into account the necessary operations, prioritization of items, and efficient resource allocation.

> Simulation V2 requires the selection of data files.csv to provide the necessary input data for prioritized processing.

**From the client clarifications:**

> **Question:** Boa tarde, tendo em conta estas duas US, será necessário termos dois processos de simulação diferentes? Um por ordem de entrada e outro por prioridade do article (e desempatando por ordem de entrada
> 
> **Answer:** O simulador é o mesmo, a única coisa que muda é o critério para a selecção do próximo artigo a ser processado.


> **Question:** In the files provided, one of the parameters is priority.However, this is only to be taken into account in the us8 simulator.My question is the following:In us2, it is not necessary for the simulator to take into account the priority of the items, so it is supposed to read the same format of the file that was provided to us, ignoring the priority parameter, or the file format for the test of this us will not have the priority parameter.Thanks.
>
> **Answer:** Olá,(vou responder em português, para não reduzir as probabilidades de mal-entendidos)por acaso a sua pergunta suscita-me várias perguntas.Já ouviu falar em sessões com o cliente? Qual foi o planeamento que fez para a realização das US no horizonte temporal de 4 semanas? Como é que à entrada da última semana está a colocar questões fundamentais de uma aplicação de simulação? Relativamente à forma como vai processar o ficheiro e afins, tenho a certeza que essa não é uma decisão que caiba ao cliente, certo? Cumprimentos, Jorge Santos

### 1.3. Acceptance Criteria
* **AC1:** The system should prompt the user to select the necessary CSV files for simulation.
* **AC2:** The items in the queue should be assigned, according to their priority (high, normal, low) to the available machine that can perform the required operation in the shortest time.
* **AC3:** Statistical measures should be produced similarly for this variant of the simulator.

### 1.4. Found out Dependencies

* There is a dependency on "USEI01 - Define the Data Structure for csv Files" as the structures defined in USEI01 will be the ones used in USEI02 and USEI08.

### 1.5 Input and Output Data

**Input Data:**

* Typed data: n/a

* Selected data: 
* a csv file containing the items to be processed
* a csv file containing the workstations available

**Output Data:**

* Simulation results presented in order of priority, including:
* - List of prioritized items
* - Details per item, according to the priority criteria
* (In)Success of the operation

### 1.6. System Sequence Diagram (SSD)
* No SSD

### 1.7 Other Relevant Remarks

* Nothing yet