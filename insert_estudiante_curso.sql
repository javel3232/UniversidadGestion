-- =====================================================
-- SCRIPT SEPARADO PARA INSERTAR EN estudiante_curso
-- Ejecutar SOLO después de verificar que los cursos existen
-- =====================================================

USE universidad;

-- 1. VERIFICAR QUE TODAS LAS TABLAS TIENEN DATOS
SELECT 'VERIFICACIÓN DE DATOS EXISTENTES' as titulo;

SELECT 'Estudiantes:' as tabla;
SELECT id, nombre, apellido FROM estudiantes ORDER BY id;

SELECT 'Cursos:' as tabla;
SELECT id, nombre, codigo FROM cursos ORDER BY id;

-- 2. VERIFICAR SI LA TABLA estudiante_curso EXISTE
SELECT 'Verificando tabla estudiante_curso:' as info;
SHOW TABLES LIKE 'estudiante_curso';

-- 3. INSERTAR SOLO SI TODO ESTÁ CORRECTO
-- Descomenta las siguientes líneas SOLO si las verificaciones anteriores son exitosas:

/*
INSERT INTO estudiante_curso (estudiante_id, curso_id) VALUES
(1, 1), -- Ana María en Programación I
(1, 2), -- Ana María en Cálculo I  
(2, 1), -- Pedro José en Programación I
(2, 3), -- Pedro José en Base de Datos
(3, 4); -- Laura Patricia en Álgebra Lineal
*/

-- 4. VERIFICAR INSERCIÓN (ejecutar después del INSERT)
/*
SELECT 'Datos insertados en estudiante_curso:' as resultado;
SELECT e.nombre as estudiante_nombre, 
       c.nombre as curso_nombre,
       c.codigo as curso_codigo
FROM estudiante_curso ec
JOIN estudiantes e ON ec.estudiante_id = e.id
JOIN cursos c ON ec.curso_id = c.id
ORDER BY e.nombre;
*/