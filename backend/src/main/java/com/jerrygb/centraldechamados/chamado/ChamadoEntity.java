package com.jerrygb.centraldechamados.chamado;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="chamados")
public class ChamadoEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String titulo;
  private String descricao;

  @Enumerated(EnumType.STRING)
  private Chamado.Status status;

  protected ChamadoEntity() {}

  public ChamadoEntity(String titulo, String descricao, Chamado.Status status) {
    this.titulo = titulo;
    this.descricao = descricao;
    this.status = status;
  }

  public void alterarStatus(Chamado.Status status) {
    this.status = status;
  }

  public Long getId() {
    return id;
  }
  public String getTitulo() {
    return titulo;
  }
  public String getDescricao() {
    return descricao;
  }
  public Chamado.Status getStatus() {
    return status;
  }
}
