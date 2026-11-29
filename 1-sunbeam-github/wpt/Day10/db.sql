CREATE TABLE courses(
    cid INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(20),
    description TEXT,
    fees DECIMAL(9,2),
    image VARCHAR(100)
);

INSERT INTO courses(name,description,fees) VALUES('PG_DAC','Web Development Course',110000);
INSERT INTO courses(name,description,fees) VALUES('PG_DMC','Mobile Development Course',110000);
INSERT INTO courses(name,description,fees) VALUES('PG_DBDA','Big Data Analysis Course',130000);
INSERT INTO courses(name,description,fees) VALUES('PG_DESD','Embeded Course',115000);
INSERT INTO courses(name,description,fees) VALUES('PG_DITISS','Cloud Security Course',120000);