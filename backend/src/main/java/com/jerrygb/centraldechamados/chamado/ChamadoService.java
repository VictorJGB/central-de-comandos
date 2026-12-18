package com.jerrygb.centraldechamados.chamado;

import java.util.List;
import java.util.Optional;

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

  public List<ChamadoEntity> listar(){
    List<ChamadoEntity> listagem = chamadoRepository.findAll();
    return listagem;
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
