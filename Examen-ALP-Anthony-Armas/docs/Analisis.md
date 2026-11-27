# Análisis del sistema AulaLogic

**Estudiante:** Anthony Armas — **1er Semestre, Paralelo B**  
**Variante de referencia:** B (mínimo 12/20).

## 1. Entrada, proceso y salida

### Entradas
- Código único del estudiante (texto).
- Nombre completo (texto).
- Tres calificaciones enteras de 0 a 20.
- Opción del menú y código para consultas.

### Procesos
- Validar campos, rango de notas y unicidad del código.
- Almacenar las tres notas en un arreglo `int[]` y los estudiantes en `ArrayList<Estudiante>`.
- Calcular promedio usando división real (`/ 3.0`), máximo, mínimo y estado.
- Buscar por código y ordenar por promedio descendente.
- Calcular totales, promedio general, porcentaje de aprobados, extremos y estudiantes bajo el promedio general.
- Leer y escribir el archivo delimitado por punto y coma.

### Salidas
- Confirmaciones y mensajes de validación.
- Listado y ficha individual.
- Reporte académico y ranking.
- Archivo persistente `datos/estudiantes.txt`.

## 2. Arquitectura

| Clase | Responsabilidad |
|---|---|
| `Estudiante` | Datos privados, arreglo de notas y cálculos individuales. |
| `GestionAcademica` | ArrayList, registro, búsqueda, ranking y reporte. |
| `GestorArchivos` | Lectura y escritura con BufferedReader/Writer. |
| `Main` | Menú, entrada por consola y coordinación. |

## 3. Reglas implementadas
- Código y nombre no vacíos ni con `;`.
- Código sin duplicados (comparación sin distinguir mayúsculas).
- Tres notas enteras entre 0 y 20.
- Aprobado si promedio >= límite configurado.
- Variante B de referencia: límite 12.
- Archivo actualizado completo, sin anexar registros repetidos.

## 4. Ejemplo de datos de prueba
El archivo inicial incluye:
- E001;Ana Torres;15;18;12 → promedio 15.00.
- E002;Luis Pérez;8;10;12 → promedio 10.00.
- E003;Marta Ruiz;12;12;12 → promedio 12.00 (exactamente el límite B).

## 5. Compilación y ejecución
```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

## 6. Secuencia de commits sugerida
Ejecutar los commits individualmente mientras se desarrolla:
```bash
git add README.md docs/Analisis.md
git commit -m "1. Analisis y estructura inicial"
git add src/Estudiante.java src/GestionAcademica.java
git commit -m "2. Implementacion de clases y registro"
git add src/GestorArchivos.java src/Main.java datos/estudiantes.txt
git commit -m "3. Procesamiento y persistencia"
git add docs/CasosDePrueba.md evidencias/
git commit -m "4. Pruebas y documentacion final"
```
