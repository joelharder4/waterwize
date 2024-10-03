use template_db;

create table if not exists note
(
    id int auto_increment comment 'Primary Key'
    primary key,
    text varchar(255) null,
    status varchar(15) default 'Not Started',
    due_date DATE default '0000-00-00'
);