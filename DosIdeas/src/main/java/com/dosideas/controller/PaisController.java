package com.dosideas.controller;

import com.dosideas.domain.Pais;
import com.dosideas.service.PaisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Este es un controlador de presentación (que se define anotándolo con @Controller).
 * Se encarga de atender peticiones HTTP y devolver una vista para que muestre HTML al cliente.
 *
 * La anotación @RequestMapping en un método indica que ese método se invoca cuando se recibe una petición HTTP con esa dirección.
 * El método en cuestión devuelve un String, que representa la vista (página HTML).
 */
@Controller
@SessionAttributes("paises")
public class PaisController {

	@Autowired
	PaisService service;

//	public List<Pais> buscarPaises() {
//		List<Pais> paises = service.buscarTodos();
//		return paises;
//	}

	@RequestMapping("/paises")
//	public String paises(Model model, @RequestParam(required = false) String sort, @RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int size) {
	public String paises(Pageable paginacion, Model modelo) {
		List<Pais> paises = service.buscarTodos();
		int inicio = (int)paginacion.getOffset();
		int fin = Math.min(inicio + paginacion.getPageSize(), paises.size());
		Page<Pais> pagina = new PageImpl<>(paises.subList(inicio, fin), paginacion, paises.size());
//		if (sort != null) {
//			paises = paises.stream().sorted(Comparator.comparing(sort.equals("nombre") ? Pais::getNombre : Pais::getId)).collect(Collectors.toList());
//		}
		modelo.addAttribute("pagina", pagina);
		modelo.addAttribute("actual", paginacion.getPageNumber() + 1);

		return "pais";
	}

}
