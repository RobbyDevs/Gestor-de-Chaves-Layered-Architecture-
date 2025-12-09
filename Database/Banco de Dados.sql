-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Tempo de geração: 15/11/2025 às 22:49
-- Versão do servidor: 10.4.32-MariaDB
-- Versão do PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Banco de dados: `gestor_chaves`
--

-- --------------------------------------------------------

--
-- Estrutura para tabela `laboratorios`
--

CREATE TABLE `laboratorios` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `disponivel` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `laboratorios`
--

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

-- --------------------------------------------------------

--
-- Estrutura para tabela `registros`
--

CREATE TABLE `registros` (
  `id` int(11) NOT NULL,
  `id_usuario_solicitante` int(11) NOT NULL,
  `id_usuario_devolvedor` int(11) DEFAULT NULL,
  `id_laboratorio` int(11) NOT NULL,
  `hora_solicitacao` datetime NOT NULL,
  `hora_devolucao` datetime DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `registros`
--

INSERT INTO `registros` (`id`, `id_usuario_solicitante`, `id_usuario_devolvedor`, `id_laboratorio`, `hora_solicitacao`, `hora_devolucao`) VALUES
(66, 4, 1, 1, '2025-07-21 21:06:36', '2025-11-15 17:37:55'),
(67, 1, 1, 2, '2025-08-23 19:02:08', '2025-10-23 16:10:54'),
(68, 1, 1, 3, '2025-08-23 19:19:55', '2025-10-23 07:25:49'),
(69, 1, 1, 1, '2025-10-23 08:01:18', '2025-11-15 17:37:55'),
(70, 1, 1, 10, '2025-10-23 08:42:51', '2025-10-23 08:47:02'),
(71, 4, 1, 10, '2025-10-23 08:46:27', '2025-10-23 08:47:02'),
(72, 1, 1, 11, '2025-10-23 08:47:28', '2025-10-23 16:09:59'),
(73, 1, 1, 2, '2025-10-23 13:54:03', '2025-10-23 16:10:54'),
(74, 1, 1, 1, '2025-10-23 16:09:43', '2025-11-15 17:37:55'),
(75, 1, NULL, 1, '2025-11-15 17:48:28', NULL);

-- --------------------------------------------------------

--
-- Estrutura para tabela `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `nome` varchar(100) NOT NULL,
  `matricula` varchar(20) NOT NULL,
  `email` varchar(100) NOT NULL,
  `senha` varchar(100) NOT NULL,
  `tipo` varchar(20) NOT NULL,
  `curso` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Despejando dados para a tabela `usuarios`
--

INSERT INTO `usuarios` (`id`, `nome`, `matricula`, `email`, `senha`, `tipo`, `curso`) VALUES
(1, 'Administrador', '0001', 'admin@chaves.com', 'admin123', 'adm', NULL),
(2, 'r', '1', 'r@gmail.com', 's123', 'aluno', NULL),
(3, 'rsm', '1223', 'r.com', '123', 'admin', NULL),
(4, 'Robert Cruz', '12121213', 'rsm@gmail.com', 'ASD', 'professor', NULL),
(5, 'Luquinhas', '12344', 'lucasfdsilva@gmail.com', 'Lucas', 'aluno', NULL),
(6, 'asda', '141', 'asda', '12', 'professor', NULL),
(7, 'Matheus Nobre', '12345', 'theus@gmail.com', '123', 'Aluno', NULL),
(8, 'Robert Cruz', '20230098', 'robertcruzsm@gmail.com', 'M@rialva2022', 'Aluno', NULL);

--
-- Índices para tabelas despejadas
--

--
-- Índices de tabela `laboratorios`
--
ALTER TABLE `laboratorios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `nome` (`nome`);

--
-- Índices de tabela `registros`
--
ALTER TABLE `registros`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_usuario_solicitante` (`id_usuario_solicitante`),
  ADD KEY `id_usuario_devolvedor` (`id_usuario_devolvedor`),
  ADD KEY `id_laboratorio` (`id_laboratorio`);

--
-- Índices de tabela `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `matricula` (`matricula`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT para tabelas despejadas
--

--
-- AUTO_INCREMENT de tabela `laboratorios`
--
ALTER TABLE `laboratorios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT de tabela `registros`
--
ALTER TABLE `registros`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=76;

--
-- AUTO_INCREMENT de tabela `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- Restrições para tabelas despejadas
--

--
-- Restrições para tabelas `registros`
--
ALTER TABLE `registros`
  ADD CONSTRAINT `registros_ibfk_1` FOREIGN KEY (`id_usuario_solicitante`) REFERENCES `usuarios` (`id`),
  ADD CONSTRAINT `registros_ibfk_2` FOREIGN KEY (`id_usuario_devolvedor`) REFERENCES `usuarios` (`id`),
  ADD CONSTRAINT `registros_ibfk_3` FOREIGN KEY (`id_laboratorio`) REFERENCES `laboratorios` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
