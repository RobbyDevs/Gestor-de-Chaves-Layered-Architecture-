CREATE DATABASE IF NOT EXISTS gestor_chaves;
USE gestor_chaves;
-- drop database gestor_chaves;
-- Tabela usuarios
CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255),
    matricula VARCHAR(100) UNIQUE,
    email VARCHAR(255) UNIQUE,
    senha VARCHAR(255),
    tipo VARCHAR(50)
);

-- Tabela laboratorios
CREATE TABLE laboratorios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255) UNIQUE,
    disponivel TINYINT(1)
);

-- Tabela registros
CREATE TABLE registros (
    id INT PRIMARY KEY AUTO_INCREMENT,
    hora_solicitacao DATETIME NOT NULL,
    hora_devolucao DATETIME NULL,
    id_laboratorio INT,
    id_usuario_solicitante INT,
    id_usuario_devolvedor INT NULL,

    FOREIGN KEY (id_laboratorio) REFERENCES laboratorios(id),
    FOREIGN KEY (id_usuario_solicitante) REFERENCES usuarios(id),
    FOREIGN KEY (id_usuario_devolvedor) REFERENCES usuarios(id)
);


INSERT INTO `laboratorios` (`id`, `nome`, `disponivel`) VALUES
(1, 'Alimentação', 1),
(2, 'Engenharia', 1),
(3, 'Informática', 1),
(4, 'Química I', 1),
(5, 'Química II', 1),
(6, 'Lab 3', 1),
(7, 'Lab 5', 1),
(8, 'Lab 7', 1),
(9, 'Recursos Pesqueiros', 1),
(10, 'Agropecuária', 1),
(11, 'Hardware', 1);

INSERT INTO `usuarios` (`id`, `nome`, `matricula`, `email`, `senha`, `tipo`) VALUES
(1, 'Administrador', '0001', 'admin@chaves.com', 'admin123', 'adm'),
(2, 'r', '1', 'r@gmail.com', 's123', 'aluno'),
(3, 'rsm', '1223', 'r.com', '123', 'admin'),
(4, 'Robert Cruz', '12121213', 'rsm@gmail.com', 'ASD', 'professor'),
(5, 'Luquinhas', '12344', 'lucasfdsilva@gmail.com', 'Lucas', 'aluno'),
(6, 'asda', '141', 'asda', '12', 'professor');


select * from usuarios;