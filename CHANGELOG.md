# Changelog

Todos los cambios importantes en este proyecto serán documentados en este archivo.

Este proyecto sigue versionado semántico (SemVer) y el formato de [Keep a Changelog](https://keepachangelog.com/es-ES/1.0.0/).

---
## [1.0.0] - 2026-12-10
### Added
* Se agrega el método `buscar(Empleado, LocalDate)` en `com.ferbo.sgp.core.dao.AsistenciaDAO` que realiza una búsqueda por Empleado y Fecha (registro del evento). Devuelve un `Optional<Asistencia>`.

* `com.ferbo.sgp.core.dao.DiaNoLaboralDAO` incorpora el método `buscar(Pais, LocalDate)` que realiza una búsqueda de un día no laboral por País y por fecha. Devuelve un `Optional<DiaNoLaboral>`.

* `com.ferbo.sgp.core.model.Asistencia` agrega los atributos fecha, comidaInicio, comidaFin de tipo LocalDate;

* Se agrega la clase `com.ferbo.sgp.core.dao.VacacionesDAO`.

* Se agrega la clase `com.ferbo.sgp.core.model.RegistroVacaciones`.


### Changed
* `com.ferbo.sgp.core.dao.DiaNoLaboralDAO` cambia su constructor `DiaNolaboralDAO(Class<DiaNoLaboral>)` de *public* a *private*, debido a que este constructor debe implementarse por la herencia de `com.ferbo.sgp.core.dao.BaseDAO`, pero no tiene un uso relevante en el resto de código.

* `com.ferbo.sgp.core.dao.EmpleadoDAO` cambia la firma del método `buscarActivos(Date)` por `buscarActivos(LocalDate)`.

* `com.ferbo.sgp.core.dao.EstatusAsistenciaDAO` cambia de nombre por `com.ferbo.sgp.core.dao.AsistenciaStatusDAO`.

* `com.ferbo.sgp.core.dao.ParametroDAO` cambia su constructor `ParametroDAO(Class<Parametro>)` de *public* a *private*, debido a que este constructor debe implementarse por la herencia de `com.ferbo.sgp.core.dao.BaseDAO`, pero no tiene un uso relevante en el resto de código.

* `com.ferbo.sgp.core.dao.ParametroDAO` cambia la firma del método `buscarPorClave(String)`, ahora devuelve un `Optional<Parametro>`.

* `com.ferbo.sgp.core.model.Asistencia` cambia el tipo de dato de sus atributos `fechaEntrada` y `fechaSalida` de `java.util.Date` a `java.time.LocalDateTime`.

* `com.ferbo.sgp.core.model.DatoEmpresarial` cambia el tipo de dato de sus atributos `fechaIngreso`, `fechaBaja`, `horaEntrada` y `horaSalida` de `java.util.Date` a `java.time.LocalDate` y `java.time.LocalTime`.

* `com.ferbo.sgp.core.model.DiaNoLaboral` cambia el tipo de dato de su atributo `fecha`de `java.util.Date` a `java.time.LocalDate`. También cambia el nombre del atributo `oficial` por `obligatorio`.

* `com.ferbo.sgp.core.model.Empleado` cambia el tipo de dato de sus atributos `fechaNacimiento`, `fechaRegistro`, `fechaModificacion` de `java.util.Date` a `java.time.LocalDate` y `java.time.LocalDateTime`.

* `com.ferbo.sgp.core.model.EstatusAsistencia` cambia de nombre por `com.ferbo.sgp.core.model.AsistenciaStatus`.

* `com.ferbo.sgp.core.model.Pais` cambia la forma de calcular su `hashCode()`.

* `com.ferbo.sgp.core.model.Parametro` cambia la forma de calcular su `hashCode()`.

* `com.ferbo.sgp.core.model.Planta` cambia la forma de calcular su `hashCode()`.

* `com.ferbo.sgp.core.model.RolSistema` cambia la forma de calcular su `hashCode()`.

* `com.ferbo.sgp.core.model.Vacaciones` cambia el tipo de dato de sus atributos `fechaInicio` y `fechaFin` de `java.util.Date` a `java.time.LocalDate`. Corrige la escritura `camelCase` de los atributos `diasTotales`, `diasTomados`, `primaPagada`, `diasPendientesPagados`. Cambia el nombre del atributo `idVacaciones` por `id`.

### Deprecated
* Se desaprueba el uso de la clase `com.ferbo.sgp.core.business.DiaNoLaboralBL`, debido a que esta clase contiene logica de negocio, misma que debería estar contenida en el proyecto que consume esta biblioteca.
* Se desaprueba el uso de la clase `com.ferbo.sgp.core.business.EmpleadoBL` debido a que esta clase contiene lógica de negocio, misma que debería estar contenida en el proyecto que consume esta biblioteca.



## [0.2.0] - 2026-11-17
### Added 
* En DiaNoLaborableBL se agrega:
    * esDiaNoLaboral(Date fecha, String pais), que determina si una fecha corresponde a un día no laborable en el país especificado.
* En EmpleadoBL se agrega:
    * asignarHorarioDeEmpleadoARegistro(Empleado empleado, Date horaInicio, Date horaFin), que asigna las horas de entrada y salida configuradas para el empleado. Si no cuenta con alguna de ellas, establece horarios predeterminados: 07:00 para la entrada y 16:00 para la salida.
    * getDiasDescansoPorEmpleado(List<String> diasLaborables), que determina y devuelve los días de descanso del empleado a partir de los días de la semana y los días laborables establecidos para este.
    * crearAsistencia(Empleado empleado, EstatusAsistencia estatusAsistencia, Date horaInicio, Date horaFin), que crea y devuelve un objeto Asistencia con la información del empleado, el estatus de asistencia y los horarios de entrada y salida proporcionados.
    * generarDiaNoLaboral(Empleado empleado), que valida si el día corresponde a un día no laborable para el empleado y, de ser así, crea y guarda el registro de asistencia correspondiente.
    * generarDiaDescanso(Empleado empleado), que determina si el día corresponde a un día de descanso del empleado y, de ser así, crea y guarda el registro de asistencia correspondiente, considerando los días de descanso establecidos individualmente para cada empleado.
    

## [0.1.1] - 2026-04-16

### Added
* Se agregan archivos de documentación del proyecto (README.md, CHANGELOG.md y LICENSE).

### Changed
* Se actualiza dependencia de `mysql-connector-j` de `8.0.33` a `8.4.0`.
* Se actualiza dependencia `sgp-tools` de la versión `0.0.1` a la `0.0.2`.

### Maintenance
- **CI/CD:** Implementado pipeline automatizado de compilación y despliegue a GitHub Packages.

## Nota
Los cambios previos a esta versión (desde el inicio del proyecto) no están documentados por tratarse de la fase inicial de desarrollo.
