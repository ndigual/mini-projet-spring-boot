package sn.unchk.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springboot.entity.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
