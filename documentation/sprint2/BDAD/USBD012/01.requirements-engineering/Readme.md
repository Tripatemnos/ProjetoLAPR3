# USBD12 - Get the List of Parts Used in a Product

## 1. Requirements Engineering

### 1.1. User Story Description

> As a Production Manager, I want to get the list of parts used in a product.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**


> The items produced in a manufacturing facility can be described using a tree-like structure, named BOM (Bill of Materials). The tree represents final products (root), raw materials (leaf nodes), and components (intermediate nodes), as well as the required quantities of each of those elements to produce the final product.  
> A component that is itself a product (subproduct) may have its own BOM, and its components must be included in the list of parts.  
> The result should aggregate quantities, ensuring each part appears only once in the final list. For example, if a part is required by multiple subproducts, its quantity should be summed across all occurrences.  
> The output should be a flat list (not a tree structure) containing all components and raw materials needed for the product.  
> The BOM structure allows for understanding the dependencies between components and raw materials while enabling efficient production planning and resource management.


**From the client clarifications:**

> **Question:** When searching for all the "product parts" of product X, if one of these parts is another product (e.g., Y), should we also display all the parts of product Y?  
>
> **Answer:** The acceptance criterion for USBD12 states:
> "Acceptance criteria: A function should return a cursor with all the product parts and their quantity. The individual components should be included when a part is a subproduct made at the factory."
> It is clear that all Components and RawMaterials of products that are part of the BOM must be included.
> Note that the desired result is a list, not a tree, and the values should be aggregated. In other words, a component cannot appear more than once in the list.

### 1.3. Acceptance Criteria

* **AC1:** A function must return a cursor with all product parts and their respective quantities.
* **AC2:** The individual components must be included when a part is a subproduct produced in the factory.
### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" since the database must exist for querying.
* There is a dependency on "USBD04 - Import Data from Legacy System" to ensure data availability for the queries.

### 1.5 Input and Output Data

**Input Data:**

* The product for which the list of parts is required.

**Output Data:**

* Part ID
* Part Name
* Quantity

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks

* The output should be a list and not a tree structure.
* The data should be aggregated, ensuring no duplicate parts appear in the result.
