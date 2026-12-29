create table usuario(
    id uuid not null primary key,
    login varchar(20) not null,
    senha varchar(300) not null,
    roles varchar[] not null,

    constraint uk_usuario_login unique (login)
);