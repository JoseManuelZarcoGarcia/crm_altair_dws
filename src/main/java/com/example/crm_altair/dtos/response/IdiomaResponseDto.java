package com.example.crm_altair.dtos.response;


public record IdiomaResponseDto(
		
		Long idIdioma, String nombre, String nivel, String institucionExpide, Long alumno,
		Long profesor
		
		) {}