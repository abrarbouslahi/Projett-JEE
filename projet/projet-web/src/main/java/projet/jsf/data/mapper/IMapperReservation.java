package projet.jsf.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import projet.commun.dto.DtoReservation;

import projet.jsf.data.Reservation;
@Mapper( componentModel = "cdi" )
public interface IMapperReservation  {
	Reservation    map( DtoReservation source );
	
	DtoReservation map( Reservation source );
	
	Reservation duplicate( Reservation source );

	Reservation update( @MappingTarget Reservation target, Reservation source );


	}

