package com.ferbo.sgp.core.business;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ferbo.sgp.core.dao.AsistenciaDAO;
import com.ferbo.sgp.core.dao.AsistenciaStatusDAO;
import com.ferbo.sgp.core.dao.EmpleadoDAO;
import com.ferbo.sgp.core.dao.ParametroDAO;
import com.ferbo.sgp.core.model.Asistencia;
import com.ferbo.sgp.core.model.AsistenciaStatus;
import com.ferbo.sgp.core.model.DiaNoLaboral;
import com.ferbo.sgp.core.model.Empleado;
import com.ferbo.sgp.core.model.Parametro;
import com.ferbo.sgp.core.model.Vacaciones;
import com.ferbo.sgp.tools.exceptions.SGPException;
import com.ferbo.sgp.tools.time.DateTool;



/**Esta clase contiene la lógica de negocio para generar información relacionada al
 * empleado (Vacaciones, ausencias, dias de descanso.
 * 
 * @deprecated Desde la versión 1.0.0 de {@code sgp-core} Esta clase contiene lógica
 *             de negocio que no pertenece al núcleo de datos. Por favor, mueva esta
 *             implementación a la capa de servicio del repositorio que la consume,
 *             utilizando únicamente los modelos y DAOs base de {@code sgp-core}.
 *             Será eliminada en futuras versiones mayores.
 */
@Deprecated
public class EmpleadoBL {

    private static final Logger log = LogManager.getLogger(EmpleadoBL.class);

    @Deprecated
    public static List<Empleado> obtenerEmpleados() throws SGPException {
        EmpleadoDAO empleadodao = new EmpleadoDAO();
        return empleadodao.obtenerTodos();
    }
    
    @Deprecated
    public static List<Empleado> obtenerEmpleadosActivos(Date fecha)
    throws SGPException {
    	List<Empleado> empleados = null;
    	EmpleadoDAO empleadoDAO = new EmpleadoDAO();
    	
    	empleados = empleadoDAO.buscarActivos(DateTool.toLocalDate(fecha));
    	
    	return empleados;
    }

    @Deprecated
    public static void generarAnioVacaciones(Empleado empleado) throws SGPException {

        if (empleado.getDatoEmpresarial().getFechaIngreso() == null) {
            throw new SGPException("La fecha de ingreso del empleado está vacía.");
        }

        if (empleado.getDatoEmpresarial().getFechaBaja() != null) {
            throw new SGPException("El empleado " + empleado.getNombre() + " " + empleado.getPrimerApellido() + " " + empleado.getSegundoApellido() + " ya no trabaja en la empresa");
        }

        //int aniotmp = DateTool.getAnio(DateTool.toDate(empleado.getDatoEmpresarial().getFechaIngreso()));
        int anioTmp = empleado.getDatoEmpresarial().getFechaIngreso().getYear();
        //int mestmp = DateTool.getMes(DateTool.toDate(empleado.getDatoEmpresarial().getFechaIngreso()));
        int mesTmp = empleado.getDatoEmpresarial().getFechaIngreso().getMonth().getValue();
        //int diatmp = DateTool.getDia(DateTool.toDate(empleado.getDatoEmpresarial().getFechaIngreso()));
        int diaTmp = empleado.getDatoEmpresarial().getFechaIngreso().getDayOfMonth();

        LocalDate fechaaux = LocalDate.of(anioTmp, mesTmp, diaTmp);

        if (!empleado.getVacaciones().isEmpty()) {
        	//fechaaux = DateTool.toDate(empleado.getVacaciones().get(empleado.getVacaciones().size() - 1).getFechaFin());
            fechaaux = empleado.getVacaciones().get(empleado.getVacaciones().size() - 1).getFechaFin();
        }

        while (fechaaux.isBefore(LocalDate.now())) {
            LocalDate fechaInicio = null;
            LocalDate fechaFin = null;
            LocalDate fechatmp = null;

            int dias = 0;

            if (empleado.getVacaciones().isEmpty()) {
                fechaInicio = fechaaux;
                fechaFin = fechaaux.plusYears(1);
                ParametroDAO parametroDAO = new ParametroDAO();
                Parametro parametro = parametroDAO.buscarPorClave("DIVAC").get();
                String sDias = parametro.getValor();
                dias = Integer.parseInt(sDias);
            } else {
                dias = empleado.getVacaciones().get(empleado.getVacaciones().size() - 1).getDiasTotales();
                fechatmp = empleado.getVacaciones().get(empleado.getVacaciones().size() - 1).getFechaFin();
                fechaInicio = fechatmp.plusDays(1);
                fechaFin = fechaInicio.plusYears(1);

                int tamanio = empleado.getVacaciones().size() + 1;

                if (tamanio >= 2 && tamanio <= 5) {
                    dias = dias + 2;
                }

                if (tamanio >= 10 && tamanio % 5 == 0) {
                    dias = dias + 2;
                }
            }

            fechaFin = fechaFin.minusYears(1);

            Vacaciones ultimasvacaciones = new Vacaciones();

            ultimasvacaciones.setFechaInicio(fechaInicio);
            ultimasvacaciones.setFechaFin(fechaFin);
            ultimasvacaciones.setDiasTotales(dias);
            ultimasvacaciones.setEmpleado(empleado);
            ultimasvacaciones.setDiasTomados(0);
            ultimasvacaciones.setDiasPagados(0);
            ultimasvacaciones.setPrimapagada(Boolean.FALSE);
            ultimasvacaciones.setDiasPendientesPagados(Boolean.FALSE);

            if (empleado.getVacaciones().isEmpty()) {
                List<Vacaciones> vacaciones = new ArrayList<Vacaciones>();
                vacaciones.add(ultimasvacaciones);
                empleado.setVacaciones(vacaciones);
            } else {
                empleado.getVacaciones().add(ultimasvacaciones);
            }
            fechaaux = fechaFin;
        }
    }

