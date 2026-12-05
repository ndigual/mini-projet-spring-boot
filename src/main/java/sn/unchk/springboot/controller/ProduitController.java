
package sn.unchk.springboot.controller;

import sn.unchk.springboot.entity.Produit;
import sn.unchk.springboot.repository.ProduitRepository;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitRepository produitRepository;

    public ProduitController(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    // Ajouter un produit

    @PostMapping
    public String ajouterProduit(@RequestBody Produit produit) {

        Produit produitEnregistre = produitRepository.save(produit);

        return "Produit enregistré avec succès ! ID : "
                + produitEnregistre.getId();
    }

    // Afficher tous les produits
    @GetMapping
    public List<Produit> afficherProduits() {

        return produitRepository.findAll();
    }

    // Afficher un produit par son ID

    @GetMapping("/{id}")
    public ResponseEntity<Produit> afficherProduitParId(@PathVariable Long id) {

        return produitRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.notFound().build());
    }

    // Modifier un produit

    @PutMapping("/{id}")

    public ResponseEntity<Produit> modifierProduit(
            @PathVariable Long id,
            @RequestBody Produit nouvellesInformations){

        return produitRepository.findById(id)
                .map(produit -> {
                    produit.setNom(nouvellesInformations.getNom());
                    produit.setDescription(nouvellesInformations.getDescription());
                    produit.setPrix(nouvellesInformations.getPrix());
                    produit.setStock(nouvellesInformations.getStock());

                    Produit produitModifie = produitRepository.save(produit);

                    return ResponseEntity.ok(produitModifie);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    // Supprimer un produit

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerProduit(@PathVariable Long id) {

        if (!produitRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        produitRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }

}
