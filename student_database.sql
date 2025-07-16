create table student (
       roll numeric(8, 0),
       student_name varchar(100),
       score numeric(2, 0),
       semester numeric(1, 0),
       joining_date date,
       address varchar(200),
       primary key (roll)
);

create table student_email (
       roll numeric(8, 0),
       email varchar(100),
       primary key (roll),
       constraint student_email_fk foreign key (roll) references student(roll) on delete cascade on update cascade
);

create table student_phone (
       roll numeric(8, 0),
       phone_number numeric(10, 0),
       primary key (roll),
       constraint student_phone_fk foreign key (roll) references student(roll) on delete cascade on update cascade
);

create table department (
       department_id varchar(5),
       department_name varchar(200),
       primary key (department_id)
);

create table student_department (
       roll numeric(8, 0),
       department_id varchar(5),
       primary key (roll),
       constraint student_department_roll_fk foreign key (roll) references student(roll) on delete cascade on update cascade,
       constraint student_department_id_fk foreign key (department_id) references department(department_id) on delete cascade on update cascade
);

create table course (
       course_id varchar(15),
       course_name varchar(100),
       tenure numeric(2, 0),
       credit numeric(1, 0),
       primary key (course_id)
);

create table offers (
       course_id varchar(15),
       department_id varchar(5),
       primary key (course_id),
       constraint offers_course_id_fk foreign key (course_id) references course(course_id) on delete cascade on update cascade,
       constraint offers_department_id_fk foreign key (department_id) references department(department_id) on delete cascade on update cascade
);