    /**Devuelve los días de la semana que un empleado puede laborar.<br>
     * Por ejemplo, si un empleado trabaja de lunes a sábado, se devuelve
     * una lista con L, M. X, J, V, S, siendo los días Lunes, Martes,
     * Miercoles, Jueves, Viernes y Sábado respectivamente.
     * @param empleado
     * @return
     */
    @Deprecated
    public static List<String> diasLaboralesPorSemana(Empleado empleado) {
        List<String> diasLaboralesEmpleado = new ArrayList<String>();

        if (empleado.getDatoEmpresarial().getDiaLunes()) {
            diasLaboralesEmpleado.add("L");
        }

        if (empleado.getDatoEmpresarial().getDiaMartes()) {
            diasLaboralesEmpleado.add("M");
        }

        if (empleado.getDatoEmpresarial().getDiaMiercoles()) {
            diasLaboralesEmpleado.add("X");
        }

        if (empleado.getDatoEmpresarial().getDiaJueves()) {
            diasLaboralesEmpleado.add("J");
        }

        if (empleado.getDatoEmpresarial().getDiaViernes()) {
            diasLaboralesEmpleado.add("V");
        }

        if (empleado.getDatoEmpresarial().getDiaSabado()) {
            diasLaboralesEmpleado.add("S");
        }

        if (empleado.getDatoEmpresarial().getDiaDomingo()) {
            diasLaboralesEmpleado.add("D");
        }

        return diasLaboralesEmpleado;
    }

    @Deprecated
    public static void empleadoTieneDiasLaborales(Empleado empleado) throws SGPException {

        if (empleado == null) {
            throw new SGPException("Error: El empleado no tiene informacion");
        }

        if (empleado.getDatoEmpresarial() == null) {
            throw new SGPException("Error: El empleado no tiene informacion empresarial");
        }

        if (diasLaboralesPorSemana(empleado).isEmpty()) {
            System.out.println("Error: No tiene dias laborales asignados. Por favor contactar a RH");
        }

    }

    @Deprecated
    public static boolean empleadoAsisteEnDiaDescanso(Empleado empleado) {

        List<DiaNoLaboral> diasDescanso = DiaNoLaboralBL.diasDecansoAnioVigente("MX");
        List<String> diasLaboralesEmpleado = new ArrayList<String>();
        String diaLaborando = DateTool.getDiaSemana(DateTool.now());
        LocalDate hoy = LocalDate.now();
        
        diasLaboralesEmpleado = diasLaboralesPorSemana(empleado);

        for (DiaNoLaboral diaDescanso : diasDescanso) {
            if (diaDescanso.getFecha().compareTo(hoy) == 0 && diaDescanso.getObligatorio()) {
                return true;
            }
        }

        if (!diasLaboralesEmpleado.contains(diaLaborando)) {
            return true;
        }

        return false;
    }

