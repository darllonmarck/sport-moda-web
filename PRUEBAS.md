# Pruebas básicas de los módulos web

Cada prueba se hace en el navegador, en http://localhost:8080/sportmoda/ . Completa la columna "Resultado" al probar.

## Módulo de categorías
| N.º | Prueba | Datos de entrada | Resultado esperado | Resultado |
|---|---|---|---|---|
| C1 | Consultar (GET) | Abrir /categorias | Se ve la lista con las categorías | |
| C2 | Crear (POST) | Nombre "Zapatos", descripción "Calzado casual" | Mensaje de éxito y aparece en la lista | |
| C3 | Validación | Nombre vacío | El navegador pide el campo (required) | |
| C4 | Nombre repetido | Crear otra vez "Zapatos" | Mensaje de error (ya existe) | |
| C5 | Editar | Clic en Editar de "Zapatos", cambiar la descripción | Mensaje de éxito y el cambio se ve en la lista | |
| C6 | Eliminar sin productos | Eliminar "Zapatos" | Mensaje de éxito y desaparece | |
| C7 | Eliminar con productos | Eliminar "Jeans" | Mensaje de error: tiene productos asociados | |

## Módulo de productos
| N.º | Prueba | Datos de entrada | Resultado esperado | Resultado |
|---|---|---|---|---|
| P1 | Consultar (GET) | Abrir /productos | Se ve la lista con su categoría y estado | |
| P2 | Crear (POST) | SM-004, Camiseta estampada, Camisetas, L, Negro, 55000, 20, 5 | Mensaje de éxito y aparece en la lista | |
| P3 | Código repetido | Crear otra vez SM-004 | Mensaje de error (ya existe) | |
| P4 | Precio negativo | Precio -5 | El navegador no deja enviar (min=0) | |
| P5 | Editar | Editar SM-004: precio 65000 y stock 25 | Mensaje de éxito y el cambio se ve en la lista | |
| P6 | Filtro (GET con parámetro) | Clic en "Ver solo stock bajo" | Solo aparece el jean clásico | |
| P7 | Eliminar | Eliminar SM-004 | Mensaje de éxito y desaparece | |
