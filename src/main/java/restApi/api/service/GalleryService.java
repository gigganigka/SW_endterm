package restApi.api.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restApi.api.dto.GalleryDto;
import restApi.api.mapper.GalleryMapper;
import restApi.api.model.Gallery;
import restApi.api.repository.GalleryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GalleryService {

    private final GalleryRepository galleryRepository;
    private final GalleryMapper galleryMapper;

    public List<GalleryDto> getAll() {
        return galleryMapper.toDtoList(galleryRepository.findAll());
    }

    public GalleryDto getById(Long id) {
        return galleryRepository.findById(id)
                .map(galleryMapper::toDto)
                .orElse(null);
    }

    public void addGallery(GalleryDto galleryDto) {
        Gallery gallery = galleryMapper.toEntity(galleryDto);
        galleryRepository.save(gallery);
    }

    public void updateGallery(Long id, GalleryDto galleryDto) {
        Gallery updateGallery = galleryRepository.findById(id)
                .orElse(null);

        if (updateGallery != null) {
            updateGallery.setName(galleryDto.getName());
            updateGallery.setAuthor(galleryDto.getAuthor());
            updateGallery.setYear(galleryDto.getYear());

            galleryRepository.save(updateGallery);
        }
    }

    public void deleteGallery(Long id) {
        galleryRepository.deleteById(id);
    }
}
