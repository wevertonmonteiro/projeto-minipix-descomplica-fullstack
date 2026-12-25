package com.example.minipix.repositories;

import com.example.minipix.models.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContaRepository extends JpaRepository<Conta, Long> {
//    public default Conta save(Conta conta) {
//
//    }
//
//    public default List<Conta> findAll() {
//
//    }
}
