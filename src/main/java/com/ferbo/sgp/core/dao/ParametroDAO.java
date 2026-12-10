package com.ferbo.sgp.core.dao;

import java.util.Optional;

import javax.persistence.EntityManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ferbo.sgp.core.model.Parametro;

public class ParametroDAO extends BaseDAO<Parametro, Integer> {
	
	private static Logger log = LogManager.getLogger(ParametroDAO.class);

	private ParametroDAO(Class<Parametro> modelClass) {
		super(modelClass);
	}
	
	public ParametroDAO() {
		super(Parametro.class);
	}
	
	public Optional<Parametro> buscarPorClave(String clave) {
		Parametro model = null;
		EntityManager em = null;
		try {
			em = this.getEntityManager();
			model = em.createNamedQuery("Parametro.buscarPorClave", modelClass)
					.setParameter("clave", clave)
					.getSingleResult()
					;
			
			return Optional.of(model);
		} catch(Exception ex) {
			log.warn("Problema para obtener el parametro: {}", clave);
			return Optional.empty();
		} finally {
			close(em);
		}
	}

}
