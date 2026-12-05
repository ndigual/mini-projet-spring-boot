package sn.unchk.springboot.repository;

import sn.unchk.springboot.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository  extends JpaRepository<Client, Long>{
}
