package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Orcamento;

public interface OrcamentoRepository extends JpaRepository<Orcamento, Long> {
}