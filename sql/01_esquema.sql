-- Esquema de la base de datos de AEAL.
-- Docker lo ejecuta solo, y únicamente la primera vez que crea la base de datos.

SET NAMES utf8mb4;

-- Perfiles de usuario. Determinan los permisos dentro de la aplicación (REQ05).
CREATE TABLE rol (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    nombre  VARCHAR(20) NOT NULL UNIQUE
);

-- Un usuario dado de baja conserva su fila con activo = FALSE (borrado lógico).
CREATE TABLE usuario (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    nombre           VARCHAR(50) NOT NULL UNIQUE,
    contrasena_hash  CHAR(60)    NOT NULL,          -- BCrypt siempre ocupa 60 caracteres
    rol_id           INT         NOT NULL,
    activo           BOOLEAN     NOT NULL DEFAULT TRUE,
    FOREIGN KEY (rol_id) REFERENCES rol (id)
);

CREATE TABLE asignatura (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    nombre  VARCHAR(100) NOT NULL UNIQUE
);

-- Guarda los dos tipos de evento. Los ACADEMICO los ve todo el mundo (RF02) y
-- los EXTRACURRICULAR solo quien los crea (RF06).
CREATE TABLE evento (
    numero         INT AUTO_INCREMENT PRIMARY KEY,
    titulo         VARCHAR(100) NOT NULL,
    descripcion    VARCHAR(500) NOT NULL DEFAULT '',
    fecha_inicio   DATETIME     NOT NULL,
    fecha_fin      DATETIME     NOT NULL,
    tipo           ENUM ('ACADEMICO', 'EXTRACURRICULAR') NOT NULL,
    creador_id     INT          NOT NULL,
    asignatura_id  INT          NULL,
    activo         BOOLEAN      NOT NULL DEFAULT TRUE,
    FOREIGN KEY (creador_id) REFERENCES usuario (id),
    FOREIGN KEY (asignatura_id) REFERENCES asignatura (id),
    CONSTRAINT evento_fechas CHECK (fecha_fin >= fecha_inicio),
    -- Los académicos llevan asignatura y los extracurriculares no.
    CONSTRAINT evento_asignatura
        CHECK ((tipo = 'ACADEMICO') = (asignatura_id IS NOT NULL)),
    -- La agenda siempre se consulta ordenada por fecha.
    INDEX evento_por_fecha (fecha_inicio)
);

-- Nota de un alumno en un evento académico. La clave primaria doble impide que
-- un alumno tenga dos notas en el mismo evento.
CREATE TABLE calificacion (
    evento_numero  INT           NOT NULL,
    alumno_id      INT           NOT NULL,
    valor          DECIMAL(4, 2) NOT NULL,
    PRIMARY KEY (evento_numero, alumno_id),
    FOREIGN KEY (evento_numero) REFERENCES evento (numero),
    FOREIGN KEY (alumno_id) REFERENCES usuario (id),
    CONSTRAINT calificacion_rango CHECK (valor BETWEEN 0 AND 10)
);
