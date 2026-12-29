package com.jerrygb.centraldechamados.usuario;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {
  private final UsuarioService usuarioSevice;

  public UsuarioController(UsuarioService service) {
    this.usuarioSevice = service;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public UsuarioResponseDTO criarUsuario(@Valid @RequestBody CriarUsuarioDTO request) {
    return usuarioSevice.criar(request);
  }
  
}
