create table if not exists Course(
    cid varchar(10) not null,
    name varchar(100) not null,
    author varchar(50) not null,
    publisher varchar(50) not null
);

create table if not exists Student(
    sid varchar(10) not null,
    password varchar(50) not null
);

create table if not exists Taken(
    sid varchar(10) not null,
    cid varchar(10) not null
);