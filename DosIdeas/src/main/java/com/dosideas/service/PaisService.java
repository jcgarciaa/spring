package com.dosideas.service;

import com.dosideas.domain.Pais;

import java.util.List;
import java.util.Optional;

/**
 * Esta es la interfaz (contrato) de un componente de la capa de lógica de negocio.
 * Contiene las operaciones que la capa de lógica de negocio expone para operar con instancias de Pais.
 */
public interface PaisService {

	Optional<Pais> buscarPorId(Long id);

	List<Pais> buscarTodos();

	void crear(Pais pais);

	void modificar(Pais pais);

	void eliminar(Long id);

}
