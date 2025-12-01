package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.dto.GalleryDto;
import restApi.api.model.Gallery;

import java.util.List;

@Mapper(componentModel = "spring")
public interface GalleryMapper {
    GalleryDto toDto(Gallery gallery);
    Gallery toEntity(GalleryDto galleryDto);
    List<GalleryDto> toDtoList(List<Gallery> galleryList);

}
