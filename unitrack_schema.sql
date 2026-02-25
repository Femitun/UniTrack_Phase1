CREATE TABLE Students(
  student_id int,
  _name varchar(255),
  matric_no varchar(255),
  cgpa decimal(5, 2)
);

INSERT INTO Students(student_id, _name, matric_no, cgpa)
VALUES(1, Babafemi, 22cj031086, 4.79);

SELECT * FROM Students
WHERE cgpa > 4.5;