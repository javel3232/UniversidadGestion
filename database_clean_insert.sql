-- =====================================================
-- SCRIPT LIMPIO PARA INSERTAR DATOS - UNIVERSIDAD
-- Ejecutar paso a paso para garantizar integridad
-- =====================================================

USE universidad;

-- =====================================================
-- PASO 1: LIMPIAR DATOS EXISTENTES (OPCIONAL)
-- =====================================================
-- Descomenta si quieres empezar desde cero
/*
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE matriculas;
TRUNCATE TABLE estudiante_curso;
TRUNCATE TABLE cursos;
TRUNCATE TABLE estudiantes;
TRUNCATE TABLE profesores;
TRUNCATE TABLE carreras;
TRUNCATE TABLE areas;
SET FOREIGN_KEY_CHECKS = 1;
*/

-- =====================================================
-- PASO 2: INSERTAR ÁREAS (Base de la jerarquía)
-- =====================================================
INSERT IGNORE INTO areas (nombre, descripcion) VALUES
('Ingeniería de Sistemas', 'Área de tecnología e informática'),
('Ciencias Básicas', 'Matemáticas, física y química'),
('Humanidades', 'Filosofía, literatura y artes'),
('Ciencias Sociales', 'Sociología, psicología y trabajo social'),
('Ciencias de la Salud', 'Medicina, enfermería y terapias');

-- Verificar inserción
SELECT 'ÁREAS INSERTADAS:' as resultado;
SELECT id, nombre FROM areas ORDER BY id;

-- =====================================================
-- PASO 3: INSERTAR CARRERAS (Independientes)
-- =====================================================
INSERT IGNORE INTO carreras (nombre, descripcion, duracion_semestres) VALUES
('Ingeniería de Software', 'Carrera enfocada en desarrollo de software', 10),
('Ingeniería de Sistemas', 'Carrera en sistemas de información', 10),
('Matemáticas', 'Carrera en ciencias matemáticas', 8),
('Filosofía', 'Carrera en pensamiento filosófico', 8),
('Psicología', 'Carrera en ciencias del comportamiento', 10);

-- Verificar inserción
SELECT 'CARRERAS INSERTADAS:' as resultado;
SELECT id, nombre FROM carreras ORDER BY id;

-- =====================================================
-- PASO 4: INSERTAR PROFESORES (Dependen de áreas)
-- =====================================================
INSERT IGNORE INTO profesores (nombre, apellido, email, telefono, area_id) VALUES
('Juan Carlos', 'Pérez', 'juan.perez@universidad.edu', '3001234567', 1),
('María Elena', 'García', 'maria.garcia@universidad.edu', '3007654321', 2),
('Carlos Alberto', 'Rodríguez', 'carlos.rodriguez@universidad.edu', '3009876543', 1),
('Ana Patricia', 'López', 'ana.lopez@universidad.edu', '3005432109', 3),
('Luis Fernando', 'Martínez', 'luis.martinez@universidad.edu', '3008765432', 2);

-- Verificar inserción
SELECT 'PROFESORES INSERTADOS:' as resultado;
SELECT id, nombre, apellido, area_id FROM profesores ORDER BY id;

-- =====================================================
-- PASO 5: INSERTAR CURSOS (Dependen de profesores y carreras)
-- =====================================================
INSERT IGNORE INTO cursos (nombre, codigo, descripcion, creditos, semestre, profesor_id, carrera_id) VALUES
('Programación I', 'PROG001', 'Fundamentos de programación', 4, 1, 1, 1),
('Cálculo I', 'CALC001', 'Cálculo diferencial', 4, 1, 2, 1),
('Base de Datos', 'BD001', 'Fundamentos de bases de datos', 3, 4, 1, 1),
('Álgebra Lineal', 'ALG001', 'Vectores y matrices', 3, 2, 2, 2),
('Lógica Matemática', 'LOG001', 'Fundamentos de lógica', 3, 1, 5, 3);

