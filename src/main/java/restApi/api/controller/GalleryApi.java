package restApi.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import restApi.api.dto.GalleryDto;
import restApi.api.service.GalleryService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/gallery")
public class GalleryApi {
    private final GalleryService galleryService;
    @GetMapping
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(galleryService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id){
        return new ResponseEntity<>(galleryService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addGallery(@RequestBody GalleryDto galleryDto){
        galleryService.addGallery(galleryDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGallery(@PathVariable(name = "id") Long id,
                                        @RequestBody GalleryDto galleryDto){
        galleryService.updateGallery(id, galleryDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGallery(@PathVariable(name = "id") Long id){
        galleryService.deleteGallery(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
