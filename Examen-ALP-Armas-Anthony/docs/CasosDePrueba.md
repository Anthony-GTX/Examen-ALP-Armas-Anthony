# Casos de prueba
| Caso | Entrada | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|
| CP01 | E010; Juan Mora; 15;16;17 | Registrado correctamente | | |
| CP02 | Codigo E001 (existente) | "Ese codigo ya existe" | | |
| CP03 | Nota 25 | Pide la nota de nuevo | | |
| CP04 | E004 notas 14;14;14 (limite 14) | Promedio 14.00 -> APROBADO | | |
| CP05 | Buscar E001 | Muestra datos completos | | |
| CP06 | Buscar E999 | Mensaje "No existe..." | | |
| CP07 | Reporte con lista vacia (sin archivo) | Mensaje sin estudiantes, sin error | | |
| CP08 | Registrar, salir y volver a ejecutar | Los registros se recuperan | | |
