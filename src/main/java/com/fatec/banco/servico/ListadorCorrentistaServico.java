package com.fatec.banco.servico;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fatec.banco.modelo.CorrentistaModelo;
import com.fatec.banco.repositorio.CorrentistaRepositorio;

@Service
public class ListadorCorrentistaServico {
    @Autowired
    private CorrentistaRepositorio repositorio;

    //polimorfismo parametrico
    public List<CorrentistaModelo> listarTodos(){
        return repositorio.findAll();
    }

    // Desafio: fazer um metódo que retorna somente um correntista de um ID específico 
    public CorrentistaModelo listarPorId(Long id){
    return repositorio.findById(id)
            .orElseThrow(() -> new RuntimeException("Correntista não encontrado"));
    }
}
