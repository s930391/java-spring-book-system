delete from Taken;
delete from Course;
delete from Student;

insert into Course(cid, name, author, publisher)
values('B001','Java SE 17','Oracle','Oracle Press');

insert into Course(cid, name, author, publisher)
values('B002','Spring Boot 實戰','Craig Walls','Manning');

insert into Course(cid, name, author, publisher)
values('B003','Clean Code','Robert C. Martin','Prentice Hall');

insert into Student(sid, password)
values('aaa','123');

insert into Student(sid, password)
values('bbb','123');