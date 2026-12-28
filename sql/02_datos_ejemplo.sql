-- Datos de ejemplo para probar y enseñar la aplicación.
-- Todas las cuentas usan la contraseña "leon2026", cifrada con BCrypt.

SET NAMES utf8mb4;

INSERT INTO rol (id, nombre) VALUES
    (1, 'administrador'),
    (2, 'profesor'),
    (3, 'alumno');

INSERT INTO usuario (nombre, contrasena_hash, rol_id) VALUES
    ('admin', '$2a$12$Z5rRI.61gbMz20gwrJsov.U3qiJtR0yPsjlx5W6jAp7.vEqcHOJTS', 1),
    ('marta', '$2a$12$x1dHzn0IZesbSTXb2PSun.GFczqWz7FITGTzEh4g2Mxe2N6jrOa.S', 2),
    ('javier', '$2a$12$t7LPBSaa8WpOGSJKV/jBg.4FQRyBnPG2n/1FNYijVZqy641S7yjSm', 2),
    ('lucia', '$2a$12$YF1x2frSBP53Q5NE1d9zme6Kts/E25/DzA4KbxVo1OSIqjIFQ7jwK', 3),
    ('carlos', '$2a$12$vMt3NBONvv9c3tvixS2rOOKao19076falRSj9SuhEoYKdZQv.qzCK', 3),
    ('elena', '$2a$12$q/oFdLBht/3AegHnkjt4U.XyeoZmXWSQbh1jgtxWt/BO9ynrXLwjm', 3);

INSERT INTO asignatura (id, nombre) VALUES
    (1, 'Ingeniería del Software I'),
    (2, 'Estructuras de Datos'),
    (3, 'Bases de Datos'),
    (4, 'Redes de Computadores');

-- Usuarios: 1 admin, 2 marta, 3 javier, 4 lucia, 5 carlos, 6 elena.
INSERT INTO evento
    (titulo, descripcion, fecha_inicio, fecha_fin, tipo, creador_id, asignatura_id)
VALUES
    ('Entrega de la práctica 1', 'Listas enlazadas. Se entrega por Ágora.',
     '2026-12-04 09:00', '2026-12-04 23:59', 'ACADEMICO', 3, 2),
    ('Parcial de Ingeniería del Software I', 'Temas 1 a 3.',
     '2026-12-11 10:00', '2026-12-11 12:00', 'ACADEMICO', 2, 1),
    ('Prueba de consultas SQL', 'Prueba con ordenador, 45 minutos.',
     '2026-12-17 12:00', '2026-12-17 12:45', 'ACADEMICO', 2, 3),
    ('Entrega de la práctica final', 'Documentación y aplicación.',
     '2027-01-08 09:00', '2027-01-08 23:59', 'ACADEMICO', 2, 1),
    ('Tutoría de repaso de Bases de Datos', 'Dudas de normalización.',
     '2027-01-11 16:00', '2027-01-11 18:00', 'ACADEMICO', 2, 3),
    ('Defensa de prácticas', 'Defensa individual en el aula de prácticas.',
     '2027-01-14 09:00', '2027-01-14 14:00', 'ACADEMICO', 2, 1),
    ('Examen de Estructuras de Datos', 'Examen final. Traer DNI.',
     '2027-01-18 09:00', '2027-01-18 12:00', 'ACADEMICO', 3, 2),
    ('Entrega de la práctica 2', 'Árboles binarios de búsqueda.',
     '2027-01-19 09:00', '2027-01-19 23:59', 'ACADEMICO', 3, 2),
    ('Examen de Bases de Datos', 'Examen final. Traer DNI.',
     '2027-01-21 09:00', '2027-01-21 12:00', 'ACADEMICO', 2, 3),
    ('Examen de Ingeniería del Software I', 'Examen final. Traer DNI.',
     '2027-01-25 10:00', '2027-01-25 13:00', 'ACADEMICO', 2, 1),
    ('Práctica de laboratorio de Redes', 'Configuración de un router.',
     '2027-01-27 12:00', '2027-01-27 14:00', 'ACADEMICO', 3, 4),
    ('Examen de Redes de Computadores', 'Examen final. Traer DNI.',
     '2027-01-29 09:00', '2027-01-29 12:00', 'ACADEMICO', 3, 4),
    ('Revisión de exámenes', 'Despacho del profesor.',
     '2027-02-03 11:00', '2027-02-03 13:00', 'ACADEMICO', 3, 2),
    ('Partido de baloncesto', 'Pabellón universitario.',
     '2027-01-12 19:00', '2027-01-12 20:30', 'EXTRACURRICULAR', 4, NULL),
    ('Cumpleaños de Ana', 'Comprar el regalo antes.',
     '2027-01-16 20:00', '2027-01-16 23:30', 'EXTRACURRICULAR', 4, NULL),
    ('Clase de guitarra', 'Llevar las partituras.',
     '2027-01-13 18:00', '2027-01-13 19:00', 'EXTRACURRICULAR', 5, NULL),
    ('Reunión de departamento', 'Planificación del segundo semestre.',
     '2027-01-15 12:00', '2027-01-15 13:30', 'EXTRACURRICULAR', 2, NULL);

-- Elena no tiene nota en la prueba de SQL: sirve para probar "sin calificar".
INSERT INTO calificacion (evento_numero, alumno_id, valor) VALUES
    (1, 4, 7.50),
    (1, 5, 4.25),
    (1, 6, 9.00),
    (2, 4, 6.75),
    (2, 5, 5.50),
    (2, 6, 8.25),
    (3, 4, 8.00),
    (3, 5, 3.75);
