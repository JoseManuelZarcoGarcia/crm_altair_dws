package com.example.crm_altair.entities;

import jakarta.persistence.*;


@Entity
@Table(name = "familias", schema = "patata", uniqueConstraints = {@UniqueConstraint( name ="",columnNames ="" )} )	

public class AptitudDto {
	
	//Atributos

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAptitud", nullable = false)
    private Long idAptitud;

	@Column(name = "descripcion", nullable = false, length = 100)
    private String descripcion;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAlumno", foreignKey = @ForeignKey(name = "fk_aptitudes_alumno"))
    private AlumnoDto alumno;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idProfesor", foreignKey = @ForeignKey(name = "fk_aptitudes_profesor"))
    private ProfesorDto profesor;
    
    
    //Constructores
    
    public AptitudDto() {}
    
    public AptitudDto(Long idAptitud, String descripcion, AlumnoDto alumno, ProfesorDto profesor) {
		super();
		this.idAptitud = idAptitud;
		this.descripcion = descripcion;
		this.alumno = alumno;
		this.profesor = profesor;
	}
    
    
  //Getters and setters

	public Long getIdAptitud() {
		return idAptitud;
	}

	public void setIdAptitud(Long idAptitud) {
		this.idAptitud = idAptitud;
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