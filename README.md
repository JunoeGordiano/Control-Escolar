//Requisitos previos
Tener instalado Java JDK y Apache NetBeans.
Tener un servidor local de MySQL (como XAMPP) o acceso a una base de datos.

//Configuración e instalación
Prepara la Base de Datos:
Abre tu gestor de base de datos (phpMyAdmin o similar).
Crea una base de datos nueva y ejecuta el script .sql incluido en este proyecto para crear las tablas necesarias.

//Configura la conexión en el código:
Abre el proyecto en NetBeans.
Localiza la clase o archivo donde se define la conexión JDBC (usualmente incluye DriverManager.getConnection o un archivo de configuración).
Modifica los parámetros de conexión (nombre de la base de datos, usuario y contraseña local) para que coincidan con tu entorno local.

//Ejecuta:
Construye y ejecuta la aplicación desde NetBeans para verificar que conecta correctamente a tus tablas.
