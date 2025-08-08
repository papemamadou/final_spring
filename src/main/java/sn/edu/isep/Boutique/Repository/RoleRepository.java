package sn.edu.isep.Boutique.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isep.Boutique.entity.Role;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Role findByRole(String role);

}
