-- =================================================================================================
-- SISTEMA INTEGRAL DE APARTADO Y BIBLIOTECA - FACULTAD DE INGENIERÍA (FIT · UAT)
-- Base de Datos SQL: BibliotecaFIT
-- Motor compatible: Microsoft SQL Server / estándar ANSI SQL
-- =================================================================================================

IF DB_ID('BibliotecaFIT') IS NOT NULL
BEGIN
    ALTER DATABASE BibliotecaFIT SET SINGLE_USER WITH ROLLBACK IMMEDIATE;
    DROP DATABASE BibliotecaFIT;
END;
GO

CREATE DATABASE BibliotecaFIT;
GO

USE BibliotecaFIT;
GO

-- =================================================================================================
-- 1. CREACIÓN DE TABLAS
-- =================================================================================================

CREATE TABLE Libros (
    FolioTarjeta       VARCHAR(20)  NOT NULL PRIMARY KEY,
    CodigoBarras       VARCHAR(30)  NOT NULL,
    Isbn               VARCHAR(30)  NOT NULL,
    Titulo             VARCHAR(150) NOT NULL,
    Autor              VARCHAR(100) NOT NULL,
    Carrera            VARCHAR(80)  NOT NULL,
    ClasificacionDewey VARCHAR(40)  NOT NULL,
    PalabrasClave      VARCHAR(200) NOT NULL,
    UbicacionEstante   VARCHAR(50)  NOT NULL,
    Estado             VARCHAR(40)  NOT NULL,
    LectorActual       VARCHAR(150) NOT NULL
);
GO

CREATE TABLE Usuarios (
    Matricula        VARCHAR(20)  NOT NULL PRIMARY KEY,
    Nombre           VARCHAR(120) NOT NULL,
    Tipo             VARCHAR(30)  NOT NULL,
    Carrera          VARCHAR(80)  NOT NULL,
    Correo           VARCHAR(100) NOT NULL,
    PrestamosActivos VARCHAR(10)  NOT NULL,
    LimiteLibros     VARCHAR(10)  NOT NULL,
    Adeudo           VARCHAR(20)  NOT NULL,
    Semaforo         VARCHAR(40)  NOT NULL
);
GO

CREATE TABLE Prestamos (
    IdPrestamo    VARCHAR(30)  NOT NULL PRIMARY KEY,
    Matricula     VARCHAR(20)  NOT NULL,
    NombreUsuario VARCHAR(120) NOT NULL,
    FolioTarjeta  VARCHAR(20)  NOT NULL,
    TituloLibro   VARCHAR(150) NOT NULL,
    FechaPrestamo VARCHAR(20)  NOT NULL,
    FechaLimite   VARCHAR(20)  NOT NULL,
    Prorrogas     VARCHAR(10)  NOT NULL,
    Estado        VARCHAR(40)  NOT NULL
);
GO

CREATE TABLE Multas (
    IdMulta       VARCHAR(30)  NOT NULL PRIMARY KEY,
    IdPrestamo    VARCHAR(30)  NOT NULL,
    Matricula     VARCHAR(20)  NOT NULL,
    NombreUsuario VARCHAR(120) NOT NULL,
    Monto         VARCHAR(20)  NOT NULL,
    Fecha         VARCHAR(20)  NOT NULL,
    Motivo        VARCHAR(200) NOT NULL,
    Estado        VARCHAR(30)  NOT NULL
);
GO

CREATE TABLE Accesos (
    IdAcceso         VARCHAR(30)  NOT NULL PRIMARY KEY,
    Matricula        VARCHAR(20)  NOT NULL,
    NombreUsuario    VARCHAR(120) NOT NULL,
    Carrera          VARCHAR(80)  NOT NULL,
    TipoServicio     VARCHAR(60)  NOT NULL,
    Computadora      VARCHAR(20)  NOT NULL,
    Horas            VARCHAR(10)  NOT NULL,
    FechaHoraEntrada VARCHAR(30)  NOT NULL,
    Estado           VARCHAR(30)  NOT NULL,
    FechaHoraSalida  VARCHAR(30)  NOT NULL
);
GO

CREATE TABLE Cuentas (
    Usuario  VARCHAR(40)  NOT NULL PRIMARY KEY,
    Password VARCHAR(60)  NOT NULL,
    Nombre   VARCHAR(100) NOT NULL,
    Rol      VARCHAR(30)  NOT NULL
);
GO

