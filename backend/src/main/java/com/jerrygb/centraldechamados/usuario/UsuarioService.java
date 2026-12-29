package com.jerrygb.centraldechamados.usuario;

import java.util.Locale;


import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService implements UserDetailsService{
  private final UsuarioRepository usuarioRepository;
  private final PasswordEncoder passwordEncoder;

  public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
    this.usuarioRepository = repo;
    this.passwordEncoder = encoder;
  }

  public UsuarioResponseDTO criar(CriarUsuarioDTO request) {
    String email = request.email().trim().toLowerCase(Locale.ROOT);

    if (usuarioRepository.findByEmail(email).isPresent()) {
      throw new ResponseStatusException(HttpStatus.CONFLICT, "Email já cadastrado");
    }

    UsuarioEntity novoUsuario = new UsuarioEntity(
      request.nome(),
      email,
      passwordEncoder.encode(request.senha()),
      Perfil.COLABORADOR
    );

    UsuarioEntity salvo = usuarioRepository.save(novoUsuario);

    return new UsuarioResponseDTO(
      salvo.getId(),
      salvo.getNome(),
      salvo.getEmail(),
      salvo.getPerfil()
    );
  }

  @Override
  public UserDetails loadUserByUsername(String email) {
    UsuarioEntity usuario = buscarPorEmail(email);

    return User.withUsername(usuario.getEmail())
              .password(usuario.getSenhaHash())
              .roles(usuario.getPerfil().name())
              .build();
  }

  private UsuarioEntity buscarPorEmail(String email) {
    String normalizado = email.trim().toLowerCase(Locale.ROOT);

    return usuarioRepository.findByEmail(normalizado)
            .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));
  }
}
