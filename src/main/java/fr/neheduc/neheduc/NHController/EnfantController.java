package fr.neheduc.neheduc.NHController;
import fr.neheduc.neheduc.NHModele.EnfantModele;
import fr.neheduc.neheduc.NHInterfaces.EnfantInterfaces;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;           // Pour gérer les réponses HTTP
import org.springframework.http.HttpStatus;            // Pour les codes HTTP

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/enfant")
public class EnfantController {

    public final EnfantInterfaces enfantInterfaces;

    public EnfantController (EnfantInterfaces enfantInterfaces){
        this.enfantInterfaces = enfantInterfaces;
    }

@GetMapping("/enfants")
public List<EnfantModele> getAllEnfant(){
    List<EnfantModele> desEnfant = enfantInterfaces.findAll();
    return desEnfant;
}

  @GetMapping("/{id}")
    public Optional<EnfantModele> findUnEnfant(@PathVariable Long id){
        return enfantInterfaces.findById(id);
    }

    @PostMapping("/nouvelle")
    public EnfantModele createEnfant(@RequestBody EnfantModele data){
       EnfantModele nouvelleEnfant =  enfantInterfaces.save(data);
        return nouvelleEnfant;
    }

    @PutMapping("/modifier/{id}")
    public EnfantModele modifierUnEnfant(@PathVariable long id, @RequestBody EnfantModele data){
        Optional<EnfantModele>  unEnfant = enfantInterfaces.findById(id);
        if(unEnfant.isPresent()){
            EnfantModele enfant = unEnfant.get();
           // Met à jour les champs que tu veux modifier
        enfant.setNom(data.getNom());
        enfant.setPrenom(data.getPrenom());
        enfant.setDateNaissance(data.getDateNaissance());
        enfant.setSexe(data.getSexe());
        enfant.setAdresse(data.getAdresse());
        enfant.setTelephone(data.getTelephone());
        enfant.setEmail(data.getEmail());
        enfant.setNomParent(data.getNomParent());
        enfant.setPrenomParent(data.getPrenomParent());
        enfant.setDateInscription(data.getDateInscription());
        enfant.setDateIntervention(data.getDateIntervention());
        enfant.setCommentaire(data.getCommentaire());

        EnfantModele modifier = enfantInterfaces.save(enfant);
          return modifier;
        }else{
            EnfantModele modifier = null;
            return modifier;
        }
    }

    @DeleteMapping("/supprimer/{id}")
    public ResponseEntity<String> supprimerUnEnfant(@PathVariable Long id){
        Optional<EnfantModele> unEnfant = enfantInterfaces.findById(id);
        if(unEnfant.isPresent()){
            enfantInterfaces.deleteById(id);
            return ResponseEntity.ok("Supprimer avec succès");
        }else{
          
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Enfant non trouvé");
        }
    }
}