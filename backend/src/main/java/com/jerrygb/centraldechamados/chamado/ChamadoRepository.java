package com.jerrygb.centraldechamados.chamado;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<ChamadoEntity, Long>{
  Page<ChamadoEntity> findByStatus(Chamado.Status status, Pageable paegable);
}