CREATE TABLE Cooldown (
    Clave           VARCHAR(60) NOT NULL PRIMARY KEY,
    Matricula       VARCHAR(20) NOT NULL,
    Isbn            VARCHAR(30) NOT NULL,
    FechaDevolucion VARCHAR(20) NOT NULL
);
GO

-- =================================================================================================
-- 2. CREACIÓN DE VISTAS / CONSULTAS (Misma estructura que ProyectoSistemaExamenes)
-- =================================================================================================

CREATE VIEW ConsultaLibros AS
SELECT FolioTarjeta, CodigoBarras, Isbn, Titulo, Autor, Carrera, ClasificacionDewey, PalabrasClave, UbicacionEstante, Estado, LectorActual
FROM Libros;
GO

CREATE VIEW ConsultaUsuarios AS
SELECT Matricula, Nombre, Tipo, Carrera, Correo, PrestamosActivos, LimiteLibros, Adeudo, Semaforo
FROM Usuarios;
GO

CREATE VIEW ConsultaPrestamos AS
SELECT IdPrestamo, Matricula, NombreUsuario, FolioTarjeta, TituloLibro, FechaPrestamo, FechaLimite, Prorrogas, Estado
FROM Prestamos;
GO

CREATE VIEW ConsultaMultas AS
SELECT IdMulta, IdPrestamo, Matricula, NombreUsuario, Monto, Fecha, Motivo, Estado
FROM Multas;
GO

CREATE VIEW ConsultaAccesos AS
SELECT IdAcceso, Matricula, NombreUsuario, Carrera, TipoServicio, Computadora, Horas, FechaHoraEntrada, Estado, FechaHoraSalida
FROM Accesos;
GO

CREATE VIEW ConsultaCuentas AS
SELECT Usuario, Password, Nombre, Rol
FROM Cuentas;
GO

CREATE VIEW ConsultaCooldown AS
SELECT Clave, Matricula, Isbn, FechaDevolucion
FROM Cooldown;
GO

-- =================================================================================================
-- 3. INSERCIÓN DE DATOS INICIALES DEL ACERVO Y PADRÓN FIT
-- =================================================================================================

INSERT INTO Usuarios (Matricula, Nombre, Tipo, Carrera, Correo, PrestamosActivos, LimiteLibros, Adeudo, Semaforo) VALUES
('2223390043', 'José Luis Cruz Perea',       'Alumno',  'General',                        'a2223390043@alumnos.uat.edu.mx','0', '3', '0.00',  'VERDE (Apto)'),
('2021001', 'Juan Pérez Ramos',             'Alumno',  'Ingeniería Civil',               'juan.perez@uat.edu.mx',         '1', '3', '0.00',  'VERDE (Apto)'),
('2021002', 'Carlos Garza López',           'Alumno',  'Ingeniería Civil',               'carlos.garza@uat.edu.mx',       '0', '3', '40.00', 'ROJO (Moroso)'),
('2022001', 'Mariana Tovar Méndez',         'Alumno',  'Ingeniería Industrial',          'mariana.tovar@uat.edu.mx',      '0', '3', '0.00',  'VERDE (Apto)'),
('2022002', 'Luis García Morán',            'Alumno',  'Ingeniería Industrial',          'luis.garcia@uat.edu.mx',        '3', '3', '0.00',  'AMARILLO (Límite)'),
('2023001', 'Sofía Mendoza Ríos',           'Alumno',  'Lic. en Negocios y Tecnologías', 'sofia.mendoza@uat.edu.mx',      '0', '3', '0.00',  'VERDE (Apto)'),
('2023002', 'Alejandro Castillo Wong',      'Alumno',  'Lic. en Negocios y Tecnologías', 'alejandro.castillo@uat.edu.mx', '0', '3', '0.00',  'VERDE (Apto)'),
('DOC-101', 'Roberto Carlos Morales Ruiz',  'Docente', 'Ingeniería Civil',               'roberto.morales@uat.edu.mx',    '0', '5', '0.00',  'VERDE (Apto)'),
('DOC-102', 'Claudia Patricia Garza',       'Docente', 'Ingeniería Industrial',          'claudia.garza@uat.edu.mx',      '0', '5', '0.00',  'VERDE (Apto)'),
('DOC-103', 'Fernando Treviño Peña',        'Docente', 'Lic. en Negocios y Tecnologías', 'fernando.trevino@uat.edu.mx',   '0', '5', '0.00',  'VERDE (Apto)');
GO

