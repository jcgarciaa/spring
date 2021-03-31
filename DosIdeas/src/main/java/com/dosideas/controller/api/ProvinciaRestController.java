package com.dosideas.controller.api;

import com.dosideas.domain.Pais;
import com.dosideas.domain.Provincia;
import com.dosideas.exception.NoEncontradoException;
import com.dosideas.service.ProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Este es un controlador de presentación (que se define anotándolo con @RestController), que devuelve JSON al cliente.
 * Estos controladores se utilizan para retornar datos en algún formato que sea fácil de consumir por otro programa
 * (a diferencia de un @Controller de vista, que retorna HTML para que sea visualizado por un ser humano).
 *
 * La anotación @RequestMapping en un método indica que ese método se invoca cuando se recibe una petición HTTP con esa dirección.
 * El método en cuestión devuelve un objeto, que será transformado al formato JSON y retornado al invocador.
 */
@RestController
@RequestMapping("/api/paises/{idPais}/provincias")
public class ProvinciaRestController {

	@Autowired
	private ProvinciaService service;

	@GetMapping()
	public List<Provincia> buscarTodos(@PathVariable Long idPais) throws NoEncontradoException {
		List<Provincia> provincias = service.buscarPorPais(idPais);
		if (provincias.isEmpty()) {
			// FIXME: debería ser el servicio quien lance la excepción y el controlador quien la maneje
			throw new NoEncontradoException("No se encontraron registros de provincias");
		}
		return provincias;
	}

	@PostMapping()
	public void crear(@PathVariable String idPais, @RequestBody Provincia provincia) {
		provincia.setPais(new Pais(idPais, null));
		service.crear(provincia);
	}

	@GetMapping("/{id}")
	public Provincia buscarPorId(@PathVariable Long id) throws NoEncontradoException {
		Optional<Provincia> provincia = service.buscarPorId(id);
		if (!provincia.isPresent()) {
			// FIXME: debería ser el servicio quien lance la excepción y el controlador quien la maneje
			throw new NoEncontradoException("Provincia no encontrada");
		}
		return provincia.get();
	}

	@PutMapping("/{id}")
	public void actualizar(@PathVariable String idPais, @PathVariable Long id, @RequestBody Provincia provincia) {
		provincia.setId(id);
		provincia.setPais(new Pais(idPais, null));
		service.modificar(provincia);
	}

	@DeleteMapping("/{id}")
	public void eliminar(@PathVariable Long id) {
		service.eliminar(id);
	}

}
