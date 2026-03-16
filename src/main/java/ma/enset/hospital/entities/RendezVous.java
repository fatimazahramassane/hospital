package ma.enset.hospital.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import java.util.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor //@Builder
@Entity
public class RendezVous {
    @Id @GeneratedValue ( strategy = GenerationType.IDENTITY)
    private Long id ;
    private Date date ;
    @Enumerated(EnumType.STRING)
    private StatutRDV status;

    @ManyToOne
    private Patient patient;
    @ManyToOne
    private Medecin medcin ;
    @OneToOne(mappedBy = "rendezVous")
    private Consultation consultation;

}
