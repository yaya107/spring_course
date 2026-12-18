insert into coffee (id, name, price) values (1, 'Granador', 10);
insert into coffee (id, name, price) values (2, 'Tres Puntas', 70);
insert into coffee (id, name, price) values (3, 'Estrellas', 4);

insert into review (id, author, comment, rating, coffee_id) values (1, 'Ana', 'Intense', 5, 1);
insert into review (id, author, comment, rating, coffee_id) values (2, 'Beto', 'Equilibre', 4, 1);
insert into review (id, author, comment, rating, coffee_id) values (3, 'Cleo', 'Trop fort', 2, 2);

alter table coffee alter column id restart with 100;
alter table review alter column id restart with 100;