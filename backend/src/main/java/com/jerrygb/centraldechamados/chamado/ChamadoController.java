package com.jerrygb.centraldechamados.chamado;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;


@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {  
  private final ChamadoService chamadoService;

  public ChamadoController(ChamadoService chamadoService) {
    this.chamadoService = chamadoService;
  }

  @GetMapping("/")
  public List<ChamadoEntity> listarChamados () {
      return chamadoService.listar();
    }
  
  @PostMapping("/")
  @ResponseStatus(HttpStatus.CREATED)
  public Chamado criarChamado(@Valid @RequestBody CriarChamadoDTO request) {
    return chamadoService.criar(request);
  }
    
}
