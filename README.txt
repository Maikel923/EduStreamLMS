
                     EDUSTREAM LMS
                Sistema de gestión educativa
============================================================

1. ¿Que es el proyecto EduStream y cual es su proposito?

EduStream LMS es una aplicación de escritorio desarrollada en Java
para gestionar usuarios, cursos e inscripciones en un entorno
educativo (Universidad , colegio). Permite iniciar sesión como profesor o estudiante y
realizar las operaciones correspondientes a cada tipo de usuario.
La información se almacena en una base de datos relacional MySQL.

El proyecto aplica la programación orientada a objetos, herencia,
clases abstractas, interfaces, colecciones, manejo de excepciones,
conexión JDBC, patrón DAO e interfaces gráficas con Java Swing.
No requiere un servidor web ni un navegador , ya que se trabajo a nivel local.

2. Integrantes del proyecto: 

Dilan , Maikel, Brandon, David y José.

3. Funcionalidades

Profesor:
- Iniciar y cerrar sesión.
- Consultar y actualizar la lista de sus propios cursos.
- Registrar nuevos cursos asociados a su usuario.
- Regresar al menú principal.

Estudiante:
- Iniciar y cerrar sesión.
- Consultar sus cursos registrados.
- Seleccionar un curso y realizar la matrícula.
- Recibir un aviso si ya está matriculado en el curso seleccionado.
- Regresar al menú principal.

Sistema:
- Validación de credenciales mediante la base de datos.
- Control de sesión y permisos según el rol del usuario.
- Validación de acceso a las operaciones protegidas.
- Mensajes de error de conexión, consultas y matrículas.

4. Tecnologias y requisito para poder proceder con la instalacón 

- Java JDK 25, según la configuración del archivo pom.xml.
- Apache NetBeans compatible con JDK 25.
- Maven (puede utilizarse el incluido en NetBeans).
- MySQL Server, instalado y en ejecución.
- MySQL Workbench para importar y consultar la base de datos.
- MySQL Connector/J 9.5.0, declarado como dependencia en Maven.
- Internet para descargar las dependencias de Maven si no están
  disponibles localmente.

5. Estructura del proyecto

EdustreamLMS/
  pom.xml                 Configuración y dependencias Maven.
  edustream_db.sql         Creación de tablas y datos de prueba.
  README.txt              Documentación del proyecto.
  src/main/java/          Código fuente.
  src/test/java/          Pruebas de seguridad.

Paquetes principales:

com.edustream.edustream
  Usuario, Estudiante, Profesor, Curso e Inscripcion: modelos.
  ICursoOperaciones y CursoColeccion: interfaz y colección de cursos.
  Conexion: conexión JDBC con MySQL.
  UsuarioDAO, CursoDAO e InscripcionDAO: acceso a los datos.
  InscripcionDuplicadaException y ErrorBaseDatos: manejo de errores.

com.edustream.proyectofinal.vistas
  VentanaLogin: inicio de sesión.
  MenuPrincipal: navegación según el rol del usuario.
  VentanaCursos: consulta y registro de cursos.
  VentanaInscripciones: matrícula de estudiantes.
  ControlAcceso: comprobación de acceso.
  MesajesError: Mesajes que se muestran como errores.
com.mycompany.edustreamlms
  EdustreamLMS: clase principal.
  ConexionBD: clase alternativa de prueba de conexión, no utilizada
  por las ventanas actuales.

com.mycompany.edustreamlms.seguridad
  Sesion: administración del usuario autenticado.
  Seguridad: validación de sesión, identidad y permisos.

6. Bases de datos (MySQL)

Nombre: edustream_db.

Tablas:
- usuarios: información general, credenciales y tipo de usuario.
- estudiantes: carnet y carrera, vinculados a usuarios.
- profesores: especialidad, vinculada a usuarios.
- cursos: nombre, descripción y profesor responsable.
- inscripciones: relación entre estudiante y curso, fecha y estado.

Un profesor puede tener varios cursos y un estudiante puede
matricular varios cursos mediante la tabla inscripciones.

7. Instalación de la Base de Datos (MySQL)

1. Iniciar MySQL Server y abrir MySQL Workbench.
2. Conectarse al servidor local con un usuario autorizado.
3. Abrir el archivo edustream_db.sql incluido en el proyecto.
4. Ejecutar todo el script sobre una base nueva.
5. Actualizar el apartado Schemas y verificar edustream_db y sus
   cinco tablas.

