package com.dosideas.service;

import com.dosideas.domain.Provincia;

import java.util.List;
import java.util.Optional;

/**
 * Esta es la interfaz (contrato) de un componente de la capa de lógica de negocio.
 * Contiene las operaciones que la capa de lógica de negocio expone para operar con instancias de Provincia.
 */
public interface ProvinciaService {

	Optional<Provincia> buscarPorId(Long id);

	List<Provincia> buscarTodos();

	List<Provincia> buscarPorPais(Long idPais);

	void crear(Provincia provincia);

	void modificar(Provincia provincia);

	void eliminar(Long id);

}
