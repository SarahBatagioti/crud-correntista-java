package com.fatec.banco.servico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.banco.modelo.CorrentistaModelo;
import com.fatec.banco.repositorio.CorrentistaRepositorio;

@Service
public class CriadorCorrentistaServico {
    @Autowired
    private CorrentistaRepositorio repositorio;

    public void criar(CorrentistaModelo correntista){
        repositorio.save(correntista);
    }

    public void apagar(CorrentistaModelo correntista){
        repositorio.delete(correntista);
    }

    // desafio: mandar uma lista com vários correntistas de uma vez 
    // Public void salvarTodos(List<> correntistas) 
}
