# citas - Sistema de Gestión de Citas Médicas

Proyecto escolar de escritorio hecho en **Java Swing** con conexión a **MySQL/MariaDB usando XAMPP**.

## Módulos principales

1. **Clínica / Hospital**
   - Registro de doctores.
   - Registro de especialidades.
   - Consulta de pacientes.
   - Programación automática de citas según síntomas y especialidad.
   - Consulta de citas agendadas.

2. **Portal del Paciente**
   - Registro de datos personales.
   - Registro de síntomas.
   - Asignación automática de especialidad, doctor, fecha y hora.
   - Consulta de citas del paciente.

## Base de datos

La base de datos se llama:

```text
citas
```

Datos predeterminados para XAMPP:

```java
HOST = "localhost"
PUERTO = "3306"
BASE_DATOS = "citas"
USUARIO = "root"
CONTRASENA = ""
```

El programa intenta crear automáticamente la base de datos y las tablas al iniciar.
También puedes ejecutar manualmente el archivo:

```text
src/main/resources/database.sql
```

en phpMyAdmin.

## Abrir en NetBeans

1. Descomprime el ZIP.
2. Abre NetBeans.
3. Selecciona **File > Open Project**.
4. Escoge la carpeta **citas**.
5. Inicia MySQL desde XAMPP.
6. Ejecuta el proyecto.

## Flujo recomendado

1. Abrir el módulo **Clínica / Hospital**.
2. Registrar o revisar especialidades y doctores.
3. Abrir el **Portal del Paciente**.
4. Registrar un paciente con síntomas.
5. El sistema asignará especialidad y doctor automáticamente.
6. Consultar la cita generada desde cualquiera de los dos módulos.

## Nota

Si tu MySQL tiene contraseña o usa otro puerto, modifica:

```text
src/main/java/com/citas/db/ConexionBD.java
```
