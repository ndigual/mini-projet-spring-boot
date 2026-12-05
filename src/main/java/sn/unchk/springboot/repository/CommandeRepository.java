package sn.unchk.springboot.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springboot.entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
}