-- Verificar inserción
SELECT 'CURSOS INSERTADOS:' as resultado;
SELECT id, nombre, codigo, profesor_id, carrera_id FROM cursos ORDER BY id;

-- =====================================================
-- PASO 6: INSERTAR ESTUDIANTES (Dependen de carreras)
-- =====================================================
INSERT IGNORE INTO estudiantes (nombre, apellido, email, telefono, numero_estudiante, fecha_ingreso, carrera_id) VALUES
('Ana María', 'López', 'ana.lopez@estudiante.edu', '3201234567', '2024001', '2024-01-15', 1),
('Pedro José', 'Martínez', 'pedro.martinez@estudiante.edu', '3207654321', '2024002', '2024-01-15', 1),
('Laura Patricia', 'González', 'laura.gonzalez@estudiante.edu', '3209876543', '2024003', '2024-02-01', 2),
('Miguel Ángel', 'Rodríguez', 'miguel.rodriguez@estudiante.edu', '3205432109', '2024004', '2024-01-20', 3),
('Carmen Elena', 'Vargas', 'carmen.vargas@estudiante.edu', '3208765432', '2024005', '2024-02-10', 4);

-- Verificar inserción
SELECT 'ESTUDIANTES INSERTADOS:' as resultado;
SELECT id, nombre, apellido, numero_estudiante, carrera_id FROM estudiantes ORDER BY id;

-- =====================================================
-- PASO 7: INSERTAR MATRÍCULAS (Dependen de estudiantes y cursos)
-- =====================================================
INSERT IGNORE INTO matriculas (estudiante_id, curso_id, fecha_matricula, estado, calificacion, observaciones) VALUES
(1, 1, '2024-01-20', 'COMPLETADA', 4.5, 'Excelente desempeño en programación'),
(1, 2, '2024-01-20', 'ACTIVA', NULL, 'Cursando actualmente'),
(2, 1, '2024-01-22', 'COMPLETADA', 3.8, 'Buen rendimiento académico'),
(2, 3, '2024-01-22', 'ACTIVA', NULL, 'Cursando Base de Datos'),
(3, 4, '2024-02-05', 'ACTIVA', NULL, 'Primer semestre en matemáticas');

-- Verificar inserción
SELECT 'MATRÍCULAS INSERTADAS:' as resultado;
SELECT id, estudiante_id, curso_id, estado, calificacion FROM matriculas ORDER BY id;

-- =====================================================
-- VERIFICACIÓN FINAL COMPLETA
-- =====================================================

SELECT '=== RESUMEN FINAL ===' as titulo;

-- Conteo por tabla
SELECT 'CONTEO POR TABLA:' as seccion;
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

-- Matrículas con detalles
SELECT 'MATRÍCULAS CON DETALLES:' as seccion;
SELECT 
    e.nombre as estudiante,
    e.numero_estudiante,
    c.nombre as curso,
    c.codigo,
    m.estado,
    m.calificacion,
    m.fecha_matricula
FROM matriculas m
JOIN estudiantes e ON m.estudiante_id = e.id
JOIN cursos c ON m.curso_id = c.id
ORDER BY e.nombre, m.fecha_matricula;

-- Cursos por estudiante
SELECT 'CURSOS POR ESTUDIANTE:' as seccion;
SELECT 
    e.nombre as estudiante,
    COUNT(m.id) as total_cursos,
    COUNT(CASE WHEN m.estado = 'ACTIVA' THEN 1 END) as cursos_activos,
    COUNT(CASE WHEN m.estado = 'COMPLETADA' THEN 1 END) as cursos_completados
FROM estudiantes e
LEFT JOIN matriculas m ON e.id = m.estudiante_id
GROUP BY e.id, e.nombre
ORDER BY e.nombre;

SELECT '=== INSERCIÓN COMPLETADA EXITOSAMENTE ===' as final;