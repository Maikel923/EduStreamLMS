-- ======================================================
-- PROYECTO FINAL: EduStream LMS
-- Base de Datos Relacional y Datos de Prueba Completos
-- ======================================================

DROP DATABASE IF EXISTS edustream_db;
CREATE DATABASE edustream_db;
USE edustream_db;

-- 1. Tabla Base: Usuarios
CREATE TABLE usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    tipo_usuario ENUM('ESTUDIANTE', 'PROFESOR') NOT NULL
);

-- 2. Tabla Subclase: Estudiantes
CREATE TABLE estudiantes (
    id_usuario INT PRIMARY KEY,
    carnet VARCHAR(20) UNIQUE NOT NULL,
    carrera VARCHAR(100) NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
);

-- 3. Tabla Subclase: Profesores
CREATE TABLE profesores (
    id_usuario INT PRIMARY KEY,
    especialidad VARCHAR(100) NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
);

-- 4. Tabla de Cursos
CREATE TABLE cursos (
    id_curso INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255) NOT NULL,
    id_profesor INT NOT NULL,
    FOREIGN KEY (id_profesor) REFERENCES profesores(id_usuario) ON DELETE CASCADE
);

-- 5. Tabla de Inscripciones
CREATE TABLE inscripciones (
    id_inscripcion INT AUTO_INCREMENT PRIMARY KEY,
    id_estudiante INT NOT NULL,
    id_curso INT NOT NULL,
    fecha_inscripcion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_estudiante) REFERENCES estudiantes(id_usuario) ON DELETE CASCADE,
    FOREIGN KEY (id_curso) REFERENCES cursos(id_curso) ON DELETE CASCADE,
    UNIQUE (id_estudiante, id_curso)
);

-- ======================================================
-- DATOS DE PRUEBA (Clave en texto normal: 1234 -> MD5)
-- ======================================================

-- Profesor 1 (id_usuario = 1)
INSERT INTO usuarios (nombre, correo, contrasena, tipo_usuario) 
VALUES ('Pablo Cordero', 'pcordero@utc.ac.cr', '81dc9bdb52d04dc20036dbd8313ed055', 'PROFESOR');
INSERT INTO profesores (id_usuario, especialidad) 
VALUES (LAST_INSERT_ID(), 'Programación Orientada a Objetos y Java');

-- Profesor 2 (id_usuario = 2)
INSERT INTO usuarios (nombre, correo, contrasena, tipo_usuario) 
VALUES ('Brandon Araya', 'baraya@utc.ac.cr', '81dc9bdb52d04dc20036dbd8313ed055', 'PROFESOR');
INSERT INTO profesores (id_usuario, especialidad) 
VALUES (LAST_INSERT_ID(), 'Ingeniería de Software y Redes');

-- Estudiante 1 (id_usuario = 3)
INSERT INTO usuarios (nombre, correo, contrasena, tipo_usuario) 
VALUES ('Dilan Araya', 'daraya@utc.ac.cr', '81dc9bdb52d04dc20036dbd8313ed055', 'ESTUDIANTE');
INSERT INTO estudiantes (id_usuario, carnet, carrera) 
VALUES (LAST_INSERT_ID(), '2026-001', 'Ingeniería en Sistemas');

-- Estudiante 2 (id_usuario = 4)
INSERT INTO usuarios (nombre, correo, contrasena, tipo_usuario) 
VALUES ('Maikel Rojas', 'mrojas@utc.ac.cr', '81dc9bdb52d04dc20036dbd8313ed055', 'ESTUDIANTE');
INSERT INTO estudiantes (id_usuario, carnet, carrera) 
VALUES (LAST_INSERT_ID(), '2026-002', 'Ingeniería en Sistemas');

-- Cursos asignados al Profesor 1 (Pablo Cordero - ID 1)
INSERT INTO cursos (nombre, descripcion, id_profesor) VALUES 
('Programación II', 'POO, herencia, interfaces, excepciones y JDBC en Java', 1),
('Estructuras de Datos', 'Listas enlazadas, pilas, colas y manejo de memoria', 1);

-- Cursos asignados al Profesor 2 (Brandon Araya - ID 2)
INSERT INTO cursos (nombre, descripcion, id_profesor) VALUES 
('Redes de Computadoras I', 'Protocolos TCP/IP, subneteo y enrutamiento', 2),
('Ingeniería de Software', 'Ciclo de vida, requerimientos y arquitectura', 2);

-- Inscripciones iniciales de prueba
INSERT INTO inscripciones (id_estudiante, id_curso) VALUES 
(3, 1),
(4, 3);


