# USBD05 - Know Orders to be Delivered for Each Product

## 1. Requirements Engineering

### 1.1. User Story Description

>As a Production Manager, I want to know, for each product, the orders
to be delivered (customer, product, quantity, date) within a given time frame.

### 1.2. Customer Specifications and Clarifications

**From the specifications document:**

> Internally, an order has a number, the customer’s identification, a list of products,
and the expected delivery date and location.

> In the production planning module, customer orders are considered, with each order
potentially including multiple items.

>An order can lead to one or more production orders (there may be more than one
production order for the same item, but different items must have distinct production
orders)

**From the client clarifications:**

> **Question:** "As a Production Manager, I want to know, for each product, the orders to be delivered (customer, product, quantity, date) within a given time frame." - Here the date that we want to know is the expected date of delivery of the product or the date in which the it was ordered?
> 
> **Answer:** Please read the user story again. It's quite clear.

> **Question:** The excel's DateDelivery is refering to the expected or actual delivery date?
> 
> **Answer:** Since it's a legacy system, the DateDelivery would be the same for the expected and the actual delivery date.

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
  * The time frame to filter the query.

**Output Data:**

* Customer Order Number
* Customer
* Product
* Quantity
* Delivery Date

### 1.6. System Sequence Diagram (SSD)

No SSD

### 1.7 Other Relevant Remarks

* Nothing yet