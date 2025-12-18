package biblioteca.service;

import biblioteca.model.Autor;

import java.util.List;
import java.util.Optional;

public interface AutorService {
    Autor criarAutor(Autor autor);
    Autor atualizarAutor(Long id, Autor autor);
    void deletarAutor(Long id);
    Optional<Autor> buscarAutor(Long id);
    List<Autor> listarAutores();

}
