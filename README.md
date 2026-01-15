📦 API Gestión de Bazar - Spring Boot

Bienvenido al Backend del sistema de gestión para "El Bazar". Esta API REST permite administrar productos, clientes y ventas de forma eficiente, incluyendo control de stock y reportes avanzados.

🚀 Características Principales

CRUD Completo: Gestión de Productos, Clientes y Ventas.

Gestión de Stock: (Bonus) Descuento automático de stock al realizar una venta.

Patrón DTO: Implementado para reportes de ventas y mayor venta.

Manejo de Errores: Control de excepciones personalizado y logs detallados con SLF4J.

Persistencia: Base de datos relacional MySQL con Hibernate/JPA.

🛠️ Tecnologías Utilizadas

Lenguaje: Java 21 (o 17/25 según tu versión).

Framework: Spring Boot 3.x.

Base de Datos: MySQL.

Herramientas: Maven, Lombok, Postman.

IDE Recomendado: IntelliJ IDEA.

⚙️ Configuración e Instalación

Clonar el repositorio:

git clone [https://github.com/TU_USUARIO/bazar-api.git](https://github.com/TU_USUARIO/bazar-api.git)


Base de Datos:

Crear una base de datos en MySQL llamada ejercicio2 (o el nombre que hayas puesto).

Configurar las credenciales en src/main/resources/application.properties si son diferentes a root / (vacía).

Ejecutar:

Abrir el proyecto en IntelliJ y ejecutar la clase principal Ejercicio2Application.

🧪 Pruebas (Postman)

Se incluye una Colección de Postman completa para probar todos los endpoints sin configuración manual.

📂 Ubicación: docs/Bazar_API.postman_collection.json

Endpoints Destacados

Método

URL

Descripción

POST

/ventas/crear

Crea una venta y descuenta stock (Bonus).

GET

/ventas/mayor_venta

Devuelve la venta con el monto más alto (DTO).

GET

/productos/falta_stock

Lista productos con stock < 5.

GET

/ventas/{fecha}

Reporte diario de ventas.

🌟 Funcionalidades Extra (Bonus)

Se ha implementado una lógica de negocio robusta en el servicio de ventas (VentaService) que verifica la disponibilidad de stock de cada producto antes de confirmar la transacción. Si no hay stock suficiente, la venta se cancela automáticamente (@Transactional) para mantener la integridad de los datos.

Desarrollado por: Vladys - Estudiante de DAM