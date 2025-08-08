package sn.edu.isep.Boutique.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner; // 🔧 ajout import
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import sn.edu.isep.Boutique.Repository.RoleRepository;
import sn.edu.isep.Boutique.Repository.UtilisateurRepository;
import sn.edu.isep.Boutique.entity.Role;
import sn.edu.isep.Boutique.entity.Utilisateur;

import java.util.HashSet;
import java.util.Set;

@Service
public abstract class InitUserDataService implements UserDetailsService, CommandLineRunner { // 🔧 Ajout de CommandLineRunner

    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Création des rôles
        Role clientRole = roleRepository.findByRole("CLIENT");
        if (clientRole == null) {
            clientRole = new Role();
            clientRole.setRole("CLIENT");
            roleRepository.save(clientRole);
        }

        Role managerRole = roleRepository.findByRole("MANAGER");
        if (managerRole == null) {
            managerRole = new Role();
            managerRole.setRole("MANAGER");
            roleRepository.save(managerRole);
        }

        // Création des utilisateurs
        if (utilisateurRepository.findAll().isEmpty()) {
            for (int i = 1; i <= 4; i++) {
                Utilisateur user = new Utilisateur();
                user.setUsername("client" + i);
                user.setPassword(passwordEncoder.encode("password"));
                Set<Role> roles = new HashSet<>();
                roles.add(clientRole);
                user.setRoles(roles);
                utilisateurRepository.save(user);
            }

            Utilisateur manager = new Utilisateur();
            manager.setUsername("manager");
            manager.setPassword(passwordEncoder.encode("password"));
            Set<Role> roles = new HashSet<>();
            roles.add(managerRole);
            manager.setRoles(roles);
            utilisateurRepository.save(manager);
        }
    }
}
