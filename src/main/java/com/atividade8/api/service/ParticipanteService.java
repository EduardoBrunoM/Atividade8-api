package com.atividade8.api.service;

import com.atividade8.api.model.Participante;
import com.atividade8.api.repository.ParticipanteRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ParticipanteService {

    private final ParticipanteRepository repository;

    public ParticipanteService(ParticipanteRepository repository) {
        this.repository = repository;
    }

    public List<Participante> listar() {
        return repository.findAll();
    }

    public Optional<Participante> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Participante salvar(Participante participante) {
        return repository.save(participante);
    }

    public Optional<Participante> atualizar(Long id, Participante dados) {
        return repository.findById(id).map(existente -> {
            existente.setNome(dados.getNome());
            existente.setEmail(dados.getEmail());
            existente.setEvento(dados.getEvento());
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
