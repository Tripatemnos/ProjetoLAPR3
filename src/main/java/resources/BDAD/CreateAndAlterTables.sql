CREATE TABLE CLIENT (
                        idClient number(10) NOT NULL ,
                        clientName varchar2(255) NOT NULL,
                        vatin varchar2(255) NOT NULL,
                        address varchar2(255) NOT NULL,
                        zip varchar2(255) NOT NULL,
                        town varchar2(255) NOT NULL,
                        country varchar2(255) NOT NULL,
                        email varchar2(255) NOT NULL,
                        phone varchar2(255) NOT NULL,
                        status varchar2(255) NOT NULL,
                        PRIMARY KEY (idClient)
);

CREATE TABLE PRODUCTFAMILY (
                               familyID number(10) NOT NULL,
                               nameF varchar2(255) NOT NULL,
                               PRIMARY KEY (familyID)
);

CREATE TABLE PRODUCT (
                         productID varchar2(255) NOT NULL,
                         nameP varchar2(255) NOT NULL,
                         description varchar2(255) NOT NULL,
                         familyP number(10) NOT NULL,
                         PRIMARY KEY (productID)
);

CREATE TABLE ORDERS (
                        oID          number(10) NOT NULL,
                        clientID     number(10) NOT NULL,
                        productID  varchar2(255) NOT NULL,
                        quantityOrder     number(10) NOT NULL,
                        dateOrder    date NOT NULL,
                        dateDelivery date NOT NULL,
                        PRIMARY KEY (oID,productID)
                    );

CREATE TABLE BOM (
                     productID varchar2(255) NOT NULL,
                     partID varchar2(255) NOT NULL,
                     quantityBOM number(10) NOT NULL,
                     PRIMARY KEY (productID,partID)
);

CREATE TABLE OPERATION (
                           opID number(10) NOT NULL,
                           descriptionOP varchar2(255) NOT NULL,
                           PRIMARY KEY (opID)
);


CREATE TABLE WORKSTATIONTYPEOPERATION (
                                 wtID varchar2(255) NOT NULL,
                                 opID varchar2(255) NOT NULL,
                                PRIMARY KEY (wtID, opID)
);

CREATE TABLE WORKSTATIONTYPE (
                                 wtID varchar2(255) NOT NULL,
                                 nameWT varchar2(255) NOT NULL,
                                 PRIMARY KEY (wtID,nameWT)
);

CREATE TABLE WORKSTATION (
                             wsIDW number(10) ,
                             wtIDW varchar2(255),
                             nameW varchar2(255),
                             description varchar2(255),
                             PRIMARY KEY (wsIDW)
);

-- sprint 2
CREATE TABLE PART (
                      partID varchar2(10) NOT NULL,
                      descriptionPart varchar2(255) NOT NULL,
                      typePart varchar2(255) NOT NULL,
                      unit varchar2(255) NOT NULL,
                      PRIMARY KEY (partID, descriptionPart)
);

CREATE TABLE BOO (
    booid varchar2(255) NOT NULL,
    nextBoo varchar2(255) NOT NULL,
    opIDBOO varchar2(255) NOT NULL,
    productID varchar2(255) NOT NULL,
    PRIMARY KEY (booid, nextBoo)
);

CREATE TABLE BOOPARTS (
    booid varchar2(255) NOT NULL,
    partID varchar2(255) NOT NULL,
    quantityPart number(10) NOT NULL,
    PRIMARY KEY (booid, partID)
);



ALTER TABLE ORDERS ADD CONSTRAINT fk_clientID FOREIGN KEY (clientID) REFERENCES CLIENT(idClient);
ALTER TABLE ORDERS ADD CONSTRAINT fk_productID FOREIGN KEY (productID) REFERENCES PRODUCT(productID);

ALTER TABLE PRODUCT ADD CONSTRAINT fk_familyP FOREIGN KEY (familyP) REFERENCES PRODUCTFAMILY(familyID);

ALTER TABLE BOM ADD CONSTRAINT fk_productID FOREIGN KEY (productID) REFERENCES PRODUCT(productID);
ALTER TABLE BOM ADD CONSTRAINT fk_partID FOREIGN KEY (partID) REFERENCES PART(partID);

ALTER TABLE WORKSTATIONTYPEOPERATION ADD CONSTRAINT fk_wtID FOREIGN KEY (wtID) REFERENCES WORKSTATIONTYPE(wtID);
ALTER TABLE WORKSTATIONTYPEOPERATION ADD CONSTRAINT fk_opID FOREIGN KEY (opID) REFERENCES OPERATION(opID);

ALTER TABLE WORKSTATION ADD CONSTRAINT fk_wtIDW FOREIGN KEY (wtIDW) REFERENCES WORKSTATIONTYPE(wtID);

-- sprint 2
ALTER TABLE BOO ADD CONSTRAINT fk_productID FOREIGN KEY (productID) REFERENCES PRODUCT(productID);
ALTER TABLE BOO ADD CONSTRAINT fk_opIDBOO FOREIGN KEY (opIDBOO) REFERENCES OPERATION(opID);

ALTER TABLE BOOPARTS ADD CONSTRAINT fk_booid FOREIGN KEY (booid) REFERENCES BOO(booid);
ALTER TABLE BOOPARTS ADD CONSTRAINT fk_partID FOREIGN KEY (partID) REFERENCES PART(partID);
