
-- ==========================================
-- CRIAÇÃO DO BANCO DE DADOS
-- ==========================================

CREATE DATABASE IF NOT EXISTS biblioteca;

USE biblioteca;


-- ==========================================
-- ALUNO
-- ==========================================

CREATE TABLE Aluno (
    id INT AUTO_INCREMENT PRIMARY KEY,
    matricula INT,
    nome VARCHAR(255),
    cpf VARCHAR(14),
    endereco VARCHAR(255)
);


-- ==========================================
-- AREA
-- ==========================================

CREATE TABLE Area (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255),
    descricao VARCHAR(255)
);


-- ==========================================
-- AUTOR
-- ==========================================

CREATE TABLE Autor (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255),
    sobrenome VARCHAR(255),
    titulacao VARCHAR(255)
);


-- ==========================================
-- TITULO
-- Cada Titulo pertence a uma Area.
-- Uma Area pode possuir vários Titulos.
-- ==========================================

CREATE TABLE Titulo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255),
    prazo INT,
    edicao INT,
    ano INT,
    area_id INT NOT NULL,

    FOREIGN KEY (area_id) REFERENCES Area(id)
);


-- ==========================================
-- LIVRO
-- Cada Livro pertence a um Titulo.
-- Um Titulo pode possuir vários Livros.
-- ==========================================

CREATE TABLE Livro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    disponivel BOOLEAN,
    exemplarBiblioteca BOOLEAN,
    titulo_id INT NOT NULL,

    FOREIGN KEY (titulo_id) REFERENCES Titulo(id)
);


-- ==========================================
-- EMPRESTIMO
-- Cada Emprestimo pertence a um Aluno.
-- ==========================================

CREATE TABLE Emprestimo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dataEmprestimo DATE,
    dataPrevista DATE,
    multa FLOAT,
    atraso BOOLEAN,
    dataDevolucao DATE,
    valor FLOAT,
    aluno_id INT NOT NULL,

    FOREIGN KEY (aluno_id) REFERENCES Aluno(id)
);


-- ==========================================
-- DEBITO
-- Cada Debito pertence a um Aluno.
-- ==========================================

CREATE TABLE Debito (
    id INT AUTO_INCREMENT PRIMARY KEY,
    valor FLOAT,
    data DATE,
    aluno_id INT NOT NULL,

    FOREIGN KEY (aluno_id) REFERENCES Aluno(id)
);


-- ==========================================
-- RESERVA
-- Cada Reserva pertence a um Aluno
-- e referencia um Livro.
-- ==========================================

CREATE TABLE Reserva (
    id INT AUTO_INCREMENT PRIMARY KEY,
    data DATE,
    aluno_id INT NOT NULL,
    livro_id INT NOT NULL,

    FOREIGN KEY (aluno_id) REFERENCES Aluno(id),
    FOREIGN KEY (livro_id) REFERENCES Livro(id)
);


-- ==========================================
-- ITEM_EMPRESTIMO
-- Cada ItemEmprestimo pertence a um Emprestimo
-- e referencia um Livro.
-- ==========================================

CREATE TABLE ItemEmprestimo (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dataDevolucao DATE,
    dataPrevista DATE,
    emprestimo_id INT NOT NULL,
    livro_id INT NOT NULL,

    FOREIGN KEY (emprestimo_id) REFERENCES Emprestimo(id),
    FOREIGN KEY (livro_id) REFERENCES Livro(id)
);


-- ==========================================
-- RELACIONAMENTO TITULO x AUTOR
-- Cardinalidade N:N
-- ==========================================

CREATE TABLE TituloAutor (
    titulo_id INT NOT NULL,
    autor_id INT NOT NULL,

    PRIMARY KEY (titulo_id, autor_id),

    FOREIGN KEY (titulo_id) REFERENCES Titulo(id),
    FOREIGN KEY (autor_id) REFERENCES Autor(id)
);
