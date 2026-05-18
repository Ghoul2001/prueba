Instrucciones Generales:
Utilice el IDE de su preferencia (se recomienda Eclipse con Spring Tools Suite
El proyecto debe ser creado usando Spring Initializr
Duración estimada: 90 minutos.
--------------------------------------------------------------------------------
Parte 1: Configuración del Proyecto (1 punto)
Cree un nuevo Spring Starter Project con los siguientes parámetros:
Name: prueba
Group: com.evaluacion
Artifact: app
Java Version: 17 o superior.
Añada las siguientes dependencias fundamentales:
Spring Web (para MVC y REST).
Thymeleaf (para el motor de plantillas).
Spring Boot DevTools (para agilizar el desarrollo).
Parte 2: Definición del Modelo (1 puntos)
Cree un paquete llamado com.evaluacion.app.model.
Dentro de este paquete, cree una clase POJO llamada Producto.java con los siguientes atributos privados: id (int), nombre (String), categoria (String), cantidad(int) y precio (double)
Implemente el constructor con parámetros, así como los métodos getters y setters necesarios
Parte 3: Implementación de la Arquitectura MVC con Thymeleaf (1.5 puntos)
Cree un paquete llamado com.evaluacion.app.controllers
Implemente un controlador llamado ProductoController.java usando la anotación @Controller
Defina un método con @GetMapping("/ver-producto") que realice lo siguiente:
Instancie un objeto de la clase Producto con datos ficticios.
Utilice el objeto Model para pasar el producto a la vista bajo el nombre "item".
Retorne una vista llamada detalleProducto.
En la carpeta src/main/resources/templates, cree el archivo detalleProducto.html.
Utilice directivas de Thymeleaf (th:text) y Bootstrap para mostrar el nombre, categoría, cantidad y precio del producto en una página web
Parte 4: Creación de un API RESTful (1.5 puntos)
Cree un paquete llamado com.evaluacion.app.controllers.rest.
Implemente un controlador llamado ProductoRestController.java usando la anotación @RestControlle.
Configure un @RequestMapping("/api/v1") a nivel de clase.
Cree un método con @GetMapping("/productos") que:
Cree una instancia de Producto.
Retorne directamente el objeto o un Map<String, Object> para que Spring lo transforme automáticamente a formato JSON
