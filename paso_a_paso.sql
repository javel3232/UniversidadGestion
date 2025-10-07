-- =====================================================
-- EJECUTAR PASO A PASO - NO TODO JUNTO
-- =====================================================

USE universidad;

-- PASO 1: Solo áreas
INSERT IGNORE INTO areas (nombre, descripcion) VALUES
('Ingeniería de Sistemas', 'Área de tecnología e informática'),
('Ciencias Básicas', 'Matemáticas, física y química'),
('Humanidades', 'Filosofía, literatura y artes');

-- VERIFICAR: ¿Se insertaron las áreas?
SELECT 'Áreas insertadas:' as check_point;
SELECT id, nombre FROM areas;

-- PASO 2: Solo carreras  
INSERT IGNORE INTO carreras (nombre, descripcion, duracion_semestres) VALUES
('Ingeniería de Software', 'Carrera enfocada en desarrollo de software', 10),
('Ingeniería de Sistemas', 'Carrera en sistemas de información', 10),
('Matemáticas', 'Carrera en ciencias matemáticas', 8);

-- VERIFICAR: ¿Se insertaron las carreras?
SELECT 'Carreras insertadas:' as check_point;
SELECT id, nombre FROM carreras;

-- PASO 3: Solo profesores (necesitan areas)
INSERT IGNORE INTO profesores (nombre, apellido, email, telefono, area_id) VALUES
('Juan Carlos', 'Pérez', 'juan.perez@universidad.edu', '3001234567', 1),
('María Elena', 'García', 'maria.garcia@universidad.edu', '3007654321', 2),
('Carlos Alberto', 'Rodríguez', 'carlos.rodriguez@universidad.edu', '3009876543', 1);

-- VERIFICAR: ¿Se insertaron los profesores?
SELECT 'Profesores insertados:' as check_point;
SELECT id, nombre, area_id FROM profesores;

-- PASO 4: Solo cursos (necesitan profesores Y carreras)
INSERT IGNORE INTO cursos (nombre, codigo, descripcion, creditos, semestre, profesor_id, carrera_id) VALUES
('Programación I', 'PROG001', 'Fundamentos de programación', 4, 1, 1, 1),
('Cálculo I', 'CALC001', 'Cálculo diferencial', 4, 1, 2, 1),
('Base de Datos', 'BD001', 'Fundamentos de bases de datos', 3, 4, 1, 1);

-- VERIFICAR: ¿Se insertaron los cursos?
SELECT 'Cursos insertados:' as check_point;
SELECT id, nombre, profesor_id, carrera_id FROM cursos;

-- PASO 5: Solo estudiantes (necesitan carreras)
INSERT IGNORE INTO estudiantes (nombre, apellido, email, telefono, numero_estudiante, fecha_ingreso, carrera_id) VALUES
('Ana María', 'López', 'ana.lopez@estudiante.edu', '3201234567', '2024001', '2024-01-15', 1),
('Pedro José', 'Martínez', 'pedro.martinez@estudiante.edu', '3207654321', '2024002', '2024-01-15', 1),
('Laura Patricia', 'González', 'laura.gonzalez@estudiante.edu', '3209876543', '2024003', '2024-02-01', 2);

-- VERIFICAR: ¿Se insertaron los estudiantes?
SELECT 'Estudiantes insertados:' as check_point;
SELECT id, nombre, carrera_id FROM estudiantes;

-- PASO 6: FINALMENTE matrículas (necesitan estudiantes Y cursos)
INSERT IGNORE INTO matriculas (estudiante_id, curso_id, fecha_matricula, estado, calificacion, observaciones) VALUES
(1, 1, '2024-01-20', 'COMPLETADA', 4.5, 'Excelente desempeño'),
(1, 2, '2024-01-20', 'ACTIVA', NULL, 'Cursando actualmente'),
(2, 1, '2024-01-22', 'COMPLETADA', 3.8, 'Buen rendimiento');

-- VERIFICAR FINAL: ¿Se insertaron las matrículas?
SELECT 'MATRÍCULAS INSERTADAS:' as resultado_final;
SELECT * FROM matriculas;

-- VERIFICAR RELACIONES
SELECT 'VERIFICACIÓN COMPLETA:' as final;
SELECT 
    e.nombre as estudiante,
    c.nombre as curso,
    m.estado,
    m.calificacion
FROM matriculas m
JOIN estudiantes e ON m.estudiante_id = e.id
JOIN cursos c ON m.curso_id = c.id;