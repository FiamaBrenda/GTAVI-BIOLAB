package com.vi.gta.service;

import com.vi.gta.entities.Personagem;
import com.vi.gta.repositories.PersonagemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonagemService {

    private final PersonagemRepository repo;

    public PersonagemService(PersonagemRepository repo) {
        this.repo = repo;
    }

    // criar
    public void cadastrar(Personagem p) {
        repo.save(p);
    }

    // mostrar
    public List<Personagem> mostrar() {
        return repo.findAll();
    }

    // Deletar
    public void deletar(int id) {
        repo.deleteById(id);
    }

    // Alterar
    @Transactional
    public void alterar(int id, Personagem p){
        Personagem personagem = repo.getReferenceById(id);
        personagem.setNome(p.getNome());
        personagem.setApelido(p.getApelido());
        personagem.setCategoria(p.getCategoria());
        personagem.setDescricao(p.getDescricao());
    }
}
