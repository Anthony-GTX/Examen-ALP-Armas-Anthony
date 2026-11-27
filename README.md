# AulaLogic — Examen práctico integrador ALP

**Estudiante:** Anthony Armas  
**Curso:** 1er Semestre  
**Paralelo:** B  
**Asignatura:** Algoritmos y Lógica de Programación  
**Variante de referencia:** B — promedio mínimo de aprobación: 12/20

## Descripción
Aplicación de consola en Java para registrar, consultar y procesar calificaciones de estudiantes. Los datos se guardan en `datos/estudiantes.txt` y se recuperan al iniciar.

## Requisitos
- JDK 8 o superior.
- Terminal o consola.

## Compilar
Desde la carpeta raíz del proyecto:

```bash
javac -encoding UTF-8 -d out src/*.java
```

## Ejecutar

```bash
java -cp out Main
```

## Funcionalidades
1. Registrar estudiantes con código único, nombre y tres notas entre 0 y 20.
2. Listar estudiantes.
3. Buscar por código.
4. Generar indicadores, promedios, estados y ranking.
5. Guardar manualmente.
6. Guardar automáticamente antes de salir y recuperar al iniciar.

## Variante
El archivo `src/Main.java` usa la variante B (12/20) como ejemplo. Si se asigna otra, modificar `LIMITE_APROBACION`:
A=11, B=12, C=13, D=14, E=15, F=16, G=17, H=18.

## Estructura
- `src/`: cuatro clases solicitadas.
- `datos/`: archivo de persistencia.
- `docs/`: análisis y matriz de pruebas.
- `evidencias/`: espacio para capturas reales de ejecución.

## Limitaciones / observaciones
- La variante B se toma como supuesto de trabajo porque el documento no especifica la variante individual del estudiante.
- Los registros inválidos o duplicados encontrados al cargar se omiten y se informa por consola.
- `evidencias/Ejecucion.png` debe sustituirse por una captura real al ejecutar el programa.

## Git
El examen solicita al menos cuatro commits progresivos. Se incluyen comandos de referencia en `docs/Analisis.md`; deben ejecutarse durante el desarrollo real, no simularse.
