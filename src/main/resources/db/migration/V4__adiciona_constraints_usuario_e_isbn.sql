alter table autor
    add constraint fk_autor_usuario foreign key (id_usuario) references usuario(id);

alter table livro
    add constraint fk_livro_usuario foreign key (id_usuario) references usuario(id),
    add constraint uk_livro_isbn unique (isbn);