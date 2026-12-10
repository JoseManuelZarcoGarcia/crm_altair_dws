package com.example.crm_altair.dtos.response;

public record FamiliaResponseDto(
		
		long id_Familia, String nombre_Padre, String nombre_Madre, String apellidos_Padre,
		String apellidos_Madre, String email_Padre, String email_Madre, String telefono_Padre,
		String telefono_Madre, String direccion_Padre, String direccion_Madre, int codigo_Postal_Padre,
		int codigo_Postal_Madre, String municipio_Padre, String municipio_Madre, String provincia_Padre,
		String provincia_Madre, boolean son_Separados, boolean es_Compartida, boolean es_Padre, boolean es_Madre
		
		) {}