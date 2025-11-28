# USEI06 - Average execution times per operation and the corresponding waiting times


## 1. Requirements Engineering

### 1.1. User Story Description

Present average execution times per operation and the corresponding waiting times

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**


**From the client clarifications:**

> **Question:** Boa noite,\
Quando nos é pedido para calcular os tempos de espera correspondentes ao tempo médio de execução de uma operação, refere-se
> a que? Ao tempo que uma certa operação demora até esta ser executada, sendo o waiting time a soma dos tempos de execução 
> das operações anteriores, ou o tempo que demora até a mesma operação voltar a acontecer?\
>Obrigado, cumprimentos.
> 
> **Answer:** Refiro-me aos tempos que os artigos esperam para serem processados antes de um tipo de operação.\
Por exemplo, se numa cantina houver uma fila para a sopa, depois outra para o prato principal e outra para a sobremesa, 
> eu quero saber quanto tempo um utente espera em cada fila.

> **Question:** Good afternoon,\
>Regarding USEI06, what's the waiting time supposed to be?
>Is it the waiting time of a workstation waiting for an item to start it's operation?\
> For example, press station is waiting for a cut operation to be done first in another station.
> 
> **Answer:** No, average waiting time for items awaiting a specific operation to be carried out on them.\
>Thank you for your time\
> Best regards,
>


### 1.3. Acceptance Criteria


### 1.4. Found out Dependencies

* There is a dependency on "USEI002 - Implement Simulator to Process Items"\
Or
* "USEI008 - Improved version of simulator (by priorities)"


### 1.5 Input and Output Data

**Input Data:**

* Typed data: n/a

* Selected data: n/a

**Output Data:**

* Average execution times per operation
* Average wait time per operation

### 1.6. System Sequence Diagram (SSD)

* No SSD


### 1.7 Other Relevant Remarks

* Nothing yet