INSERT INTO Libros (FolioTarjeta, CodigoBarras, Isbn, Titulo, Autor, Carrera, ClasificacionDewey, PalabrasClave, UbicacionEstante, Estado, LectorActual) VALUES
('TARJ-0001', 'CIV-101',    '978-607-481-888-8', 'Mecánica de Suelos y Cimentaciones',                    'Braja M. Das',           'Ingeniería Civil',               '624.151 DAS', 'suelos, cimentaciones, geotecnia, terzaghi',             'Estante CIV-A1',     'Prestado',   '2021001 - Juan Pérez Ramos'),
('TARJ-0002', 'CIV-102',    '978-607-481-888-8', 'Mecánica de Suelos y Cimentaciones',                    'Braja M. Das',           'Ingeniería Civil',               '624.151 DAS', 'suelos, cimentaciones, geotecnia, terzaghi',             'Estante CIV-A1',     'Disponible', 'Disponible en Estantería'),
('TARJ-0003', 'CIV-201',    '978-968-18-6228-2', 'Diseño de Estructuras de Concreto Reforzado',           'Jack C. McCormac',       'Ingeniería Civil',               '624.183 MAC', 'estructuras, concreto, vigas, columnas, losas, sismo',   'Estante CIV-A2',     'Disponible', 'Disponible en Estantería'),
('TARJ-0004', 'CIV-202',    '978-968-18-6228-2', 'Diseño de Estructuras de Concreto Reforzado',           'Jack C. McCormac',       'Ingeniería Civil',               '624.183 MAC', 'estructuras, concreto, vigas, columnas, losas, sismo',   'Estante CIV-A2',     'Disponible', 'Disponible en Estantería'),
('TARJ-0005', 'CIV-RES-01', '978-000-000-001-1', 'Normas Técnicas Complementarias de Construcción',       'Colegio de Ing. Civiles','Ingeniería Civil',               '624.021 NOR', 'normas, construccion, reglamento, sala, reserva',        'Estante RESERVA-01', 'Solo Sala',  'Reserva / Solo Sala (RN-03)'),
('TARJ-0006', 'IND-101',    '978-607-32-4115-1', 'Investigación de Operaciones',                          'Hamdy A. Taha',          'Ingeniería Industrial',          '658.403 TAH', 'investigacion de operaciones, simplex, redes',           'Estante IND-B1',     'Prestado',   '2022002 - Luis García Morán'),
('TARJ-0007', 'IND-102',    '978-607-32-4115-1', 'Investigación de Operaciones',                          'Hamdy A. Taha',          'Ingeniería Industrial',          '658.403 TAH', 'investigacion de operaciones, simplex, redes',           'Estante IND-B1',     'Prestado',   '2022002 - Luis García Morán'),
('TARJ-0008', 'IND-103',    '978-607-32-4115-1', 'Investigación de Operaciones',                          'Hamdy A. Taha',          'Ingeniería Industrial',          '658.403 TAH', 'investigacion de operaciones, simplex, redes',           'Estante IND-B1',     'Disponible', 'Disponible en Estantería'),
('TARJ-0009', 'IND-201',    '978-607-15-0985-7', 'Control Estadístico de la Calidad y Seis Sigma',        'H. Gutiérrez Pulido',    'Ingeniería Industrial',          '658.562 GUT', 'calidad, seis sigma, graficos de control, muestreo',     'Estante IND-B2',     'Prestado',   '2022002 - Luis García Morán'),
('TARJ-0010', 'IND-202',    '978-607-15-0985-7', 'Control Estadístico de la Calidad y Seis Sigma',        'H. Gutiérrez Pulido',    'Ingeniería Industrial',          '658.562 GUT', 'calidad, seis sigma, graficos de control, muestreo',     'Estante IND-B2',     'Disponible', 'Disponible en Estantería'),
('TARJ-0011', 'IND-RES-01', '978-000-000-002-2', 'Manual de Seguridad e Higiene Industrial y Normas STPS','Comité de Seguridad FIT','Ingeniería Industrial',          '658.382 MAN', 'seguridad, higiene, stps, ergonomia, reserva',           'Estante RESERVA-02', 'Solo Sala',  'Reserva / Solo Sala (RN-03)'),
('TARJ-0012', 'NEG-101',    '978-607-744-890-7', 'Comercio Internacional e Incoterms 2020',               'Carlos Morales',         'Lic. en Negocios y Tecnologías', '382.01 MOR',  'comercio internacional, incoterms, aduanas, logistica',  'Estante NEG-C1',     'Disponible', 'Disponible en Estantería'),
('TARJ-0013', 'NEG-102',    '978-607-744-890-7', 'Comercio Internacional e Incoterms 2020',               'Carlos Morales',         'Lic. en Negocios y Tecnologías', '382.01 MOR',  'comercio internacional, incoterms, aduanas, logistica',  'Estante NEG-C1',     'Disponible', 'Disponible en Estantería'),
('TARJ-0014', 'NEG-201',    '978-607-15-0810-2', 'Administración Estratégica y Política de Negocios',     'Thomas L. Wheelen',      'Lic. en Negocios y Tecnologías', '658.401 WHE', 'administracion, estrategia, foda, negocios, liderazgo',  'Estante NEG-C2',     'Disponible', 'Disponible en Estantería'),
('TARJ-0015', 'BAS-101',    '978-607-481-777-5', 'Cálculo de Una Variable: Trascendentes Tempranas',      'James Stewart',          'Ciencias Básicas / Tronco Común','515.1 STE',   'calculo, derivadas, integrales, funciones, limites',     'Estante BAS-D1',     'Disponible', 'Disponible en Estantería'),
('TARJ-0016', 'BAS-102',    '978-607-481-777-5', 'Cálculo de Una Variable: Trascendentes Tempranas',      'James Stewart',          'Ciencias Básicas / Tronco Común','515.1 STE',   'calculo, derivadas, integrales, funciones, limites',     'Estante BAS-D1',     'Disponible', 'Disponible en Estantería');
GO

