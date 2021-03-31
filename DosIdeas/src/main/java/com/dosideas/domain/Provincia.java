package com.dosideas.domain;

import javax.persistence.*;

/**
 * Este objeto de dominio utiliza anotaciones para relacionar la clase y sus atributos con una tabla.
 * JPA (a través de Hibernate) utiliza estas anotaciones para acceder a la base de datos e interactuar con objetos de esta clase.
 */
@Entity
public class Provincia {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nombre;

	@ManyToOne
	@JoinColumn(name = "id_pais")
	private Pais pais;

	public Provincia() {
	}

	public Provincia(Long id, String nombre, Pais pais) {
		this.id = id;
		this.nombre = nombre;
		this.pais = pais;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Pais getPais() {
		return pais;
	}

	public void setPais(Pais pais) {
		this.pais = pais;
	}

}
