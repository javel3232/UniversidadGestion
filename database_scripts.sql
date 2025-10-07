-- =====================================================
-- SCRIPTS SQL PARA LLENAR LA BASE DE DATOS UNIVERSIDAD
-- =====================================================

-- Usar la base de datos
USE universidad;

-- =====================================================
-- 1. INSERTAR ÁREAS (5 registros)
-- =====================================================

INSERT INTO areas (nombre, descripcion) VALUES
('Ingeniería de Sistemas', 'Área de tecnología e informática'),
('Ciencias Básicas', 'Matemáticas, física y química'),
('Humanidades', 'Filosofía, literatura y artes'),
('Ciencias Sociales', 'Sociología, psicología y trabajo social'),
('Ciencias de la Salud', 'Medicina, enfermería y terapias');

-- =====================================================
-- 2. INSERTAR PROFESORES (5 registros)
-- =====================================================

INSERT INTO profesores (nombre, apellido, email, telefono, area_id) VALUES
('Juan Carlos', 'Pérez', 'juan.perez@universidad.edu', '3001234567', 1),
('María Elena', 'García', 'maria.garcia@universidad.edu', '3007654321', 2),
('Carlos Alberto', 'Rodríguez', 'carlos.rodriguez@universidad.edu', '3009876543', 1),
('Ana Patricia', 'López', 'ana.lopez@universidad.edu', '3005432109', 3),
('Luis Fernando', 'Martínez', 'luis.martinez@universidad.edu', '3008765432', 2);

-- =====================================================
-- 3. INSERTAR CARRERAS (5 registros)
-- =====================================================

INSERT INTO carreras (nombre, descripcion, duracion_semestres) VALUES
('Ingeniería de Software', 'Carrera enfocada en desarrollo de software', 10),
('Ingeniería de Sistemas', 'Carrera en sistemas de información', 10),
('Matemáticas', 'Carrera en ciencias matemáticas', 8),
('Filosofía', 'Carrera en pensamiento filosófico', 8),
('Psicología', 'Carrera en ciencias del comportamiento', 10);

-- =====================================================
-- 4. INSERTAR CURSOS (5 registros)
-- =====================================================

INSERT INTO cursos (nombre, codigo, descripcion, creditos, semestre, profesor_id, carrera_id) VALUES
('Programación I', 'PROG001', 'Fundamentos de programación', 4, 1, 1, 1),
('Cálculo I', 'CALC001', 'Cálculo diferencial', 4, 1, 2, 1),
('Base de Datos', 'BD001', 'Fundamentos de bases de datos', 3, 4, 1, 1),
('Álgebra Lineal', 'ALG001', 'Vectores y matrices', 3, 2, 2, 2),
('Lógica Matemática', 'LOG001', 'Fundamentos de lógica', 3, 1, 5, 3);

-- =====================================================
-- 5. INSERTAR ESTUDIANTES (5 registros)
-- =====================================================

INSERT INTO estudiantes (nombre, apellido, email, telefono, numero_estudiante, fecha_ingreso, carrera_id) VALUES
('Ana María', 'López', 'ana.lopez@estudiante.edu', '3201234567', '2024001', '2024-01-15', 1),
('Pedro José', 'Martínez', 'pedro.martinez@estudiante.edu', '3207654321', '2024002', '2024-01-15', 1),
('Laura Patricia', 'González', 'laura.gonzalez@estudiante.edu', '3209876543', '2024003', '2024-02-01', 2),
('Miguel Ángel', 'Rodríguez', 'miguel.rodriguez@estudiante.edu', '3205432109', '2024004', '2024-01-20', 3),
('Carmen Elena', 'Vargas', 'carmen.vargas@estudiante.edu', '3208765432', '2024005', '2024-02-10', 4);

-- =====================================================
-- 6. VERIFICAR IDS EXISTENTES ANTES DE INSERTAR MATRÍCULAS
-- =====================================================

-- Verificar IDs de estudiantes y cursos disponibles
SELECT 'Estudiantes disponibles:' as info;
SELECT id, nombre, apellido FROM estudiantes ORDER BY id;

SELECT 'Cursos disponibles:' as info;
SELECT id, nombre, codigo FROM cursos ORDER BY id;

-- =====================================================
-- 7. INSERTAR MATRÍCULAS (5 registros) - IDs CORREGIDOS
-- =====================================================

INSERT INTO matriculas (estudiante_id, curso_id, fecha_matricula, estado, calificacion, observaciones) VALUES
(1, 1, '2024-01-20', 'COMPLETADA', 4.5, 'Excelente desempeño en programación'),
(1, 2, '2024-01-20', 'ACTIVA', NULL, 'Cursando actualmente'),
(2, 1, '2024-01-22', 'COMPLETADA', 3.8, 'Buen rendimiento académico'),
(2, 3, '2024-01-22', 'ACTIVA', NULL, 'Cursando Base de Datos'),
(3, 4, '2024-02-05', 'ACTIVA', NULL, 'Primer semestre en matemáticas');

-- =====================================================
-- 8. INSERTAR RELACIONES ESTUDIANTE-CURSO (Opcional - Para compatibilidad)
-- =====================================================

-- SOLO INSERTAR SI LA TABLA estudiante_curso EXISTE Y ES NECESARIA
-- (La nueva tabla matriculas reemplaza esta funcionalidad)

-- INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES
-- (1, 1), -- Ana María en Programación I
-- (1, 2), -- Ana María en Cálculo I
-- (2, 1), -- Pedro José en Programación I
-- (2, 3), -- Pedro José en Base de Datos
-- (3, 4); -- Laura Patricia en Álgebra Lineal

-- VERIFICAR QUE LOS CURSOS EXISTEN ANTES DE INSERTAR
SELECT 'Verificando cursos antes de insertar en estudiante_curso:' as info;
SELECT id, nombre FROM cursos WHERE id IN (1, 2, 3, 4) ORDER BY id;

-- SOLO INSERTAR EN estudiante_curso SI LOS CURSOS EXISTEN
-- Comentado por seguridad - ejecutar solo después de verificar
/*
INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES
(1, 1), -- Ana María en Programación I
(1, 2), -- Ana María en Cálculo I
(2, 1), -- Pedro José en Programación I
(2, 3), -- Pedro José en Base de Datos
(3, 4); -- Laura Patricia en Álgebra Lineal
*/

-- =====================================================
-- CONSULTAS DE VERIFICACIÓN
-- =====================================================

-- Verificar áreas
SELECT * FROM areas;

-- Verificar profesores con sus áreas
SELECT p.nombre, p.apellido, p.email, a.nombre as area_nombre 
FROM profesores p 
JOIN areas a ON p.area_id = a.id;

-- Verificar carreras
SELECT * FROM carreras;

-- Verificar cursos con profesor y carrera
SELECT c.nombre, c.codigo, c.creditos, 
       p.nombre as profesor_nombre, 
       car.nombre as carrera_nombre
FROM cursos c
JOIN profesores p ON c.profesor_id = p.id
JOIN carreras car ON c.carrera_id = car.id;

-- Verificar estudiantes con sus carreras
SELECT e.nombre, e.apellido, e.numero_estudiante, 
       c.nombre as carrera_nombre
FROM estudiantes e
JOIN carreras c ON e.carrera_id = c.id;

-- Verificar matrículas
SELECT e.nombre as estudiante_nombre, 
       e.numero_estudiante,
       c.nombre as curso_nombre,
       c.codigo as curso_codigo,
       m.fecha_matricula,
       m.estado,
       m.calificacion,
       m.observaciones
FROM matriculas m
JOIN estudiantes e ON m.estudiante_id = e.id
JOIN cursos c ON m.curso_id = c.id
ORDER BY e.nombre, m.fecha_matricula;

-- Verificar relaciones estudiante-curso (tabla antigua)
SELECT e.nombre as estudiante_nombre, 
       e.numero_estudiante,
       c.nombre as curso_nombre,
       c.codigo as curso_codigo
FROM estudiante_curso ec
JOIN estudiantes e ON ec.estudiante_id = e.id
JOIN cursos c ON ec.curso_id = c.id
ORDER BY e.nombre;

-- =====================================================
-- CONSULTAS ADICIONALES ÚTILES
-- =====================================================

-- Contar registros por tabla
SELECT 'areas' as tabla, COUNT(*) as total FROM areas
UNION ALL
SELECT 'profesores' as tabla, COUNT(*) as total FROM profesores
UNION ALL
SELECT 'carreras' as tabla, COUNT(*) as total FROM carreras
UNION ALL
SELECT 'cursos' as tabla, COUNT(*) as total FROM cursos
UNION ALL
SELECT 'estudiantes' as tabla, COUNT(*) as total FROM estudiantes
UNION ALL
SELECT 'matriculas' as tabla, COUNT(*) as total FROM matriculas;

-- Profesores por área
SELECT a.nombre as area, COUNT(p.id) as total_profesores
FROM areas a
LEFT JOIN profesores p ON a.id = p.area_id
GROUP BY a.id, a.nombre;

-- Estudiantes por carrera
SELECT c.nombre as carrera, COUNT(e.id) as total_estudiantes
FROM carreras c
LEFT JOIN estudiantes e ON c.id = e.carrera_id
GROUP BY c.id, c.nombre;

-- Cursos por carrera
SELECT c.nombre as carrera, COUNT(cur.id) as total_cursos
FROM carreras c
LEFT JOIN cursos cur ON c.id = cur.carrera_id
GROUP BY c.id, c.nombre;

-- Matrículas por estado
SELECT estado, COUNT(*) as total_matriculas
FROM matriculas
GROUP BY estado;

-- Promedio de calificaciones por curso
SELECT c.nombre as curso, 
       c.codigo,
       AVG(m.calificacion) as promedio_calificacion,
       COUNT(m.id) as total_matriculas
FROM cursos c
LEFT JOIN matriculas m ON c.id = m.curso_id AND m.calificacion IS NOT NULL
GROUP BY c.id, c.nombre, c.codigo
ORDER BY promedio_calificacion DESC;

-- Estudiantes con sus matrículas activas
SELECT e.nombre as estudiante,
       e.numero_estudiante,
       COUNT(m.id) as materias_activas
FROM estudiantes e
LEFT JOIN matriculas m ON e.id = m.estudiante_id AND m.estado = 'ACTIVA'
GROUP BY e.id, e.nombre, e.numero_estudiante
ORDER BY materias_activas DESC;