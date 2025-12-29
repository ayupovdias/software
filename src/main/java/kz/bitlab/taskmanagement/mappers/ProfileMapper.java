package kz.bitlab.taskmanagement.mappers;

import kz.bitlab.taskmanagement.dto.ProfileDTO;
import kz.bitlab.taskmanagement.dto.shortDto.ProfileShortDTO;
import kz.bitlab.taskmanagement.models.Profile;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileDTO toDTO(Profile profile);
    ProfileShortDTO toShortDTO(Profile profile);
    Profile toEntity(ProfileDTO profileDTO);

    List<ProfileDTO> toDTOList(List<Profile> profiles);
    List<ProfileShortDTO> toShortDTOList(List<Profile> profiles);
}
