# Inspector HTTP

### Gabriela Martínez Menegatty

## 1. Descripción

Este proyecto consiste en desarrollar un programa en Java que permite 
inspeccionar una dirección URL mediante una petición HTTP GET.

El programa solicita una URL al usuario, realiza una petición HTTP y 
muestra información sobre la respuesta recibida.

Además, establece un tiempo máximo de espera de 4 segundos para evitar 
que la aplicación permanezca esperando indefinidamente.

## 2. Objetivos

- Solicitar una dirección URL al usuario.
- Realizar una petición HTTP GET.
- Establecer un timeout de 4 segundos.
- Mostrar el código de estado HTTP.
- Interpretar el significado del código recibido.
- Contar el número de caracteres del cuerpo de la respuesta.
- Guardar el contenido HTML en un archivo llamado `pagina.html` cuando el código recibido sea 200.
- Gestionar los posibles errores sin mostrar trazas de error.

## 3. Tecnologías utilizadas

- Java.
- `HttpClient`: permite realizar peticiones HTTP.
- `HttpRequest`: permite construir la petición.
- `HttpResponse`: permite recibir y consultar la respuesta.
- `URI`: permite representar la dirección URL.
- `Scanner`: permite introducir la URL por teclado.
- `Duration`: permite establecer el tiempo máximo de espera.
- `FileWriter`: permite guardar el contenido HTML en un archivo.

## 4. Funcionamiento del programa

El programa sigue estos pasos:

1. Solicita al usuario una URL.
2. Crea un cliente HTTP con un tiempo máximo de conexión de 4 segundos.
3. Construye una petición GET con un timeout de 4 segundos.
4. Envía la petición y recibe la respuesta.
5. Muestra el código de estado HTTP.
6. Interpreta el código recibido:
    - **2xx:** Éxito.
    - **3xx:** Redirección.
    - **4xx:** Error del cliente.
    - **5xx:** Error del servidor.
7. Calcula el número de caracteres del cuerpo de la respuesta.
8. Si el código es 200, guarda el contenido HTML en `pagina.html`.

## 5. Gestión de errores

El programa controla diferentes situaciones:

| Error | Mensaje mostrado |
|---|---|
| URL incorrecta | La URL no tiene un formato válido. |
| Timeout | La petición ha superado el tiempo máximo de 4 segundos. |
| Error de conexión | No se pudo establecer la conexión o recibir la respuesta. |
| Petición interrumpida | La petición fue interrumpida. |
| Error al guardar | Error al guardar el archivo HTML. |

Los errores se gestionan mediante bloques `catch`, mostrando mensajes 
claros al usuario y evitando mostrar trazas de error.

## 6. Pruebas realizadas

### Prueba 1: URL con redirección

Se introduce una dirección que devuelve un código HTTP 301.

**Resultado esperado:** el programa muestra el código 301 y el 
significado «Redirección».

![Captura de la prueba 301](capturas/redireccion.png)

### Prueba 2: URL inexistente

Se introduce una dirección que devuelve un código HTTP 404.

**Resultado esperado:** el programa muestra el código 404 y el 
significado «Error del cliente».

![Captura de la prueba 404](capturas/no_existe.png)

### Prueba 3: URL mal formada

Se introduce una dirección sin el protocolo correspondiente, por ejemplo:

`www.google.es`

**Resultado esperado:** el programa muestra un mensaje indicando 
que la URL no tiene un formato válido.

![mal_escrita.png](capturas/mal_escrita.png)

### Prueba 4: Tiempo de espera agotado

Se introduce una dirección que tarda más de 4 segundos en responder.

**Resultado esperado:** el programa muestra un mensaje indicando 
que se ha superado el tiempo máximo de espera.

![tarda.png](capturas/tarda.png)

### Prueba 5: URL correcta

Se introduce una dirección que devuelve el código HTTP 200.

**Resultado esperado:** el programa muestra el código 200, 
indica que la petición ha tenido éxito y guarda el contenido HTML 
en el archivo `pagina.html`.

![exito.png](capturas/exito.png)

## 7. Archivos del proyecto

- `Inspector_http.java`: contiene el código principal del programa.
- `pagina.html`: archivo generado cuando se recibe una respuesta HTTP 200.
- `README.md`: documentación del proyecto.
- `capturas/`: carpeta con las imágenes de las pruebas realizadas.

## 8. Conclusión

Con este ejercicio se ha aprendido a realizar peticiones HTTP GET 
utilizando `HttpClient` en Java.

También se ha trabajado con los códigos de estado HTTP, la interpretación 
de las respuestas, el establecimiento de tiempos máximos de espera y 
la gestión de errores.

Por último, se ha utilizado `FileWriter` para guardar el contenido HTML 
recibido cuando la respuesta tiene un código 200.

## 9. Declaración de uso de inteligencia artificial

Se ha utilizado ChatGPT como herramienta para la realización del README
además, se le preguntó cuál sería la mejor opción para guardarlo en `pagina.html`.
