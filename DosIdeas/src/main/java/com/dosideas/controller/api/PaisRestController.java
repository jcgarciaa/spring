package com.dosideas.controller.api;

import com.dosideas.domain.Pais;
import com.dosideas.exception.NoEncontradoException;
import com.dosideas.service.PaisService;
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
@RequestMapping("/api/paises")
public class PaisRestController {

	@Autowired
	private PaisService service;

	@GetMapping()
	public List<Pais> buscarTodos() throws NoEncontradoException {
		List<Pais> paises = service.buscarTodos();
		if (paises.isEmpty()) {
			// FIXME: debería ser el servicio quien lance la excepción y el controlador quien la maneje
			throw new NoEncontradoException("No se encontraron registros de países");
		}
		return paises;
	}

	@PostMapping()
	public void crear(@RequestBody Pais pais) {
		service.crear(pais);
	}

	@GetMapping("/{id}")
	public Pais buscarPorId(@PathVariable Long id) throws NoEncontradoException {
//		Pais pais = service.buscarPorId(id);
		Optional<Pais> pais = service.buscarPorId(id);
		if (!pais.isPresent()) {
			// FIXME: debería ser el servicio quien lance la excepción y el controlador quien la maneje
			throw new NoEncontradoException("País no encontrado");
		}
		return pais.get();
	}

	@PutMapping("/{id}")
	public void actualizar(@PathVariable Long id, @RequestBody Pais pais) {
		service.modificar(pais);
	}

	@DeleteMapping("/{id}")
	public void eliminar(@PathVariable Long id) {
		service.eliminar(id);
	}

}
