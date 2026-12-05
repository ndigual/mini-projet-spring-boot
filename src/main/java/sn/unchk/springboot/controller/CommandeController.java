
package sn.unchk.springboot.controller;

import sn.unchk.springboot.entity.Commande;
import sn.unchk.springboot.entity.Client;
import sn.unchk.springboot.repository.CommandeRepository;
import sn.unchk.springboot.repository.ClientRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeRepository commandeRepository;
    private final ClientRepository clientRepository;

    public CommandeController(
            CommandeRepository commandeRepository,
            ClientRepository clientRepository) {
        this.commandeRepository = commandeRepository;
        this.clientRepository = clientRepository;
    }

    // Ajouter une commande pour un client
    @PostMapping
    public ResponseEntity<?> ajouterCommande(
            @RequestParam Long clientId,
            @RequestBody Commande commande) {

        return clientRepository.findById(clientId)
                .map(client -> {
                    commande.setClient(client);

                    Commande commandeEnregistree =
                            commandeRepository.save(commande);

                    return ResponseEntity.ok(commandeEnregistree);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Afficher toutes les commandes
    @GetMapping
    public List<Commande> afficherCommandes() {
        return commandeRepository.findAll();
    }

    // Afficher une commande par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Commande> afficherCommandeParId(
            @PathVariable Long id) {

        return commandeRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Modifier une Commande
    @PutMapping("/{id}")
    public ResponseEntity<Commande> modifierCommande(
            @PathVariable Long id,
            @RequestBody Commande nouvellesInformations){

        return commandeRepository.findById(id)
                .map(commande -> {
                    commande.setDateCommande(nouvellesInformations.getDateCommande());
                    commande.setStatut(nouvellesInformations.getStatut());

                    Commande commandeModifier = commandeRepository.save(commande);
                    return ResponseEntity.ok(commandeModifier);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Supprimer une commande
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerCommande(
            @PathVariable Long id) {

        if (!commandeRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        commandeRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
