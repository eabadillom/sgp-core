
package com.ferbo.sgp.core.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "det_registro")
@NamedQuery(name = "Asistencia.findByIdEmpleadoAndFecha", query = "SELECT a FROM Asistencia a WHERE a.empleado.id = :idEmpleado AND (a.fechaEntrada BETWEEN :fechaEntradaInicio AND :fechaEntradaFin)")
@NamedQuery(name = "Asistencia.findByFaltasDeAyer", query = "SELECT a FROM Asistencia a WHERE (a.fechaEntrada BETWEEN :inicio AND :fin) AND a.status.clave = :codigo")
public class Asistencia implements Serializable{
    
    private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_registro")
    private Integer id;
    
  //Se agrega la columna que debe contener la fecha en que se registra la asistencia o incidencia.
    @Column(name = "fh_registro")
    @Basic(optional = true)
    private LocalDate fecha;
    
    @Column(name = "fecha_entrada")
    private LocalDateTime fechaEntrada;
    
    @Column(name = "fecha_salida")
    private LocalDateTime fechaSalida;
    
  //Conforme a la reforma sobre la LFT de mayo de 2026, se agrega el registro de horas de comida.
    @Column(name = "hm_comida_ini")
    private LocalTime comidaInicio;
    
    //Conforme a la reforma sobre la LFT de mayo de 2026, se agrega el registro de horas de comida.
    @Column(name = "hm_comida_fin")
    private LocalTime comidaFin;
    
    @JoinColumn(name = "id_estatus", referencedColumnName = "id_estatus")
    @ManyToOne
    private AsistenciaStatus status;
    
    @JoinColumn(name = "id_empleado", referencedColumnName = "id_empleado")
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Empleado empleado;

    @OneToOne(mappedBy = "registro", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private RegistroVacaciones registroVacaciones;
    
    public Asistencia() {
    }

    public Asistencia(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

    public LocalDateTime getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDateTime fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public AsistenciaStatus getStatus() {
        return status;
    }

    public void setStatus(AsistenciaStatus status) {
        this.status = status;
    }
    
    public LocalTime getComidaInicio() {
		return comidaInicio;
	}

	public void setComidaInicio(LocalTime comidaInicio) {
		this.comidaInicio = comidaInicio;
	}

	public LocalTime getComidaFin() {
		return comidaFin;
	}

	public void setComidaFin(LocalTime comidaFin) {
		this.comidaFin = comidaFin;
	}

	public RegistroVacaciones getRegistroVacaciones() {
		return registroVacaciones;
	}

	public void setRegistroVacaciones(RegistroVacaciones registroVacaciones) {
		this.registroVacaciones = registroVacaciones;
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
        final Asistencia other = (Asistencia) obj;
        return Objects.equals(this.id, other.id);
    }

    @Override
    public String toString() {
        return "Asistencia{" + "id=" + id + ", fecha=" + fecha + ", fechaEntrada=" + fechaEntrada + ", fechaSalida=" + fechaSalida + '}';
    }
}
