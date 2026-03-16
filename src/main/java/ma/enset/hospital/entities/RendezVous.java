package ma.enset.hospital.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor //@Builder
public class RendezVous {
    @id @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private Long id ;
    private Date date ;
    private StatutRDV status;

    @ManyToOne
    private ma.enset.hospitalapp.entities.Patient patient;
    @ManyToOne
    private Medecin medcin ;

}
