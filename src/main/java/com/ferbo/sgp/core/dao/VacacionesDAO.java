package com.ferbo.sgp.core.dao;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import com.ferbo.sgp.core.model.Empleado;
import com.ferbo.sgp.core.model.Vacaciones;

public class VacacionesDAO extends BaseDAO<Vacaciones, Integer>{

	private VacacionesDAO(Class<Vacaciones> modelClass) {
		super(modelClass);
	}
	
	public VacacionesDAO() {
		super(Vacaciones.class);
	}
	
	public List<Vacaciones> buscar(Empleado empleado) {
		EntityManager em = null;
		List<Vacaciones> modelList;
		
		try {
			em = this.getEntityManager();
			modelList = em
					.createQuery("SELECT v FROM Vacaciones v WHERE v.empleado = :empleado ORDER BY v.fechainicio, v.fechafin", Vacaciones.class)
					.setParameter("empleado", empleado)
					.getResultList();
			
		} catch(Exception ex) {
			modelList = new ArrayList<Vacaciones>();
		} finally {
			this.close(em);
		}
		
		return modelList;
	}

}
