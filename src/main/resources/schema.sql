DROP TABLE IF EXISTS TASK;

CREATE TABLE TASK (id number(10) primary key, name varchar(250), priority number(5));

Insert into TASK (id, name, priority) values (101, "Der eine", 20);
Insert into TASK (id, name, priority) values (102, "Der andere", 10);
Insert into TASK (id, name, priority) values (103, "Der ganz andere", 1);
Insert into TASK (id, name, priority) values (104, "Jener", 0);