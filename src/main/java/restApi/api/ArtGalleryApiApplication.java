package restApi.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "restApi.api")
public class ArtGalleryApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArtGalleryApiApplication.class, args);
    }
}
