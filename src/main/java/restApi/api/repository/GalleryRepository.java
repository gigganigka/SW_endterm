package restApi.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import restApi.api.model.Gallery;

@Repository
public interface GalleryRepository extends JpaRepository<Gallery, Long> {
}
