package com.jerrygb.centraldechamados.chamado;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class ChamadoService {
  private final ChamadoRepository chamadoRepository;

  public ChamadoService(ChamadoRepository chamadoRepository) {
    this.chamadoRepository = chamadoRepository;
  }

  public Chamado criar(CriarChamadoDTO request) {
    ChamadoEntity novoChamado = new ChamadoEntity(
      request.titulo(),
      request.descricao(),
      Chamado.Status.ABERTO
    );

    ChamadoEntity salvo = chamadoRepository.save(novoChamado);

    return new Chamado(
      salvo.getId(),
      salvo.getTitulo(),
      salvo.getDescricao(),
      salvo.getStatus()
    );
  }

  public Page<ChamadoEntity> listar(Chamado.Status status, Pageable pageable){
    if (status == null) {
      return chamadoRepository.findAll(pageable);
    }

    return chamadoRepository.findByStatus(status, pageable);
  }

  public Optional<ChamadoEntity> listarPorID(Long Id) {
    Optional<ChamadoEntity> chamado = chamadoRepository.findById(Id);

    return chamado;
  }

  @Transactional
  public Optional<ChamadoEntity> atualizar(Long id, AtualizarChamadoDTO request) {
    return chamadoRepository.findById(id).map((chamado) -> {
      chamado.alterarStatus(request.status());
      return chamado;
    });
  }
}
