CREATE TABLE cursos
(
   id BIGINT NOT NULL AUTO_INCREMENT,
   nome VARCHAR(150) NOT NULL,
   titulo VARCHAR(255) NOT NULL,
   sub_titulo VARCHAR(255) ,
   data_inicio DATE NOT NULL,
   data_fim DATE NOT NULL,
   valor_matricula DECIMAL(19,2),
   valor_material DECIMAL(19,2),
   PRIMARY KEY(id) 
);