    @Deprecated
    public static void generarAusencia(Empleado empleado) throws SGPException {
        AsistenciaDAO asistenciaDAO = new AsistenciaDAO();
        AsistenciaStatusDAO estatusAsistenciaDAO = new AsistenciaStatusDAO();

        Date hoy = DateTool.now();
        Date ayerInicio = DateTool.addDay(hoy, -1);
        DateTool.setTime(ayerInicio, 0, 0, 0, 0);

        Date ayerFin = DateTool.addDay(hoy, -1);
        DateTool.setTime(ayerFin, 23, 59, 59, 999);

        Optional<Asistencia> oAsistencia = null;
        Asistencia asistenciaAyer = null;
        Date diaAsistencia = null;
        AsistenciaStatus statusAusencia = null;
        String diaSemana = null;
        
        try {
        	if (empleado.getDatoEmpresarial() == null) {
				return;
			}

			
        	
        	if (  (empleado.getDatoEmpresarial().getFechaBaja() != null)
        		&& (empleado.getDatoEmpresarial().getFechaBaja().compareTo(LocalDate.now()) > 0) ) {
				return;
			}
        	
        	diaSemana = DateTool.getDiaSemana(ayerInicio);
        	
        	List<String> diasTrabajo = diasLaboralesPorSemana(empleado);
        	
        	if (diasTrabajo.isEmpty()) {
        		log.info("El empleado {} {} {} no tiene dias laborales asignados. Por favor contactar a RRHH.",
        				empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());
        		return;
        	}
        	
        	if ( diasTrabajo.contains(diaSemana) == false) {
        		log.info("El empleado {} {} {} tiene asignado su día de descanso: {}.",
        				empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido(),
        				diaSemana);
        		return;
        	}
        	
        	oAsistencia = asistenciaDAO.buscarPorEmpleadoFechaEntrada(empleado.getId(), ayerInicio, ayerFin);
    		
    		if (oAsistencia.isPresent()) {
    			log.info("El empleado {} {} {} asistio el dia {} ",
    					empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido(), ayerInicio);
    			return;
    		}
    		
    		log.info("El empleado " + empleado.getNombre() + " " + empleado.getPrimerApellido() + " " + empleado.getSegundoApellido() + " no tiene asistencia del dia " + ayerInicio);
			asistenciaAyer = new Asistencia();
			
			diaAsistencia = DateTool.now();
			diaAsistencia = DateTool.addDay(diaAsistencia, -1);
			
			DateTool.setTime(diaAsistencia, 0, 0, 0, 0);
			
			statusAusencia = estatusAsistenciaDAO.buscarPorCodigo("F");
			asistenciaAyer.setEmpleado(empleado);
			asistenciaAyer.setFechaEntrada(DateTool.toLocalDateTime(diaAsistencia));
			asistenciaAyer.setFechaSalida(DateTool.toLocalDateTime(diaAsistencia));
			asistenciaAyer.setStatus(statusAusencia);
			
			asistenciaDAO.guardar(asistenciaAyer);
        	
        } catch(SGPException ex) {
        	log.error("Error al momento de guardar la asistencia..." + ex);
            throw new SGPException("Hubo algun problema al momento de guardar la inasistencia");
        }
    }

