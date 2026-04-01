package ma.enset.hospital;

import ma.enset.hospital.entities.*;
import ma.enset.hospital.repositories.ConsultationRepository;
import ma.enset.hospital.repositories.MedcinRepository;
import ma.enset.hospital.repositories.PatientRepository;
import ma.enset.hospital.repositories.RendezVousRepository;
import ma.enset.hospital.service.HospitalService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.stream.Stream;

@SpringBootApplication
public class HospitalApplication  {

	public static void main(String[] args) {
		SpringApplication.run(HospitalApplication.class, args);

	}
	@Bean
	CommandLineRunner start(HospitalService hospitalService
							,PatientRepository patientRepository,
							MedcinRepository medcinRepository,
							RendezVousRepository rendezVousRepository
							) {
          return args ->
		  {   Stream.of("Mohamed","Hassan","najat")
				  .forEach(name->
			  //PatientRepository.save(new Patient(null,"Hassan",new Date(),false, null));
				  {
					  Patient patient = new Patient();
					  patient.setNom(name);
					  patient.setDateNaissance(new Date());
					  patient.setMalade(false);
					  hospitalService.savePatient(patient);
				  });
			  Stream.of("Aymen","fatimazahra","malak")
					  .forEach(name->
							  //PatientRepository.save(new Patient(null,"Hassan",new Date(),false, null));
					  {
						  Medecin medecin =new Medecin();
						  medecin.setNom(name);
						  medecin.setEmail(name+"@gmail.com");
						  medecin.setSpecialite(Math.random()>0.5?"Cardio":"Dentiste");

						  medecin.getRendezVous();
						  hospitalService.saveMedecin(medecin);
					  });

			  Patient patient =patientRepository.findById(1L).orElse(null);
			  Patient patient1 =patientRepository.findByNom("Mohamed");
			  Medecin medecin = medcinRepository.findByNom("malak");
			  RendezVous rendezVous=new RendezVous();
			  rendezVous.setDate(new Date());
			  rendezVous.setStatus(StatutRDV.PENDING);
			  rendezVous.setMedcin(medecin);
			  rendezVous.setPatient(patient);

			  RendezVous saveRDV=hospitalService.saveRDV(rendezVous);
              System.out.println(saveRDV.getId());
			  RendezVous rendezVous1=rendezVousRepository.findAll().get(0);
			  Consultation consultation =new Consultation();

			  consultation.setDateConsultation(new Date());
			  consultation.setRendezVous(rendezVous1);
			  consultation.setRapport("Rapport de la con..........");
			  hospitalService.saveConsultation(consultation);









		  };
    }

}
