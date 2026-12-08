# Pruebas de funcionamiento

Se documentan los 16 casos solicitados en el deber. Los resultados esperados se revisaron con las reglas implementadas en el programa.

| N.º | Caso | Resultado |
|---:|---|---|
| 1 | Registrar animal válido | Registro exitoso |
| 2 | ID existente | Rechazado por ID repetido |
| 3 | Edad negativa | Rechazada por validación |
| 4 | Peso negativo | Rechazado por validación |
| 5 | Buscar animal inexistente | Mensaje: Animal no encontrado |
| 6 | Pato vuela con energía 100 | Energía queda en 85 |
| 7 | Elefante intenta volar | Capacidad no soportada |
| 8 | Delfín nada con energía 5 | Energía insuficiente, no realiza actividad |
| 9 | Alimentar sin parámetros con energía 90 | Energía queda en 100 |
| 10 | Descansar 30 min con energía 80 | Energía queda en 100 |
| 11 | Duplicar animal | Se registra una copia independiente con nuevo ID |
| 12 | Modificar copia | El original no cambia |
| 13 | Eliminar animal | Se actualizan las colecciones |
| 14 | Clasificar varias capacidades | El animal aparece en las listas de sus capacidades |
| 15 | Estadísticas sin animales | Muestra mensaje y no genera error |
| 16 | Opción inválida | Muestra mensaje y regresa al menú |
