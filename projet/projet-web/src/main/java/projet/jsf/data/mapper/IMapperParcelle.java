package projet.jsf.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import projet.commun.dto.DtoParcelle;
import projet.jsf.data.Parcelle;

@Mapper(componentModel = "cdi")
public interface IMapperParcelle {

    //-------
    // Parcelle
    //-------

    // Conversion Dto → JSF
    Parcelle map(DtoParcelle source);

    // Conversion JSF → Dto
    DtoParcelle map(Parcelle source);

    // Créer une copie d’un objet JSF
    Parcelle duplicate(Parcelle source);

    // Mettre à jour un objet JSF existant avec les valeurs d’un autre
    Parcelle update(@MappingTarget Parcelle target, Parcelle source);
}
