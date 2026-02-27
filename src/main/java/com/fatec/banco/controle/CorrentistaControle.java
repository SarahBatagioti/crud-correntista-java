package com.fatec.banco.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.banco.modelo.CorrentistaModelo;
import com.fatec.banco.servico.CriadorCorrentistaServico;
import com.fatec.banco.servico.ListadorCorrentistaServico;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class CorrentistaControle {

    @Autowired
    private CriadorCorrentistaServico servicoCriador;
    @Autowired
    private ListadorCorrentistaServico servicoListador;

    @GetMapping("/listar")
    public List<CorrentistaModelo> listarTodos(){
        return servicoListador.listarTodos();
    }

    @PostMapping("/criar")
    public void criar(@RequestBody CorrentistaModelo correstistaModelo){
        servicoCriador.criar(correstistaModelo);
    }

    @DeleteMapping("/apagar")
    public void apagar (@RequestBody CorrentistaModelo correntistaModelo) {
        servicoCriador.apagar(correntistaModelo);
    }

}
