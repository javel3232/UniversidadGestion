-- =====================================================
-- CONSULTAS ÚTILES - CURSOS POR ESTUDIANTE Y PROFESOR
-- =====================================================

USE universidad;

-- =====================================================
-- 1. CURSOS QUE TIENE UN ESTUDIANTE (Por ID)
-- =====================================================

-- Cursos de un estudiante específico (ID = 1)
SELECT 
    e.nombre as estudiante,
    e.numero_estudiante,
    c.nombre as curso,
    c.codigo,
    c.creditos,
    m.estado,
    m.calificacion,
    m.fecha_matricula
FROM matriculas m
JOIN estudiantes e ON m.estudiante_id = e.id
JOIN cursos c ON m.curso_id = c.id
WHERE e.id = 1
ORDER BY m.fecha_matricula;

-- =====================================================
-- 2. CURSOS QUE ESTÁ DICTANDO UN PROFESOR (Por ID)
-- =====================================================

-- Cursos que dicta un profesor específico (ID = 1)
SELECT 
    p.nombre as profesor,
    p.apellido,
    c.nombre as curso,
    c.codigo,
    c.creditos,
    c.semestre,
    car.nombre as carrera
FROM cursos c
JOIN profesores p ON c.profesor_id = p.id
JOIN carreras car ON c.carrera_id = car.id
WHERE p.id = 1
ORDER BY c.semestre, c.nombre;

-- =====================================================
-- 3. CONSULTAS DINÁMICAS (Cambiar nombres)
-- =====================================================

-- Cursos de un estudiante por NOMBRE
SELECT 
    e.nombre as estudiante,
    c.nombre as curso,
    c.codigo,
    m.estado,
    m.calificacion
FROM matriculas m
JOIN estudiantes e ON m.estudiante_id = e.id
JOIN cursos c ON m.curso_id = c.id
WHERE e.nombre LIKE '%Ana%'
ORDER BY c.nombre;

-- Cursos que dicta un profesor por NOMBRE
SELECT 
    p.nombre as profesor,
    c.nombre as curso,
    c.codigo,
    car.nombre as carrera
FROM cursos c
JOIN profesores p ON c.profesor_id = p.id
JOIN carreras car ON c.carrera_id = car.id
WHERE p.nombre LIKE '%Juan%'
ORDER BY c.nombre;

-- =====================================================
-- 4. RESÚMENES Y ESTADÍSTICAS
-- =====================================================

-- Resumen: Cuántos cursos tiene cada estudiante
SELECT 
    e.nombre as estudiante,
    e.numero_estudiante,
    COUNT(m.id) as total_cursos,
    COUNT(CASE WHEN m.estado = 'ACTIVA' THEN 1 END) as cursos_activos,
    COUNT(CASE WHEN m.estado = 'COMPLETADA' THEN 1 END) as cursos_completados,
    ROUND(AVG(m.calificacion), 2) as promedio_calificaciones
FROM estudiantes e
LEFT JOIN matriculas m ON e.id = m.estudiante_id
GROUP BY e.id, e.nombre, e.numero_estudiante
ORDER BY total_cursos DESC;

-- Resumen: Cuántos cursos dicta cada profesor
SELECT 
    p.nombre as profesor,
    p.apellido,
    a.nombre as area,
    COUNT(c.id) as total_cursos,
    SUM(c.creditos) as total_creditos
FROM profesores p
LEFT JOIN cursos c ON p.id = c.profesor_id
LEFT JOIN areas a ON p.area_id = a.id
GROUP BY p.id, p.nombre, p.apellido, a.nombre
ORDER BY total_cursos DESC;

-- =====================================================
-- 5. CONSULTAS ESPECÍFICAS PARA API
-- =====================================================

-- Para endpoint: GET /api/matriculas/estudiante/{id}
SELECT 
    m.id as matricula_id,
    c.nombre as curso_nombre,
    c.codigo as curso_codigo,
    m.fecha_matricula,
    m.estado,
    m.calificacion,
    m.observaciones
FROM matriculas m
JOIN cursos c ON m.curso_id = c.id
WHERE m.estudiante_id = 1;

-- Para endpoint: GET /api/cursos/profesor/{id}
SELECT 
    c.id as curso_id,
    c.nombre,
    c.codigo,
    c.descripcion,
    c.creditos,
    c.semestre,
    car.nombre as carrera_nombre
FROM cursos c
JOIN carreras car ON c.carrera_id = car.id
WHERE c.profesor_id = 1;

-- =====================================================
-- 6. CONSULTAS AVANZADAS
-- =====================================================

-- Estudiantes y sus cursos con información del profesor
SELECT 
    e.nombre as estudiante,
    c.nombre as curso,
    p.nombre as profesor,
    p.apellido as profesor_apellido,
    m.estado,
    m.calificacion
FROM matriculas m
JOIN estudiantes e ON m.estudiante_id = e.id
JOIN cursos c ON m.curso_id = c.id
JOIN profesores p ON c.profesor_id = p.id
ORDER BY e.nombre, c.nombre;

-- Profesores con sus cursos y estudiantes matriculados
SELECT 
    p.nombre as profesor,
    c.nombre as curso,
    COUNT(m.id) as estudiantes_matriculados,
    AVG(m.calificacion) as promedio_curso
FROM profesores p
JOIN cursos c ON p.id = c.profesor_id
LEFT JOIN matriculas m ON c.id = m.curso_id
GROUP BY p.id, p.nombre, c.id, c.nombre
ORDER BY p.nombre, c.nombre;