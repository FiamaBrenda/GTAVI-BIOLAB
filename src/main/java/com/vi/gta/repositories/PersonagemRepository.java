package com.vi.gta.repositories;

import com.vi.gta.entities.Personagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonagemRepository
        extends JpaRepository<Personagem, Integer> {
}
