package com.example.demo.Repositories;

import com.example.demo.Models.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository
extends JpaRepository<Pessoa, Long>
{
    
}