    @Deprecated
    public static void generarDiaNoLaboral(Empleado empleado) throws SGPException {

        Date horaInicio = DateTool.getManianaDate();

        Date horaFin = DateTool.getManianaDate();
        
//        asignarHorarioDeEmpleadoARegistro(empleado, horaInicio, DateTool.toLocalDateTime(horaFin).with(empleado.getDatoEmpresarial().getHoraSalida()));

        AsistenciaDAO asistenciaDAO = new AsistenciaDAO();

        AsistenciaStatusDAO estatusAsistenciaDAO = new AsistenciaStatusDAO();

        AsistenciaStatus status = estatusAsistenciaDAO.buscarPorCodigo("D");

        Asistencia asistencia = crearAsistencia(empleado, status, DateTool.toLocalDateTime(horaInicio), DateTool.toLocalDateTime(horaFin));

        asistenciaDAO.guardar(asistencia);

        log.info("Día no laboral, generado exitosamente para el empleado: {} {} {}", empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());
    }

//    private static  void asignarHorarioDeEmpleadoARegistro(Empleado empleado, Date horaInicio, Date horaFin) {
//
//        if (empleado == null) {
//            log.error("El empleado no puede ser vacío. Se pasa al siguente empleado.");
//            return;
//        }
//
//        Date horaEntrada = empleado.getDatoEmpresarial().getHoraEntrada();
//
//        if (horaEntrada == null) {
//            log.warn("El empleado {} {} {} no tiene una hora de entrada asignada, favor de actualizar. Se le asigna una por defecto.", empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());
//            DateTool.setTime(horaInicio, 7, 0, 0, 0);
//        } else {
//            DateTool.setTime(horaInicio, DateTool.getHora(horaEntrada), 0, 0);
//        }
//
//        Date horaSalida = empleado.getDatoEmpresarial().getHoraSalida();
//
//        if (horaSalida == null) {
//            log.warn("El empleado {} {} {} no tiene una hora de salida asignada, favor de actualizar. Se le asigna una por defecto.", empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());
//            DateTool.setTime(horaFin, 16, 0, 0, 0);
//        } else {
//            DateTool.setTime(horaFin, DateTool.getHora(horaSalida), 0, 0);
//        }
//        
//    }

    @Deprecated
    public static void generarDiaDescanso(Empleado empleado) throws SGPException {

        if (empleado == null) {
            log.error("El empleado no puede ser vacío. Se pasa al siguente empleado.");
            return;
        }

        List<String> diasTrabajo = diasLaboralesPorSemana(empleado);

        if (diasTrabajo == null || diasTrabajo.size() == 0) {
            log.warn("El empleado {} {} {} no tiene dias laborales asignados. Por favor contactar a RRHH.",
        				empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());
        	return;
        } 

        if (diasTrabajo.size() == 7) {
            log.warn("El empleado {} {} {} trabaja toda la semana.", empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());
            return;
        }

        Date maniana = DateTool.getManianaDate();

        List<String> diasDescanso = getDiasDescansoPorEmpleado(diasTrabajo);

        String nombreDiaManiana = DateTool.getDiaSemana(maniana);

        String diaManiana = nombreDiaManiana.substring(0, 1);

        diaManiana = diaManiana.toUpperCase();

        if (!diasDescanso.contains(diaManiana)) {
            log.info("El empleado {} {} {} no descansa el día de mañana, por lo tanto no se genera su registro.", empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());
            return;
        }

        AsistenciaDAO asistenciaDAO = new AsistenciaDAO();

        AsistenciaStatusDAO estatusAsistenciaDAO = new AsistenciaStatusDAO();

        Date horaInicio = DateTool.getManianaDate();
        
        Date horaFin = DateTool.getManianaDate();

//        asignarHorarioDeEmpleadoARegistro(empleado, horaInicio, horaFin);

        AsistenciaStatus estatusAsistencia = estatusAsistenciaDAO.buscarPorCodigo("D");

        Asistencia asistencia = crearAsistencia(empleado, estatusAsistencia, DateTool.toLocalDateTime(horaInicio).with(empleado.getDatoEmpresarial().getHoraEntrada()), DateTool.toLocalDateTime(horaFin).with(empleado.getDatoEmpresarial().getHoraSalida()));
        
        asistenciaDAO.guardar(asistencia);

        log.info("Día de descanso generado exitosamente para el empleado: {} {} {}", empleado.getNombre(), empleado.getPrimerApellido(), empleado.getSegundoApellido());

    }

    @Deprecated
    private static Asistencia crearAsistencia(Empleado empleado, AsistenciaStatus estatusAsistencia, LocalDateTime horaIncio, LocalDateTime horaFin) throws SGPException {

        Asistencia asistencia = new Asistencia();

        asistencia.setEmpleado(empleado);
        asistencia.setStatus(estatusAsistencia);
        asistencia.setFechaEntrada(horaIncio);
        asistencia.setFechaSalida(horaFin);

        return  asistencia;
    }

    @Deprecated
    private static List<String> getDiasDescansoPorEmpleado(List<String> diasLoborables) {

        List<String> diasDescanso = new ArrayList<>();

        for (int i = 0; i < DateTool.getDiasSemana().size() ; i++) {

            if (!diasLoborables.contains(DateTool.getDiasSemana().get(i))) {
                diasDescanso.add(DateTool.getDiasSemana().get(i));
            }
        }
        return diasDescanso;
    }

}


