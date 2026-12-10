
package com.ferbo.sgp.core.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "det_vacaciones")
public class Vacaciones implements Serializable {
    
    private static final long serialVersionUID = -1814121746856810590L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "id_vacaciones")
    private Integer id;
    
    @Column(name = "fh_inicio")
    private LocalDate fechaInicio;
    
    @Column(name = "fh_fin")
    private LocalDate fechaFin;
    
    @Column(name = "nu_dias_totales")
    private Integer diasTotales;
    
    @Column(name = "nu_dias_tomados")
    private Integer diasTomados;
    
    @Column(name = "st_prima_pagada")
    private Boolean primaPagada;
    
    @Column(name = "st_dias_pend_pagados")
    private Boolean diasPendientesPagados;
    
    @Column(name = "nu_dias_pagados")
    private Integer diasPagados;
    
    @ManyToOne(optional = false)
    @JoinColumn(name = "id_empleado", referencedColumnName = "id_empleado")
    private Empleado empleado;
    
    @Override
    public String toString() {
        return "Vacaciones{" + "idVacaciones=" + id + ", fechainicio=" + fechaInicio + ", fechafin=" + fechaFin + ", diastotales=" + diasTotales + ", diastomados=" + diasTomados + ", primapagada=" + primaPagada + ", diaspendientespagados=" + diasPendientesPagados + '}';
    }

    @Override
    public int hashCode() {
    	if(this.id == null)
    		return System.identityHashCode(this);
        return Objects.hashCode(this.id);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Vacaciones other = (Vacaciones) obj;
        return Objects.equals(this.id, other.id);
    }

    public Vacaciones() {
    }

    public Vacaciones(Integer id) {
        this.id = id;
    }

    public Vacaciones(Integer idVacaciones, LocalDate fechaInicio, LocalDate fechaFin, Integer diasTotales, Integer diasTomados, Boolean primaPagada, Boolean diasPendientesPagados) {
        this.id = idVacaciones;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.diasTotales = diasTotales;
        this.diasTomados = diasTomados;
        this.primaPagada = primaPagada;
        this.diasPendientesPagados = diasPendientesPagados;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Integer getDiasTotales() {
        return diasTotales;
    }

    public void setDiasTotales(Integer diasTotales) {
        this.diasTotales = diasTotales;
    }

    public Integer getDiasTomados() {
        return diasTomados;
    }

    public void setDiasTomados(Integer diasTomados) {
        this.diasTomados = diasTomados;
    }

    public Boolean getPrimaPagada() {
        return primaPagada;
    }

    public void setPrimapagada(Boolean primaPagada) {
        this.primaPagada = primaPagada;
    }

    public Boolean getDiasPendientesPagados() {
        return diasPendientesPagados;
    }

    public void setDiasPendientesPagados(Boolean diasPendientesPagados) {
        this.diasPendientesPagados = diasPendientesPagados;
    }

    public Integer getDiasPagados() {
        return diasPagados;
    }

    public void setDiasPagados(Integer diasPagados) {
        this.diasPagados = diasPagados;
    } 

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
}
