package com.example.crm_altair.entities;

import jakarta.persistence.*;


@Entity
@Table(name = "familias", schema = "patata", uniqueConstraints = {
        @UniqueConstraint(name = "uk_alumnos_dniAlumno", columnNames = "dniAlumno"),
        @UniqueConstraint(name = "uk_alumnos_numeroSS", columnNames = "numeroSS")} )	

public class AlumnoDto {
	
	//Atributos
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAlumno", nullable = false)
    private Long idAlumno;

	@Column(name = "nombreAlumno", nullable = false, length = 45)
    private String nombre;

    @Column(name = "apellidosAlumno", nullable = false, length = 100)
    private String apellidos;

    @Column(name = "dniAlumno", nullable = false, length = 9)
    private String dni;

    @Column(name = "numeroSS", length = 15)
    private String numeroSS;

    @Column(name = "emailPersonal", length = 100)
    private String emailPersonal;

    @Column(name = "telefonoPersonal", length = 15)
    private String telefonoPersonal;

    @Column(name = "emailCentro", length = 100)
    private String emailCentro;
    
    @Column(name = "cargo", length = 100)
    private String cargo;
    
    @Column(name = "descripcionPerfilProfesional", length = 255)
    private String descripcion;
	
	
	
	//Constructores
	
	public AlumnoDto() {}
	
	public AlumnoDto(Long idAlumno, String nombre, String apellidos, String dni, String numeroSS, String emailPersonal,
			String telefonoPersonal, String emailCentro, String cargo, String descripcion) {
		super();
		this.idAlumno = idAlumno;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.dni = dni;
		this.numeroSS = numeroSS;
		this.emailPersonal = emailPersonal;
		this.telefonoPersonal = telefonoPersonal;
		this.emailCentro = emailCentro;
		this.cargo = cargo;
		this.descripcion = descripcion;
	}


	
	
	//Getters and setters
	
	public Long getIdAlumno() {
		return idAlumno;
	}



	public void setIdAlumno(Long idAlumno) {
		this.idAlumno = idAlumno;
	}



	public String getNombre() {
		return nombre;
	}



	public void setNombre(String nombre) {
		this.nombre = nombre;
	}



	public String getApellidos() {
		return apellidos;
	}



	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}



	public String getDni() {
		return dni;
	}



	public void setDni(String dni) {
		this.dni = dni;
	}



	public String getNumeroSS() {
		return numeroSS;
	}



	public void setNumeroSS(String numeroSS) {
		this.numeroSS = numeroSS;
	}



	public String getEmailPersonal() {
		return emailPersonal;
	}



	public void setEmailPersonal(String emailPersonal) {
		this.emailPersonal = emailPersonal;
	}



	public String getTelefonoPersonal() {
		return telefonoPersonal;
	}



	public void setTelefonoPersonal(String telefonoPersonal) {
		this.telefonoPersonal = telefonoPersonal;
	}



	public String getEmailCentro() {
		return emailCentro;
	}



	public void setEmailCentro(String emailCentro) {
		this.emailCentro = emailCentro;
	}



	public String getCargo() {
		return cargo;
	}



	public void setCargo(String cargo) {
		this.cargo = cargo;
	}



	public String getDescripcion() {
		return descripcion;
	}



	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	
}
