create database if not exists locadora_de_filmes;
use locadora_de_filmes;

create table if not exists filme(
	id int primary key auto_increment,
    titulo varchar(255),
    genero varchar(255),
    diretor varchar(255)
);

create table if not exists cliente(
	id int primary key auto_increment,
    nome varchar(255),
    email varchar(255)
);

create table if not exists locacao(
	id int primary key auto_increment,
    data_locacao varchar(255),
    data_devolucao varchar(255),
    devolvido boolean,
    fk_cliente int,
    fk_filme int,
    foreign key (fk_cliente) references cliente(id),
    foreign key (fk_filme) references filme(id)
);