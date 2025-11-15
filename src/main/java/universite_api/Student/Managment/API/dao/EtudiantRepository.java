package universite_api.Student.Managment.API.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import universite_api.Student.Managment.API.model.Etudiant;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long>{
    
    // @Query("Select * from etudiant")
    // List<Etudiant> listEtudaiant();

}
