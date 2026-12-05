package sn.unchk.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springboot.entity.LigneCommande;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, Long> {

}
