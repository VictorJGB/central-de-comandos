package com.jerrygb.centraldechamados.chamado;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {  
  private final ChamadoService chamadoService;

  public ChamadoController(ChamadoService chamadoService) {
    this.chamadoService = chamadoService;
  }

  @GetMapping
  public ResponseEntity<PagedModel<ChamadoEntity>> listarChamados (
    @RequestParam(name = "status", required = false) Chamado.Status status,
    @RequestParam(name = "page", defaultValue = "0") int page,
    @RequestParam(name = "size", defaultValue = "10") int size
  ) {
      if (page < 0 || size < 1 || size > 100){
        throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST,
          "page deve ser igual ou maior que zero e size deve estar entre 1 e 100"
        );
      }
      if ((long) page * size > Integer.MAX_VALUE) {
        throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST,
          "A página solicitada excede o limite de paginação"
        );
      }

      PageRequest pageable = PageRequest.of(page, size, Sort.Direction.DESC, "id");
      Page<ChamadoEntity> result = chamadoService.listar(status, pageable);

      return ResponseEntity.ok(new PagedModel<>(result));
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
    if (id <= 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "ID deve ser maior que zero!");
    ChamadoEntity chamado = chamadoService.atualizar(id, request)
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Chamado não encontrado"));
    return ResponseEntity.ok(chamado);
  }
}