package com.jerrygb.centraldechamados.chamado;

import jakarta.validation.constraints.NotNull;

public record AtualizarChamadoDTO(@NotNull Chamado.Status status) {
  
}
