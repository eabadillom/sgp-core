package com.ferbo.sgp.core.dao;

import javax.persistence.EntityManager;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.ferbo.sgp.core.model.AsistenciaStatus;
import com.ferbo.sgp.tools.exceptions.SGPException;

public class AsistenciaStatusDAO extends BaseDAO<AsistenciaStatus, Integer> {

    private static Logger log = LogManager.getLogger(AsistenciaStatusDAO.class);

    public AsistenciaStatusDAO(Class<AsistenciaStatus> modelClass) {
        super(modelClass);
    }

    public AsistenciaStatusDAO() {
        super(AsistenciaStatus.class);
    }

    public AsistenciaStatus buscarPorCodigo(String codigo) throws SGPException {
        AsistenciaStatus model = null;
        EntityManager em = null;

        try {
            em = this.getEntityManager();
            model = em.createQuery("SELECT s FROM AsistenciaStatus s WHERE s.clave = :codigo", this.modelClass)
                    .setParameter("codigo", codigo)
                    .getSingleResult();
        } catch (Exception ex) {
            log.error("Problema para obtener el estatus de registro", ex);
            throw new SGPException("No se encontro el codigo de estatus introducido");
        } finally {
            this.close(em);
        }

        return model;
    }
}
