package com.jerrygb.centraldechamados.chamado;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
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

  @GetMapping
  public ResponseEntity<List<ChamadoEntity>> listarChamados () {
      return ResponseEntity.ok(chamadoService.listar());
    }
  
  @GetMapping("/{id}")
  public ChamadoEntity listarChamadoPorID(@PathVariable("id") Long id) {
    if (id <= 0) {
      throw new ResponseStatusException(
        HttpStatus.BAD_REQUEST,
        "O ID deve ser maior que zero"
      );
    }
    return chamadoService.listarPorID(id)
      .orElseThrow(() -> new ResponseStatusException(
        HttpStatus.NOT_FOUND,
        "Chamado não encontrado"
      ));
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public Chamado criarChamado(@Valid @RequestBody CriarChamadoDTO request) {
    return chamadoService.criar(request);
  }
 
  @PatchMapping("/{id}/status")
  public ResponseEntity<ChamadoEntity> atualizar(
    @PathVariable("id") Long id, 
    @Valid @RequestBody AtualizarChamadoDTO request 
  ) {
    return ResponseEntity.of(chamadoService.atualizar(id, request));
  }
}