package com.example.crm_altair.entities;

import jakarta.persistence.*;

public class IdiomaDto {
	
		
		//Atributos
		
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "idIdioma", nullable = false)
	    private Long idIdioma;

		@Column(name = "nombreIdioma", nullable = false, length = 45)
	    private String nombre;

	    @Column(name = "nivel", nullable = false, length = 5)
	    private String nivel;

	    @Column(name = "institucionExpide")
	    private String institucionExpide;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "idAlumno", foreignKey = @ForeignKey(name = "fk_idiomas_alumno"))
	    private AlumnoDto alumno;
	    
	    @ManyToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "idProfesor", foreignKey = @ForeignKey(name = "fk_idiomas_profesor"))
	    private ProfesorDto profesor;
	    
	    
	    //Constructores
	    
	    public IdiomaDto() {}
	    
	    public IdiomaDto(Long idIdioma, String nombre, String nivel, String institucionExpide, AlumnoDto alumno,
				ProfesorDto profesor) {
			super();
			this.idIdioma = idIdioma;
			this.nombre = nombre;
			this.nivel = nivel;
			this.institucionExpide = institucionExpide;
			this.alumno = alumno;
			this.profesor = profesor;
		}
	    
	    
	  //Getters and setters

	    public Long getIdIdioma() {
			return idIdioma;
		}

		public void setIdIdioma(Long idIdioma) {
			this.idIdioma = idIdioma;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getNivel() {
			return nivel;
		}

		public void setNivel(String nivel) {
			this.nivel = nivel;
		}

		public String getInstitucionExpide() {
			return institucionExpide;
		}

		public void setInstitucionExpide(String institucionExpide) {
			this.institucionExpide = institucionExpide;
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
