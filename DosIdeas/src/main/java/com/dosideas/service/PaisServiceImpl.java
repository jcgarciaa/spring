package com.dosideas.service;

import com.dosideas.domain.Pais;
import com.dosideas.exception.NoEncontradoException;
import com.dosideas.repository.PaisRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Esta es la clase de negocio que expone operaciones relacionadas con el objeto de dominio Pais.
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
public class PaisServiceImpl implements PaisService {

	private final PaisRepository repository;

	public PaisServiceImpl(PaisRepository repository) {
		this.repository = repository;
	}

	@Override
//	public Pais buscarPorId(Long id) {
	public Optional<Pais> buscarPorId(Long id) {
//	public Pais buscarPorId(Long id) throws NoEncontradoException {
		// FIXME: es preferible que retorne Optional a que retorne null; pero es preferible aún más que lance una excepción si no lo encuentra
//		return repository.findById(id).orElse(null);
		return repository.findById(id);
//		return repository.findById(id).orElseThrow(() -> new NoEncontradoException("País no encontrado: " + id));
	}

	@Override
	public List<Pais> buscarTodos() {
		return repository.findAll();
	}

	@Override
	public void crear(Pais pais) {
		repository.save(pais);
	}

	@Override
	public void modificar(Pais pais) {
		repository.save(pais);
	}

	@Override
	public void eliminar(Long id) {
		repository.deleteById(id);
	}

}
