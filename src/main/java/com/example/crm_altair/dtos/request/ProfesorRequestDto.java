package com.example.crm_altair.dtos.request;

public record ProfesorRequestDto(
		
		String nombre, String apellidos, String dni, String email_centro,
		String email_personal, String telefono_personal, String cargo, String descripcion
		
		) {}