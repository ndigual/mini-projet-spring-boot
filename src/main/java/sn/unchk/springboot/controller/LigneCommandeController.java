package sn.unchk.springboot.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.unchk.springboot.entity.LigneCommande;
import sn.unchk.springboot.repository.CommandeRepository;
import sn.unchk.springboot.repository.LigneCommandeRepository;
import sn.unchk.springboot.repository.ProduitRepository;

import java.util.List;

@RestController
@RequestMapping("/api/lignes-commande")
public class LigneCommandeController {

    private final LigneCommandeRepository ligneCommandeRepository;
    private final CommandeRepository commandeRepository;
    private final ProduitRepository produitRepository;

    public LigneCommandeController(
            LigneCommandeRepository ligneCommandeRepository,
            CommandeRepository commandeRepository,
            ProduitRepository produitRepository){
        this.ligneCommandeRepository = ligneCommandeRepository;
        this.commandeRepository = commandeRepository;
        this.produitRepository = produitRepository;
    }
    // Ajouter un produit dans un commande

    @PostMapping
    public ResponseEntity<?> ajouterLigneCommande(
            @RequestParam Long commandeId,
            @RequestParam Long produitId,
            @RequestBody LigneCommande ligne){

        var commande = commandeRepository.findById(commandeId);
        var produit = produitRepository.findById(produitId);

        if (commande.isEmpty() || produit.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        ligne.setCommande(commande.get());
        ligne.setProduit(produit.get());

        LigneCommande ligneEnregistre = ligneCommandeRepository.save(ligne);
        return ResponseEntity.ok(ligneEnregistre);
    }

    //Affiche tout les ligne de commande

    @GetMapping
    public List<LigneCommande> afficherLigneCommande() {
        return ligneCommandeRepository.findAll();
    }


    // Afficher une ligne de commande par son ID
    @GetMapping("/{id}")
    public ResponseEntity<LigneCommande> afficherLigneParId(
            @PathVariable Long id) {

        return ligneCommandeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Modifier une ligne de commande

    @PutMapping("/{id}")
    public ResponseEntity<LigneCommande> modifierLigneCommande(
            @PathVariable Long id,
            @RequestBody LigneCommande nouvellesInformations) {

        return ligneCommandeRepository.findById(id)
                .map(ligne -> {

                    ligne.setQuantite(
                            nouvellesInformations.getQuantite());

                    ligne.setPrixUnitaire(
                            nouvellesInformations.getPrixUnitaire());

                    LigneCommande ligneModifiee =
                            ligneCommandeRepository.save(ligne);

                    return ResponseEntity.ok(ligneModifiee);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }


    // Supprimer une ligne de commande
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerLigneCommande(
            @PathVariable Long id) {

        if (!ligneCommandeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        ligneCommandeRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }





}
