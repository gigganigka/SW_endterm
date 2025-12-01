package restApi.api.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class BookingDto{
    private int id;
    private int tickets;
    private double price;
}
