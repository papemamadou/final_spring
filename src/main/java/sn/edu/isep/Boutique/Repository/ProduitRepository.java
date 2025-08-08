package sn.edu.isep.Boutique.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isep.Boutique.entity.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}
