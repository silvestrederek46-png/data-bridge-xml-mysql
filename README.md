# Data Bridge – Automatización XML a MySQL

Aplicación de consola en **Java** desarrollada para el módulo de Acceso a Datos (2.º DAM). Automatiza la lectura de ficheros XML con lotes de envíos y su inserción segura en una base de datos relacional **MySQL**, garantizando la integridad de los datos mediante control manual de transacciones.

## Funcionalidades principales
- **Lectura y parseo XML:** Procesamiento de archivos `.xml` ubicados en la carpeta `entrada/` utilizando el parser **DOM** de Java para transformarlos en objetos `Envio`.
- **Inserción segura con JDBC:** Uso de `PreparedStatement` para prevenir inyecciones SQL al insertar registros en la tabla `logistica.envios`.
- **Control manual de transacciones:** Desactivación de `autoCommit` (`setAutoCommit(false)`). Si todos los registros del lote son válidos, se ejecuta `commit()`; si algún envío falla (por ejemplo, una clave primaria duplicada), se lanza un `rollback()` completo para no dejar datos a medias.
- **Gestión automática de ficheros:** Tras un `commit()` exitoso, el archivo XML se mueve a la carpeta `historico/`. Si ocurre un error y se revierte la transacción, el fichero defectuoso se elimina de `entrada/`.

## Estructura del proyecto
- `Envio.java`: Clase modelo (POJO) con los atributos del envío (`codigo`, `origen`, `destino`).
- `ParserXML.java`: Motor de lectura XML con DOM.
- `EnvioDAO.java`: Lógica de conexión JDBC, `PreparedStatement` y control de transacciones (`commit`/`rollback`).
- `script_bd.sql`: Script SQL para crear la base de datos `logistica` y la tabla `envios`.
- `entrada/datos.xml`: Fichero XML de prueba listo para procesar.
- `historico/`: Directorio de destino para los lotes procesados correctamente.

## Tecnologías utilizadas
- Java & Maven
- JDBC (`mysql-connector-j`)
- MySQL / MySQL Workbench
- XML (DOM Parser)

## Cómo ejecutar el proyecto
1. Ejecuta el archivo `script_bd.sql` en **MySQL Workbench** para crear la base de datos y la tabla.
2. Abre el proyecto en **IntelliJ IDEA**, recarga las dependencias de Maven y verifica las credenciales de conexión a tu servidor MySQL local.
3. Asegúrate de tener el archivo `datos.xml` dentro de la carpeta `entrada/`.
4. Ejecuta la clase principal y comprueba los resultados en MySQL y en la carpeta `historico/`.

---
*Desarrollado por Derek Silvestre – Estudiante de 2.º DAM.*
