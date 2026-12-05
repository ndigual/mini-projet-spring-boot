package sn.unchk.springboot.controller;

import org.springframework.web.bind.annotation.*;
import sn.unchk.springboot.entity.Client;
import sn.unchk.springboot.repository.ClientRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository){
        this.clientRepository = clientRepository;
    }

    //ajouter un client

    @PostMapping
    public String ajouterClient(@RequestBody Client client){

        Client clientEnregistre = clientRepository.save(client);

         return "Client enregistre avec success ! ID : "
                 + clientEnregistre.getId();
    }

    //afficher un client

    @GetMapping
    public List<Client> afficherClients() {

        return clientRepository.findAll();
    }

   //rechercher un client par son id

    @GetMapping("/{id}")
    public Optional<Client> afficherClientParId(@PathVariable Long id){
        return clientRepository.findById(id);
    }

    //modifier  un client

    @PutMapping("/{id}")
    public String modifierClient(
            @PathVariable Long id,
            @RequestBody Client nouveauClient){
        Optional<Client> clientExiste = clientRepository.findById(id);

        if (clientExiste.isPresent()){
            Client client = clientExiste.get();

            client.setNom(nouveauClient.getNom());
            client.setPrenom(nouveauClient.getPrenom());
            client.setEmail(nouveauClient.getEmail());

            clientRepository.save(client);

            return "client modifier avec succes !";
        }
        return "client introuvable !";
    }

    //supprimer un client

    @DeleteMapping("/{id}")
    public String supprimerClient(@PathVariable Long id){

        Optional<Client> clientExiste = clientRepository.findById(id);

        if (clientExiste.isPresent()){
            clientRepository.deleteById(id);

            return "client supprime avec succes !";
        }
        return "client introuvable !";
    }
}
