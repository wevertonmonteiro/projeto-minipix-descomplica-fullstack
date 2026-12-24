package com.example.minipix.services;

import com.example.minipix.models.Conta;
import com.example.minipix.repositories.ContaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;

    public Conta getContaSample() {
        Conta conta = new Conta();

        conta.setID(1L);

    }

    public Conta criarConta(Conta conta) {
    }

    public List<Conta> listarContas() {
    }
}
