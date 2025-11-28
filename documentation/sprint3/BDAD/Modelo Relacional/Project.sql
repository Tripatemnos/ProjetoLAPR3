    CREATE TABLE Product (
      idProduct             varchar(255) NOT NULL,
      nameP                 varchar(255) NOT NULL,
      description           varchar(255) NOT NULL,
      ProductFamilyfamilyId integer NOT NULL,
      PRIMARY KEY (idProduct));
    CREATE TABLE BOM (
      idProduct  varchar(255) NOT NULL,
      PartpartID varchar(255) NOT NULL,
      quantity   integer NOT NULL,
      PRIMARY KEY (idProduct,
      PartpartID));
    CREATE TABLE "Order" (
      oID           integer NOT NULL,
      idProduct     varchar(255) NOT NULL,
      idClient      integer NOT NULL,
      quantityOrder integer NOT NULL,
      dateOrder     date NOT NULL,
      dateDelivery  date NOT NULL,
      PRIMARY KEY (oID,
      idProduct,
      idClient));
    CREATE TABLE BOO (
      booId            integer NOT NULL,
      OperationopID    integer NOT NULL,
      ProductidProduct varchar(255) NOT NULL,
      BOObooId         integer,
      PRIMARY KEY (booId));
    CREATE TABLE Operation (
      opID          integer NOT NULL,
      descriptionOP varchar(255) NOT NULL,
      maxExecTime   varchar(8) NOT NULL,
      PRIMARY KEY (opID));
    CREATE TABLE Workstation (
      wsID        integer NOT NULL,
      nameWs      varchar(255) NOT NULL,
      description varchar(255) NOT NULL,
      execTime    varchar(8) NOT NULL,
      wtID        varchar(255) NOT NULL,
      PRIMARY KEY (wsID));
    CREATE TABLE WorkstationType (
      wtID          varchar(255) NOT NULL,
      OperationType integer NOT NULL,
      PRIMARY KEY (wtID));
    CREATE TABLE Client (
      idClient   integer NOT NULL,
      clientName varchar(255) NOT NULL,
      vatin      varchar(255) NOT NULL,
      address    varchar(255) NOT NULL,
      zip        varchar(255) NOT NULL,
      town       varchar(255) NOT NULL,
      country    varchar(255) NOT NULL,
      email      varchar(255) NOT NULL,
      phone      integer NOT NULL,
      status     varchar(255) NOT NULL,
      PRIMARY KEY (idClient));
    CREATE TABLE ProductFamily (
      familyId   integer NOT NULL,
      familyName varchar(255) NOT NULL,
      PRIMARY KEY (familyId));
    CREATE TABLE WorkstationTypesOP (
      opID integer NOT NULL,
      wtID varchar(255) NOT NULL,
      PRIMARY KEY (opID,
      wtID));
    CREATE TABLE ProductOrder (
      OrderoID         integer NOT NULL,
      OrderidProduct   varchar(255) NOT NULL,
      OrderidClient    integer NOT NULL,
      ProductidProduct varchar(255) NOT NULL,
      PRIMARY KEY (OrderoID,
      OrderidProduct,
      OrderidClient,
      ProductidProduct));
    CREATE TABLE Part (
      partID          varchar(255) NOT NULL,
      descriptionPart varchar(255) NOT NULL,
      typePart        varchar(255) NOT NULL,
      unit            varchar(255) NOT NULL,
      PRIMARY KEY (partID));
    CREATE TABLE BOOParts (
      PartpartID varchar(255) NOT NULL,
      BOObooId   integer NOT NULL,
      quantity   integer NOT NULL,
      PRIMARY KEY (PartpartID,
      BOObooId));
    CREATE TABLE Stock (
      stockId          integer NOT NULL,
      SupliersuplierID integer NOT NULL,
      PartpartID       varchar(255) NOT NULL,
      quantityStocked  integer NOT NULL,
      quantityMinOrder integer NOT NULL,
      reservedParts    integer NOT NULL,
      PRIMARY KEY (stockId,
      SupliersuplierID,
      PartpartID));
    CREATE TABLE OrderStock (
      stockOrderId          integer NOT NULL,
      StockstockId          integer NOT NULL,
      StockPartpartID       varchar(255) NOT NULL,
      StockSupliersuplierID integer NOT NULL,
      quantityOrdered       integer NOT NULL,
      unitPrice             integer NOT NULL,
      dateOrderS            date NOT NULL,
      dateDeliveryS         date,
      PRIMARY KEY (stockOrderId,
      StockstockId,
      StockPartpartID,
      StockSupliersuplierID));
    CREATE TABLE Suplier (
      suplierID   integer NOT NULL,
      suplierName varchar(255) NOT NULL,
      PRIMARY KEY (suplierID));
    ALTER TABLE "Order" ADD CONSTRAINT FKOrder87704 FOREIGN KEY (idClient) REFERENCES Client (idClient);
    ALTER TABLE Product ADD CONSTRAINT FKProduct639245 FOREIGN KEY (ProductFamilyfamilyId) REFERENCES ProductFamily (familyId);
    ALTER TABLE BOO ADD CONSTRAINT FKBOO942258 FOREIGN KEY (OperationopID) REFERENCES Operation (opID);
    ALTER TABLE BOM ADD CONSTRAINT FKBOM964024 FOREIGN KEY (idProduct) REFERENCES Product (idProduct);
    ALTER TABLE WorkstationTypesOP ADD CONSTRAINT FKWorkstatio348728 FOREIGN KEY (opID) REFERENCES Operation (opID);
    ALTER TABLE WorkstationTypesOP ADD CONSTRAINT FKWorkstatio824085 FOREIGN KEY (wtID) REFERENCES WorkstationType (wtID);
    ALTER TABLE Workstation ADD CONSTRAINT FKWorkstatio803130 FOREIGN KEY (wtID) REFERENCES WorkstationType (wtID);
    ALTER TABLE ProductOrder ADD CONSTRAINT FKProductOrd118696 FOREIGN KEY (OrderoID, OrderidProduct, OrderidClient) REFERENCES "Order" (oID, idProduct, idClient);
    ALTER TABLE ProductOrder ADD CONSTRAINT FKProductOrd725802 FOREIGN KEY (ProductidProduct) REFERENCES Product (idProduct);
    ALTER TABLE BOM ADD CONSTRAINT FKBOM185066 FOREIGN KEY (PartpartID) REFERENCES Part (partID);
    ALTER TABLE BOO ADD CONSTRAINT FKBOO749441 FOREIGN KEY (ProductidProduct) REFERENCES Product (idProduct);
    ALTER TABLE BOOParts ADD CONSTRAINT FKBOOParts582901 FOREIGN KEY (PartpartID) REFERENCES Part (partID);
    ALTER TABLE BOOParts ADD CONSTRAINT FKBOOParts590738 FOREIGN KEY (BOObooId) REFERENCES BOO (booId);
    ALTER TABLE Stock ADD CONSTRAINT FKStock337040 FOREIGN KEY (PartpartID) REFERENCES Part (partID);
    ALTER TABLE OrderStock ADD CONSTRAINT FKOrderStock73789 FOREIGN KEY (StockstockId, StockSupliersuplierID, StockPartpartID) REFERENCES Stock (stockId, SupliersuplierID, PartpartID);
    ALTER TABLE Stock ADD CONSTRAINT FKStock558976 FOREIGN KEY (SupliersuplierID) REFERENCES Suplier (suplierID);
