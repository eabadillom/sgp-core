package com.ferbo.sgp.core.dao;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ferbo.sgp.core.model.DiaNoLaboral;
import com.ferbo.sgp.core.model.Pais;
import com.ferbo.sgp.tools.exceptions.SGPException;

public class DiaNoLaboralDAO extends BaseDAO<DiaNoLaboral, Integer> {
	
	private static Logger log = LogManager.getLogger(DiaNoLaboralDAO.class);

	private DiaNoLaboralDAO(Class<DiaNoLaboral> modelClass) {
		super(modelClass);
	}
	
	public DiaNoLaboralDAO() {
		super(DiaNoLaboral.class);
	}
	
	public List<DiaNoLaboral> buscarPorPeriodo(String clavePais, Date fechaInicio, Date fechaFin) {
		List<DiaNoLaboral> list = null;
		EntityManager em = null;
		
		try {
			em = this.getEntityManager();
			list = em.createNamedQuery("DiaNoLaboral.buscaPorPeriodo", DiaNoLaboral.class)
					.setParameter("clavePais", clavePais)
					.setParameter("fechaInicio", fechaInicio)
					.setParameter("fechaFin", fechaFin)
					.getResultList()
					;
			
			for(DiaNoLaboral d : list) {
				log.trace("Pais: {}, Dia No Laboral: {}", d.getPais().getId(), d.getDescripcion());
			}
			
		} catch(Exception ex) {
			log.error("Problema para obtener la lista de dias no laborales del periodo " + fechaInicio +" al " + fechaFin, ex);
		} finally {
			this.close(em);
		}
		
		return list;
	}
	
	public Optional<DiaNoLaboral> buscar(Pais pais, LocalDate fecha)
	throws SGPException {
		Optional<DiaNoLaboral> optional;
		DiaNoLaboral model;
		EntityManager em = null;
		
		try {
			em = this.getEntityManager();
			
			model = em.createQuery("SELECT d FROM DiaNoLaboral d where d.pais = :pais AND d.fecha = :fecha", this.modelClass)
					.setParameter("pais", pais)
					.setParameter("fecha", fecha)
					.getSingleResult()
					;
			
			optional = Optional.of(model);
		} catch(NoResultException ex){
			optional = Optional.empty();
		} catch(Exception ex) {
			log.warn("Problema para obtener la fecha del catálogo de días no laborales.", ex.getMessage());
			throw new SGPException("Ocurrió un problema con la búsqueda de los días no laborales...", ex);
		} finally {
			this.close(em);
		}
		
		return optional;
	}
    
}
