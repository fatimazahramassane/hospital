package ma.enset.hospital.entities;

import java.util.Date;

public class RendezVous {
    private Long id ;
    private Date date ;
    private StatutRDV status;

    private ma.enset.hospitalapp.entities.Patient patient;
    private Medecin medcin ;

}
