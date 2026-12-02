package com.vi.gta.service;

import com.vi.gta.entities.Personagem;
import com.vi.gta.repositories.PersonagemRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonagemService {
List<Personagem> repo = new ArrayList<>();
    // criar
    public void cadastrar(Personagem p) {
        repo.add(p);
    }

    // mostrar
    public List<Personagem> mostrar() {
        return repo;
    }

    // Deletar
    public void deletar(int id) {
        repo.remove (id);
    }

    // Alterar
    //@Transactional
//    public void alterar(int id, Personagem p){
//        Personagem personagem = repo.getReferenceById(id);
//        personagem.setNome(p.getNome());
//        personagem.setApelido(p.getApelido());
//        personagem.setCategoria(p.getCategoria());
//        personagem.setDescricao(p.getDescricao());
//    }
}
