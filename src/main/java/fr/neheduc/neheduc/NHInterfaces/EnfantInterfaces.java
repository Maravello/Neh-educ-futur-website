package fr.neheduc.neheduc.NHInterfaces;
import fr.neheduc.neheduc.NHModele.EnfantModele;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public interface EnfantInterfaces extends JpaRepository<EnfantModele, Long>  {

    List<EnfantModele> findByNomParent(String nom);
    List<EnfantModele> findByPrenom(String Nom);

}
