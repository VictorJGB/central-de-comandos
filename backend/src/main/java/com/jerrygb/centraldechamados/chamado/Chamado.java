package com.jerrygb.centraldechamados.chamado;

public record Chamado(Long id, String titulo, String descricao, Status status) {
  public enum Status {
    ABERTO, EM_ATENDIMENTO, RESOLVIDO
  }
}
