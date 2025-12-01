package restApi.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "t_gallery")
public class Gallery {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String author;

    private int year;


    @ManyToMany(mappedBy = "gallery",  fetch = FetchType.LAZY)
    @JsonIgnore
    @Builder.Default
    private Set<Booking> bookings = new HashSet<>();
}
