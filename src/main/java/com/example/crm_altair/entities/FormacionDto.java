package com.example.crm_altair.entities;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
@Table(name = "familias", schema = "patata", uniqueConstraints = {@UniqueConstraint( name ="",columnNames ="" )} )	

public class FormacionDto {
	

	//Atributos
	
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "idFormacion", nullable = false)
	    private Long idFormacion;
	    
		@Column(name = "nombreCentro", nullable = false, length = 100)
	    private String nombreCentro;
	    
	    @Column(name = "ciudad", nullable = false, length = 45)
	    private String ciudad;
	    
	    @Column(name = "titulacion", nullable = false, length = 100)
	    private String titulacion;
	    
		@Column(name = "fechaInicio", nullable = false)
		private LocalDate fechaInicio;
		
		@Column(name = "fechaFin")
		private LocalDate fechaFin;
	    
	    @Column(name = "estaEnCurso")
	    private boolean estaEnCurso;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "idAlumno", foreignKey = @ForeignKey(name = "fk_formaciones_alumno"))
	    private AlumnoDto alumno;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "idProfesor", foreignKey = @ForeignKey(name = "fk_formaciones_profesor"))
	    private ProfesorDto profesor;
	
	//Constructores
	    
	public FormacionDto(){}
	
	public FormacionDto(Long idFormacion, String nombreCentro, String ciudad, String titulacion, LocalDate fechaInicio,
			LocalDate fechaFin, boolean estaEnCurso, AlumnoDto alumno, ProfesorDto profesor) {
		super();
		this.idFormacion = idFormacion;
		this.nombreCentro = nombreCentro;
		this.ciudad = ciudad;
		this.titulacion = titulacion;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.estaEnCurso = estaEnCurso;
		this.alumno = alumno;
		this.profesor = profesor;
	}
	
	
	//Getters and setters
	
	public Long getIdFormacion() {
		return idFormacion;
	}

	public void setIdFormacion(Long idFormacion) {
		this.idFormacion = idFormacion;
	}

	public String getNombreCentro() {
		return nombreCentro;
	}

	public void setNombreCentro(String nombreCentro) {
		this.nombreCentro = nombreCentro;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getTitulacion() {
		return titulacion;
	}

	public void setTitulacion(String titulacion) {
		this.titulacion = titulacion;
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

	public boolean isEstaEnCurso() {
		return estaEnCurso;
	}

	public void setEstaEnCurso(boolean estaEnCurso) {
		this.estaEnCurso = estaEnCurso;
	}

	public AlumnoDto getAlumno() {
		return alumno;
	}

	public void setAlumno(AlumnoDto alumno) {
		this.alumno = alumno;
	}

	public ProfesorDto getProfesor() {
		return profesor;
	}

	public void setProfesor(ProfesorDto profesor) {
		this.profesor = profesor;
	}
}