El script contiene registros de prueba con identificadores fijos.
No ejecutar nuevamente los INSERT sobre una base con datos sin
revisarlos previamente, ya que pueden producirse duplicados.

8. Configuración y ejecución del Netbeans

1. Descomprimir el archivo ZIP del proyecto.
2. Abrir NetBeans y seleccionar File > Open Project.
3. Seleccionar la carpeta EdustreamLMS que contiene pom.xml.
4. En Source Packages, abrir el paquete com.edustream.edustream.
5. Abrir Conexion.java y revisar los siguientes valores:

   URL = jdbc:mysql://localhost:3306/edustream_db
   USER = root (o el usuario autorizado de MySQL)
   PASS = contraseña real de MySQL en la computadora local.

6. Guardar los cambios. No publicar contraseñas personales en GitHub.
7. Verificar que el proyecto utilice JDK 25 y que Maven haya
   descargado las dependencias.
8. Hacer clic derecho sobre el proyecto y seleccionar Clean and Build.
9. Seleccionar Run para iniciar la aplicación.

Clase principal:
com.mycompany.edustreamlms.EdustreamLMS

9. Cuentas con las que se hicieron pruebas

Rol          Correo                    Contraseña
Profesor     pcordero@utc.ac.cr         1234
Estudiante   dilan@edustream.com        1234
Estudiante   maikel@edustream.com       1234

Estas cuentas corresponden al SQL incluido en esta versión.
Las contraseñas son únicamente para pruebas locales.

10. Manual de el proyecto para el usuario (Como usar el app)

Ingresar el correo y la contraseña en la ventana de inicio de sesión.
Si los datos son correctos, aparecerá el menú correspondiente al rol.

Profesor: abrir la consulta de cursos, actualizar la lista o utilizar
Agregar curso. Escribir el nombre y descripción y confirmar el registro.
El sistema asigna el curso al profesor autenticado.

Estudiante: consultar los cursos o ingresar a la opción de matrícula.
Seleccionar un curso y pulsar Matricular. El sistema informa el
resultado y advierte si existe una inscripción previa.

Utilizar Regresar para volver al menú y Cerrar sesión para finalizar
la sesión e ingresar con otra cuenta.

11. Pruebas del sistema que se realizo

- Ingresamos con las tres cuentas de prueba.
- Introducir credenciales incorrectas y verificar el aviso (con profesor y en reuniones).
- Registrar un curso como profesor y comprobar que aparezca en su lista (con profesor.
- Verificar que el profesor no pueda matricularse y que el estudiante
  no pueda registrar cursos.
- Intentar repetir una matrícula de Usuarios de prueba  Programación 2.
- Matricular a usuario Maikel en Bases de Datos I sobre una base de prueba.
- Regresar al menú, cerrar sesión e ingresar con otro usuario.
- Detener MySQL en un entorno de prueba y verificar los avisos de error.
- Al disponer de un segundo profesor, verificar que cada profesor vea
  solamente sus propios cursos y no pueda registrar cursos con ID ajeno.

Pruebas de seguridad sin base de datos (terminal Bash, desde la raíz):

mkdir -p pruebas-build
javac -encoding UTF-8 -d pruebas-build $(find src/main/java -name '*.java') src/test/java/PruebaSeguridad.java
java -cp pruebas-build PruebaSeguridad

12. Estado actual y mejoras realizadas con proyecto finalizado

La versión final del proyecto  dispone de control de sesión y roles, con un filtro
provisional de cursos por profesor en Java. Se realiza  la
consulta SQL definitiva por profesor, los JOIN para mostrar su ID y
nombre, la separación visual de cursos matriculados y disponibles,
la actualización coordinada de contraseñas según el requisito académico
y los datos de prueba de un segundo profesor.

El SQL mostraba las contraseñas tal cuales como los usuarios las anotaban por lo cual se implemento 
un cifrado llamado MD5 para eliminar ese bache de seguridad.

La compilación y las pruebas de seguridad sin base de datos se comprobaron
previamente con JDK 25 la ejecución completa Maven, las ventanas gráficas y MySQL en el equipo local.

============================================================
