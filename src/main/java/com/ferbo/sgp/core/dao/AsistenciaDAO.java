package com.ferbo.sgp.core.dao;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ferbo.sgp.core.model.Asistencia;
import com.ferbo.sgp.core.model.Empleado;

public class AsistenciaDAO extends BaseDAO<Asistencia, Integer> {

	private static Logger log = LogManager.getLogger(AsistenciaDAO.class);

	public AsistenciaDAO(Class<Asistencia> modelClass) {
		super(modelClass);
	}

	public AsistenciaDAO() {
		super(Asistencia.class);
	}
	
	public Optional<Asistencia> buscar(Empleado empleado, LocalDate fecha) {
		Asistencia model = null;
		EntityManager em = null;
		
		try {
			em = this.getEntityManager();
			model = em.createQuery("SELECT a FROM Asistencia a WHERE a.empleado = :empleado AND a.fecha = :fecha", this.modelClass)
					.setParameter("empleado", empleado)
					.setParameter("fecha", fecha)
					.getSingleResult()
					;
			
			return Optional.of(model);
		} catch(NoResultException ex) {
			return Optional.empty();
		} finally {
			this.close(em);
		}
	}

	public Optional<Asistencia> buscarPorEmpleadoFechaEntrada(Integer idEmpleado, Date fechaEntradaInicio,
			Date fechaEntradaFin) {
		Asistencia model = null;
		EntityManager em = null;
		
		try {
			em = this.getEntityManager();
			model = em.createNamedQuery("Asistencia.findByIdEmpleadoAndFecha", Asistencia.class)
					.setParameter("idEmpleado", idEmpleado)
					.setParameter("fechaEntradaInicio", fechaEntradaInicio)
					.setParameter("fechaEntradaFin", fechaEntradaFin)
					.getSingleResult();
			log.debug("IdEmpleado: {}", model.getEmpleado().getId());
			log.debug("Estatus: {}", model.getStatus().getId());
		} catch (NoResultException ex) {
			log.warn("No se encontró registro de asistencia para idEmpleado {}", idEmpleado);
		} catch (Exception ex) {
			model = null;
			log.error("Problema para obtener el listado de registros de asistencia del empleado por fecha de entrada...",ex);
		} finally {
			close(em);
		}

		return Optional.ofNullable(model);
	}
        
    public List<Asistencia> buscarPorFaltasDeAyer(Date inicio, Date fin, String codigo)
    {
        List<Asistencia> listModel = null;
        EntityManager em = null;
        
        try {
            em = this.getEntityManager();
            listModel = em.createNamedQuery("Asistencia.findByFaltasDeAyer", Asistencia.class)
                .setParameter("inicio", inicio)
                .setParameter("fin", fin)
                .setParameter("codigo", codigo)
                .getResultList();
        }catch (NoResultException ex) {
            log.warn("No se encontró registros de faltas de ayer");
        } catch (Exception ex) {
            listModel = null;
            log.error("Problema para obtener el listado de faltas de asistencia de ayer");
        } finally {
            close(em);
        }
        
        return listModel;
    }

}
