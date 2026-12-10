package com.ferbo.sgp.core.business;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

import com.ferbo.sgp.core.dao.DiaNoLaboralDAO;
import com.ferbo.sgp.core.model.DiaNoLaboral;
import com.ferbo.sgp.tools.time.DateTool;


/**Esta clase contiene diferntes métodos para el cálculo de los días no laborales que
 * se utilizan en sgp-cron.
 * 
 * @deprecated Desde la versión 1.0.0 de {@code sgp-core} Esta clase contiene lógica
 *             de negocio que no pertenece al núcleo de datos. Por favor, mueva esta
 *             implementación a la capa de servicio del repositorio que la consume,
 *             utilizando únicamente los modelos y DAOs base de {@code sgp-core}.
 *             Será eliminada en futuras versiones mayores.
 */
@Deprecated
public class DiaNoLaboralBL {

    @Deprecated
	public static List<DiaNoLaboral> diasDecansoAnioVigente(String pais) {

        DiaNoLaboralDAO diaNoLaboralDAO = new DiaNoLaboralDAO();

        Date fechaInicio = DateTool.now();
        DateTool.setDia(fechaInicio, 1);
        DateTool.setMes(fechaInicio, 1);
        Date fechaFin = DateTool.addYear(fechaInicio, 1);

        List<DiaNoLaboral> diasNoLaborables = diaNoLaboralDAO.buscarPorPeriodo(pais, fechaInicio, fechaFin);

        return diasNoLaborables;

    }

    @Deprecated
    public static Boolean esDiaFestivo(LocalDate fecha, String pais) {

        Boolean respuesta = false;
        
        List<DiaNoLaboral> diasNoLaborables = diasDecansoAnioVigente(pais);
        
         for(DiaNoLaboral diaNoLaboral : diasNoLaborables){
             if(diaNoLaboral.getFecha().compareTo(fecha) == 0 && diaNoLaboral.getObligatorio()){
                 respuesta = true;
                 break;
             }
         }
         return respuesta;
    }

    @Deprecated
    public static Boolean esDiaNoLaboral(LocalDate fecha, String pais) {

         Boolean respuesta = false;
        
        List<DiaNoLaboral> diasNoLaborables = diasDecansoAnioVigente(pais);
        
         for(DiaNoLaboral diaNoLaboral : diasNoLaborables){
             if(diaNoLaboral.getFecha().compareTo(fecha) == 0){
                 respuesta = true;
                 break;
             }
         }
         return respuesta;

    }

}
