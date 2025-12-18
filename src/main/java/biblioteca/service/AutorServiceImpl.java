package biblioteca.service;

import biblioteca.model.Autor;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class AutorServiceImpl implements AutorService {

    private final Map<Long, Autor> storage = new HashMap<>();
    private final AtomicLong sequenceIdAutor = new AtomicLong(1L);

    @Override
    public Autor criarAutor(Autor autor) {

        long id = sequenceIdAutor.incrementAndGet();
        autor.setId(id);
        storage.put(id, autor);

        return autor;
    }

    @Override
    public Autor atualizarAutor(Long id, Autor autor) {

        if (storage.containsKey(id)) {
            autor.setId(id);
            storage.put(id, autor);
            return autor;
        } else {
            throw new NoSuchElementException("Autor não encontrado: id= " + id);
        }


    }

    @Override
    public void deletarAutor(Long id) {

        if (storage.containsKey(id)) {
            storage.remove(id);
            System.out.println("Autor deletado com sucesso!");
        } else {
            throw new NoSuchElementException("Autor não encontrado: id= " + id);
        }

    }

    @Override
    public Optional<Autor> buscarAutor(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Autor> listarAutores() {
        return new ArrayList<>(storage.values());
    }


}
