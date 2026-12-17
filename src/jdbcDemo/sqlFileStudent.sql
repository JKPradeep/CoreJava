create database studentdb;

use studentdb;

create table student_details (rollNo int primary key,  stdName varchar(40));
drop table student_details;

insert into student_details values (1, "Pradeep");
insert into student_details values (2, "Kasi");
insert into student_details values (3, "Satya");


select * from student_details;
select * from student_details where rollNo = 2;

update student_details SET stdName = "Jalla" where rollNo = 2;

delete from student_details where rollNo = 2;