INSERT INTO Prestamos (IdPrestamo, Matricula, NombreUsuario, FolioTarjeta, TituloLibro, FechaPrestamo, FechaLimite, Prorrogas, Estado) VALUES
('PR-2026-0001', '2021001', 'Juan Pérez Ramos',   'TARJ-0001', 'Mecánica de Suelos y Cimentaciones',             '18/11/2026', '20/11/2026', '0', 'Activo'),
('PR-2026-0002', '2022002', 'Luis García Morán',  'TARJ-0006', 'Investigación de Operaciones',                   '18/11/2026', '20/11/2026', '0', 'Activo'),
('PR-2026-0003', '2022002', 'Luis García Morán',  'TARJ-0007', 'Investigación de Operaciones',                   '18/11/2026', '20/11/2026', '0', 'Activo'),
('PR-2026-0004', '2022002', 'Luis García Morán',  'TARJ-0009', 'Control Estadístico de la Calidad y Seis Sigma', '18/11/2026', '20/11/2026', '0', 'Activo'),
('PR-2026-HIST', '2021002', 'Carlos Garza López', 'TARJ-0003', 'Diseño de Estructuras de Concreto Reforzado',    '10/11/2026', '12/11/2026', '0', 'Devuelto con Retraso');
GO

INSERT INTO Multas (IdMulta, IdPrestamo, Matricula, NombreUsuario, Monto, Fecha, Motivo, Estado) VALUES
('MUL-0001', 'PR-2026-HIST', '2021002', 'Carlos Garza López', '40.00', '16/11/2026', 'Retraso de 2 días hábiles en Diseño de Estructuras ($20/día)', 'Pendiente');
GO

INSERT INTO Accesos (IdAcceso, Matricula, NombreUsuario, Carrera, TipoServicio, Computadora, Horas, FechaHoraEntrada, Estado, FechaHoraSalida) VALUES
('ACC-0001', '2021001', 'Juan Pérez Ramos',     'Ingeniería Civil',               'Uso de Computadora', 'PC-04',      '2', '19/11/2026 09:00', 'En Sesión', 'En curso'),
('ACC-0002', '2022001', 'Mariana Tovar Méndez', 'Ingeniería Industrial',          'Consulta en Sala',   'N/A (Sala)', '0', '19/11/2026 09:30', 'En Sesión', 'En curso'),
('ACC-0003', '2023001', 'Sofía Mendoza Ríos',   'Lic. en Negocios y Tecnologías', 'Uso de Computadora', 'PC-07',      '1', '19/11/2026 10:00', 'En Sesión', 'En curso');
GO

INSERT INTO Cuentas (Usuario, Password, Nombre, Rol) VALUES
('admin',     '1234', 'Getsel Giadans', 'Jefatura'),
('mostrador', '1234', 'Mariana Rojas',  'Auxiliar');
GO
