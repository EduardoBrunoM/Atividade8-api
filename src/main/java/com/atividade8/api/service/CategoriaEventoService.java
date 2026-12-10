package com.atividade8.api.service;

import com.atividade8.api.model.CategoriaEvento;
import com.atividade8.api.repository.CategoriaEventoRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class CategoriaEventoService {

    private final CategoriaEventoRepository repository;

    public CategoriaEventoService(CategoriaEventoRepository repository) {
        this.repository = repository;
    }

    public List<CategoriaEvento> listar() {
        return repository.findAll();
    }

    public Optional<CategoriaEvento> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public CategoriaEvento salvar(CategoriaEvento categoria) {
        return repository.save(categoria);
    }

    public Optional<CategoriaEvento> atualizar(Long id, CategoriaEvento dados) {
        return repository.findById(id).map(existente -> {
            existente.setNome(dados.getNome());
            existente.setDescricao(dados.getDescricao());
            return repository.save(existente);
        });
    }

    public boolean deletar(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
