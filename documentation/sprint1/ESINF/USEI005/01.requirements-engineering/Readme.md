# USEI005 - Workstation Operation Time and Efficiency Sorted by Execution Percentage


## 1. Requirements Engineering

### 1.1. User Story Description

Present a list of workstations with total time of operation, and percentages relative to the operation time and total execution time, sorted in ascending order.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**


> The production system must provide details about each workstation’s operational efficiency, specifically showing the time spent on each operation and calculating the percentage relative to both the operation time and the total time used across all workstations.

**From the client clarifications:**

> **Question:** Can be more explicit when you refer "sorted in ascending order of the percentage of execution time relative to the total time.", the total time is refered previously as "total execution time" ?
> 
> **Answer:** The goal is to show significance of each machine labour time compared to total labour of the process! Since all machines would be shown in the list, ordering it by the percentage (significance) looks reasonable.

> **Question:** Boa tarde, sendo o nosso grupo de 2 elementos em ESINF, foi-nos dito para não fazer a USEI02, USEI03, USEI04, and USEI06.Na USEI05, teremos na mesma que fazer um simulador que processa os artigos para conseguir obter os tempos de execução? Quais são os critérios nesse caso?Obrigada.
>
> **Answer:** Boa noite,creio que deve colocar essa questão aos docentes que definiram essas US para a realização.De qualquer forma eu não percebo como pode realizar a USEI05 sem fazer a USEI02, aliás nem percebo o que sobra da aplicação se não faz a USEI02.

### 1.3. Acceptance Criteria
* **AC1:** If simulation data is missing, the system should prompt the user to select the necessary CSV files for simulation.
* **AC2:** The system must sort the workstation list in ascending order of the percentage of execution time relative to the total time.

### 1.4. Found out Dependencies

* There is a dependency on "USEI003 - Calculate the total production time for the items."
* There is a dependency on "USEI004 - Calculate execution times by each operation."

### 1.5 Input and Output Data

**Input Data:**

* Typed data: n/a

* Selected data:
      * Option to provide files.csv if simulation data is missing
      * Option to List

**Output Data:**
  * List of workstations with:
* - Total time of operation for each workstation
* - Percentage of execution time relative to each operation
* - Percentage of execution time relative to the total execution time
* (In)Success of the operation
  
### 1.6. System Sequence Diagram (SSD)

* No SSD

### 1.7 Other Relevant Remarks

* Nothing yet