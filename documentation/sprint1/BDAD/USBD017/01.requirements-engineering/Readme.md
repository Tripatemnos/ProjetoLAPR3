# USBD17 - Register an Order in the System

## 1. Requirements Engineering

### 1.1. User Story Description

> As a Production Manager, I want to register an order in the system.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> Internally, an order has a number, the customer’s identification, a list of products, and the expected delivery date and location.  
> Orders can include multiple items, and all items in the same order share the same delivery date and location.  
> Customers are identified by their tax identification number (NIF). Their names, addresses, and contact details are also stored.  
> Customers can be categorized as either individuals or companies.  
> An order can lead to one or more production orders. Different items within the same order must have distinct production orders.

**From the client clarifications:**

> **Question:** In the function to register a new customer order, are we supposed to pass as a parameter the set of Products to be linked to the order being created, or should we have two separate functions? One to create the order and another to add products to that order?
> 
> **Answer:** Would it make sense to create an order without including all the items involved? Would the database be in a valid state?

### 1.3. Acceptance Criteria

* **AC1:** A function must be implemented to create a new order in the system.
* **AC2:** The function should return either the newly created Order ID or an appropriate error message.
* **AC3:** The order must be associated with an active customer.
* **AC4:** The order must be for a product in the current line-up.

### 1.4. Found out Dependencies

* There is a dependency on "USBD03 - Instantiate the Physical Model" since the database must exist for storing orders.
* There is a dependency on "USBD04 - Import Data from Legacy System" to ensure data availability for the queries.

### 1.5 Input and Output Data

**Input Data:**

* Customer ID
* Product ID
* Quantity
* Delivery Date
* Delivery Location

**Output Data:**

* Order ID (if successful)
* Error message (if failed)

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks

* The function should validate that the customer is active and the product is in the current line-up before creating the order.
* The system should handle potential errors such as invalid customer or product IDs.
