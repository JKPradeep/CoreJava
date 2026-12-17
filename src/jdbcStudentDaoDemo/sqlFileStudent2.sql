create database studentrepo;

use studentrepo;

create table student_dtls (sId int primary key,  sName varchar(40));
drop table student_dtls;

insert into student_dtls values (1, "Pradeep");
insert into student_dtls values (2, "Kasi");
insert into student_dtls values (3, "Satya");


select * from student_dtls;
select * from student_dtls where sId = 2;

update student_dtls SET sName = "Jalla" where sId = 2;

delete from student_dtls where sId = 2;
