package com.jerrygb.centraldechamados.chamado;

import jakarta.validation.constraints.NotBlank;

public record CriarChamadoDTO(@NotBlank String titulo, String descricao) {}
