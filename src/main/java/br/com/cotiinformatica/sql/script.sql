-- Cadastrando os perfis
INSERT INTO perfil(id, nome)
VALUES(gen_random_uuid(), 'Administrador');

INSERT INTO perfil(id, nome)
VALUES(gen_random_uuid(), 'Operador');

-- Consultando os perfis cadastrados
SELECT
	id, nome
FROM
	perfil
ORDER BY
	nome;
	
SELECT * FROM perfil WHERE nome = 'Operador';
SELECT * FROM perfil WHERE nome = 'Administrador';