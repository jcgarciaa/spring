package com.dosideas.repository;

import com.dosideas.domain.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Este es una interfaz de acceso a datos, que utiliza Spring Data para implementar el repositorio.
 * Contiene varios métodos heredados, que permiten buscar Paises por distintos criterios, guardar un pais, borrarlo, etc.
 */
public interface ProvinciaRepository extends JpaRepository<Provincia, Long> {

	List<Provincia> findByPaisId(Long idPais);

}
