package repository;

import org.springframework.data.jpa.repository.JpaRepository;

import model.Catalogo;
public interface CatalogoRepository extends JpaRepository<Catalogo, Long> {
}