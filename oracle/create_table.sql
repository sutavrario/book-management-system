CREATE TABLE BOOKS(
                      BOOK_ID NUMBER PRIMARY KEY,
                      TITLE VARCHAR2(100) NOT NULL,
                      AUTHOR VARCHAR2(100),
                      PRICE NUMBER(10,2),
                      CATEGORY VARCHAR2(50)
);