create table categories
(
    id   integer auto_increment
        primary key,
    name varchar(255) not null
);

create table products
(
    id          bigint auto_increment
        primary key,
    name        varchar(255) not null,
    price       decimal(8,2)      not null,
    description varchar(255) not null,
    category_id int          not null,
    constraint products_categories__fk
        foreign key (category_id) references categories (id)
);