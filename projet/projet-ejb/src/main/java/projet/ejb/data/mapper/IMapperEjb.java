package projet.ejb.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


import projet.commun.dto.DtoUtilisateur;
import projet.commun.dto.DtoParcelle;
import projet.ejb.data.Utilisateur;
import projet.ejb.data.Parcelle;
import projet.commun.dto.DtoReservation;
import projet.ejb.data.Reservation;
 
@Mapper( componentModel = "cdi" )
public interface IMapperEjb {  
	
	
	
	// Compte
	
	//Compte map( DtoCompte source );
	
	//DtoCompte map( Compte source );
	
	   // Utilisateur
    Utilisateur map(DtoUtilisateur source);

    DtoUtilisateur map(Utilisateur source);
    
    
    Parcelle map(DtoParcelle source);

    DtoParcelle map(Parcelle source);
    
    
    Reservation map(DtoReservation source);

    DtoReservation map(Reservation source);
    
    
    
	
}
