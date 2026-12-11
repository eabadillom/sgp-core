package com.ferbo.sgp.core.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
@Table(name = "det_empleado")
@NamedQuery(name = "Empleado.buscarActivos", query = "SELECT e FROM Empleado e WHERE e.datoEmpresarial.fechaBaja IS NULL OR :fecha <= e.datoEmpresarial.fechaBaja")
public class Empleado implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Basic(optional = false)
	@Column(name = "id_empleado")
	private Integer id;

	@Basic(optional = false)
	@NotNull
	@Size(min = 1, max = 10)
	@Column(name = "num_empleado")
	private String numero;

	@Basic(optional = false)
	@NotNull
	@Size(min = 1, max = 45)
	@Column(name = "nombre")
	private String nombre;

	@Basic(optional = false)
	@NotNull
	@Size(min = 1, max = 45)
	@Column(name = "primer_ap")
	private String primerApellido;

	@Size(max = 45)
	@Column(name = "segundo_ap")
	private String segundoApellido;

	@Basic(optional = false)
	@NotNull
	@Column(name = "fecha_nacimiento")
	private LocalDate fechaNacimiento;

	@Basic(optional = false)
	@NotNull
	@Column(name = "fecha_registro")
	private LocalDateTime fechaRegistro;

	@Column(name = "fecha_modificacion")
	private LocalDateTime fechaModificacion;

	@Size(max = 18)
	@Column(name = "curp")
	private String curp;

	@Size(max = 45)
	@Column(name = "correo")
	private String correo;

	@Basic(optional = false)
	@NotNull
	@Column(name = "activo")
	private short activo;

	@OneToOne(cascade = { CascadeType.ALL })
	@JoinColumn(name = "id_empleado_empresa")
	private DatoEmpresarial datoEmpresarial;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "empleado")
	private List<Asistencia> asistencias;

	@OneToMany(mappedBy = "empleado", cascade = { CascadeType.PERSIST, CascadeType.MERGE }, orphanRemoval = true)
	private List<Vacaciones> vacaciones;

	public Empleado() {
	}

	public Empleado(Integer id) {
		this.id = id;
	}

	public Empleado(Integer id, String numero, String nombre, String primerApellido, String segundoApellido,
			LocalDate fechaNacimiento, LocalDateTime fechaRegistro, LocalDateTime fechaModificacion, String curp,
			String correo, short activo, BigDecimal sueldoDiario) {
		this.id = id;
		this.numero = numero;
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.segundoApellido = segundoApellido;
		this.fechaNacimiento = fechaNacimiento;
		this.fechaRegistro = fechaRegistro;
		this.fechaModificacion = fechaModificacion;
		this.curp = curp;
		this.correo = correo;
		this.activo = activo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPrimerApellido() {
		return primerApellido;
	}

	public void setPrimerApellido(String primerApellido) {
		this.primerApellido = primerApellido;
	}

	public String getSegundoApellido() {
		return segundoApellido;
	}

	public void setSegundoApellido(String segundoApellido) {
		this.segundoApellido = segundoApellido;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public LocalDateTime getFechaRegistro() {
		return fechaRegistro;
	}

	public void setFechaRegistro(LocalDateTime fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}

	public LocalDateTime getFechaModificacion() {
		return fechaModificacion;
	}

	public void setFechaModificacion(LocalDateTime fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public String getCurp() {
		return curp;
	}

	public void setCurp(String curp) {
		this.curp = curp;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public short getActivo() {
		return activo;
	}

	public void setActivo(short activo) {
		this.activo = activo;
	}

	public DatoEmpresarial getDatoEmpresarial() {
		return datoEmpresarial;
	}

	public void setDatoEmpresarial(DatoEmpresarial datoEmpresarial) {
		this.datoEmpresarial = datoEmpresarial;
	}

	public List<Vacaciones> getVacaciones() {
		return vacaciones;
	}

	public void setVacaciones(List<Vacaciones> vacaciones) {
		this.vacaciones = vacaciones;
	}

	@Override
	public int hashCode() {
		if (this.id == null)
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
		final Empleado other = (Empleado) obj;
		return Objects.equals(this.id, other.id);
	}

	@Override
	public String toString() {
		return "Empleado{" + "id=" + id + ", nombre=" + nombre + ", primerApellido=" + primerApellido
				+ ", segundoApellido=" + segundoApellido + '}';
	}

	public List<Asistencia> getAsistencias() {
		return asistencias;
	}

	public void setAsistencias(List<Asistencia> asistencias) {
		this.asistencias = asistencias;
	}
}
