package com.dosideas.service;

import com.dosideas.domain.Provincia;
import com.dosideas.repository.ProvinciaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Esta es la clase de negocio que expone operaciones relacionadas con el objeto de dominio Provincia.
 *
 * La anotación @Service es de Spring, y le indica a Spring que esta clase deberá ser tratada como clase de servicios.
 * Spring registrará esta clase para ser inyectada en donde sea necesario.
 *
 * La anotación @Transactional indica que todos los métodos de esta clase deberán ser transaccionales (necesario para JPA).
 *
 * El constructor de esta clase recibe su dependencia obligatoria.
 * Esto le indica a Spring que para construir una instancia de esta clase deberá primero conseguir una instancia de su dependencia.
 * TODO: es cuestión de preferencia o hay algún beneficio de hacerlo así en lugar de anotar la dependencia como @Autowired?
 */
@Service
@Transactional
public class ProvinciaServiceImpl implements ProvinciaService {

	private final ProvinciaRepository repository;

	public ProvinciaServiceImpl(ProvinciaRepository repository) {
		this.repository = repository;
	}

	@Override
//	public Provincia buscarPorId(Long id) {
	public Optional<Provincia> buscarPorId(Long id) {
		// FIXME: es preferible que retorne Optional a que retorne null; pero es preferible aún más que lance una excepción si no lo encuentra
//		return repository.findById(id).orElse(null);
		return repository.findById(id);
	}

	@Override
	public List<Provincia> buscarTodos() {
		return repository.findAll();
	}

	@Override
	public List<Provincia> buscarPorPais(Long idPais) {
		return repository.findByPaisId(idPais);
	}

	@Override
	public void crear(Provincia provincia) {
		repository.save(provincia);
	}

	@Override
	public void modificar(Provincia provincia) {
		repository.save(provincia);
	}

	@Override
	public void eliminar(Long id) {
		repository.deleteById(id);
	}

}
