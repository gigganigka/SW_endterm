package restApi.api.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CustomerDto {
    private int id;
    private String name;
    private String email;
}
