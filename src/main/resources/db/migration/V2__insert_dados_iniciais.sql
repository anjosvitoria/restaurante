INSERT INTO mesas (numero, descricao, capacidade) VALUES
    (1, 'Mesa próxima à entrada', 4),
    (2, 'Mesa central', 4),
    (3, 'Mesa próxima à janela', 2),
    (4, 'Mesa família', 6),
    (5, 'Mesa externa', 4);

INSERT INTO categorias_produtos (nome) VALUES
                                            ('Entradas'),
                                            ('Prato principal'),
                                            ('Bebida'),
                                            ('Sobremesa');

INSERT INTO produtos(categorias_id, nome, preco, disponivel, tempo_preparo_minutos)
SELECT id, 'Batata Frita', 28.90, true, 15
FROM categorias_produtos WHERE nome = 'Entradas';

INSERT INTO produtos(categorias_id, nome,preco, disponivel, tempo_preparo_minutos)
SELECT id, 'X-Burguer Artesanal', 34.90, true, 30
FROM categorias_produtos WHERE nome = 'Prato principal';

INSERT INTO produtos(categorias_id, nome, preco, disponivel, tempo_preparo_minutos)
SELECT id, 'Suco Natural', 12.90, true, 5
FROM categorias_produtos WHERE nome = 'Bebida';

INSERT INTO produtos(categorias_id, nome, preco, disponivel, tempo_preparo_minutos)
SELECT id, 'Pudim', 14.90, true, 5
FROM categorias_produtos WHERE nome = 'Sobremesa';