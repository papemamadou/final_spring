package sn.edu.isep.Boutique.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isep.Boutique.entity.Utilisateur;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur,Long> {
    Optional<Utilisateur> findByUsername(String username);
}
