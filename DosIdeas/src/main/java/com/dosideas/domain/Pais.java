package com.dosideas.domain;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

/**
 * Este objeto de dominio utiliza anotaciones para relacionar la clase y sus atributos con una tabla.
 * JPA (a través de Hibernate) utiliza estas anotaciones para acceder a la base de datos e interactuar con objetos de esta clase.
 */
@Entity
public class Pais {

	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	private Long id;
	private String id;
	private String nombre;

	public Pais() {
	}

	public Pais(String id, String nombre) {
		this.id = id;
		this.nombre = nombre;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

}
