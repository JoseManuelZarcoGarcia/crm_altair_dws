package com.example.crm_altair.entities;

import java.time.LocalDate;

import jakarta.persistence.*;


@Entity
@Table(name = "familias", schema = "patata", uniqueConstraints = {@UniqueConstraint( name ="",columnNames ="" )} )	

public class ExperienciaDto {
	
	//Atributos
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idExperiencia", nullable = false)
    private Long idExperiencia;
	
	@Column(name = "puesto", nullable = false, length = 100)
    private String puesto;
    
    @Column(name = "empresa", nullable = false, length = 100)
    private String empresa;
    
    @Column(name = "ciudad", nullable = false, length = 45)
    private String ciudad;
    
	@Column(name = "fechaInicio", nullable = false)
	private LocalDate fechaInicio;
	
	@Column(name = "fechaFin")
	private LocalDate fechaFin;
    
    @Column(name = "esExpActual")
    private boolean esActual;
    
    @Column(name = "descripcionExperiencia", length = 255)
    private String descripcion;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAlumno", foreignKey = @ForeignKey(name = "fk_experiencias_alumno"))
    private AlumnoDto alumno;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idProfesor", foreignKey = @ForeignKey(name = "fk_experiencias_profesor"))
    private ProfesorDto profesor;
    
    
  //Constructores
    
    public ExperienciaDto() {}
    
    public ExperienciaDto(Long idExperiencia, String puesto, String empresa, String ciudad, LocalDate fechaInicio,
			LocalDate fechaFin, boolean esActual, String descripcion, AlumnoDto alumno, ProfesorDto profesor) {
		super();
		this.idExperiencia = idExperiencia;
		this.puesto = puesto;
		this.empresa = empresa;
		this.ciudad = ciudad;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.esActual = esActual;
		this.descripcion = descripcion;
		this.alumno = alumno;
		this.profesor = profesor;
	}
    
    
  //Getters and setters

	public Long getIdExperiencia() {
		return idExperiencia;
	}

	public void setIdExperiencia(Long idExperiencia) {
		this.idExperiencia = idExperiencia;
	}

	public String getPuesto() {
		return puesto;
	}

	public void setPuesto(String puesto) {
		this.puesto = puesto;
	}

	public String getEmpresa() {
		return empresa;
	}

	public void setEmpresa(String empresa) {
		this.empresa = empresa;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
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

	public boolean isEsActual() {
		return esActual;
	}

	public void setEsActual(boolean esActual) {
		this.esActual = esActual;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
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
