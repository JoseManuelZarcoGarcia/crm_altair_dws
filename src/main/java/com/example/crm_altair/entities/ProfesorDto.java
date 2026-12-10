package com.example.crm_altair.entities;

import jakarta.persistence.*;


@Entity
@Table(name = "familias", schema = "patata", uniqueConstraints = {@UniqueConstraint( name ="",columnNames ="" )} )	

public class ProfesorDto {
	
	//Atributos
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProfesor", nullable = false)
    private Long idProfesor;
	
	@Column(name = "nombreProfesor", nullable = false, length = 45)
    private String nombre;
    
    @Column(name = "apellidosProfesor", nullable = false, length = 45)
    private String apellidos;
    
    @Column(name = "dniProfesor", nullable = false, length = 9)
    private String dni;
    
    @Column(name = "emailCentro", length = 100)
    private String email_centro;
    
    @Column(name = "emailPersonal", length = 100)
    private String email_personal;
    
    @Column(name = "telefonoPersonal", length = 15)
    private String telefono_personal;
    
    @Column(name = "cargo", length = 100)
    private String cargo;
    
    @Column(name = "descripcionPerfilProfesional", length = 255)
    private String descripcion;
	
	
	
	//Constructores
	
	public ProfesorDto() {}
	
	public ProfesorDto(Long idProfesor, String nombre, String apellidos, String dni, String email_centro,
			String email_personal, String telefono_personal, String cargo, String descripcion) {
		super();
		this.idProfesor = idProfesor;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.dni = dni;
		this.email_centro = email_centro;
		this.email_personal = email_personal;
		this.telefono_personal = telefono_personal;
		this.cargo = cargo;
		this.descripcion = descripcion;
	}
	
	
	//Getters and setters
	
	public Long getIdProfesor() {
		return idProfesor;
	}



	public void setIdProfesor(Long idProfesor) {
		this.idProfesor = idProfesor;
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



	public String getEmail_centro() {
		return email_centro;
	}



	public void setEmail_centro(String email_centro) {
		this.email_centro = email_centro;
	}



	public String getEmail_personal() {
		return email_personal;
	}



	public void setEmail_personal(String email_personal) {
		this.email_personal = email_personal;
	}



	public String getTelefono_personal() {
		return telefono_personal;
	}



	public void setTelefono_personal(String telefono_personal) {
		this.telefono_personal = telefono_personal;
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
