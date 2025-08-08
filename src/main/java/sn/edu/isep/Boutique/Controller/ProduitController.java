package sn.edu.isep.Boutique.Controller;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.edu.isep.Boutique.Repository.ProduitRepository;
import sn.edu.isep.Boutique.entity.Produit;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitRepository produitRepository;

    @GetMapping
    public List<Produit> findAll() {

        return produitRepository.findAll();
    }

    @PostMapping
    public Produit create(@RequestBody Produit produit) {

        return produitRepository.save(produit);
    }
    @PutMapping("/{id}")
    public Produit update(@PathVariable Long id, @RequestBody Produit produit) {
        produit.setId(id);
        return produitRepository.save(produit);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {

        produitRepository.deleteById(id);
  }
}
