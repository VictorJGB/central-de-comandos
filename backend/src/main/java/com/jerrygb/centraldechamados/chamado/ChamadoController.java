package com.jerrygb.centraldechamados.chamado;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class ChamadoController {  
  Chamado c1 = new Chamado(
    1L, 
    "Impressora sem conexão", 
    "A impressora da recepção não aparece na rede", 
    Chamado.Status.ABERTO
  );
  Chamado c2 = new Chamado(
    2L, 
    "Computador sem ligar", 
    "Computador sem ligar mesmo com cabo de energia conectado", 
    Chamado.Status.EM_ATENDIMENTO
  );

  @GetMapping("/api/chamados")
  public List<Chamado> listarChamados () {
      return List.of(c1, c2);
    }
  
}
