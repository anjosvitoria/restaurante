INSERT INTO mesas (numero, descriacao, capacidade) VALUES
                                                         (1, 'Mesa proxima á entrada', 4).
                                                         (2, 'Mesa central', 4),
                                                         (3, 'Mesa próxima à janela', 2),
                                                         (4, 'Mesa familia', 6)
                                                         (5, 'Mesa externa', 4);

INSERT INTO categorias_produtos (nome) VALUES
                                            ('Entradas'),
                                            ('Prato principal'),
                                            ('Bebida'),
                                            ('Sobremesa');

INSERT INTO produtos(categorias_id, nome, preco, disponivel, tempo_preparo_minutos)
SELECT id, 'Batata Frinta', 'Porção de batata frita crocante', 28.9, 15
FROM, categorias_produtos WHERE nome = 'Entradas';

INSERT INTO produtos(categorias_id, nome, preco, disponivel, tempo_preparo_minutos)
SELECT id, 'X-Burguer Artesanal', 'Hambúrguer artesanal com queijo e molho especial', 34.90, 30
FROM, categorias_produtos WHERE nome = 'Pratos Principais';

INSERT INTO produtos(categorias_id, nome, preco, disponivel, tempo_preparo_minutos)
SELECT id, 'Suco Natual', 'Suco natural de frutas', 12.90, 5
FROM, categorias_produtos WHERE nome = 'Bebidas';

INSERT INTO produtos(categorias_id, nome, preco, disponivel, tempo_preparo_minutos)
SELECT id, 'Pudim', 'Pudim tradicional da casa', 14.90, 5
FROM, categorias_produtos WHERE nome = 'Sobremesas';