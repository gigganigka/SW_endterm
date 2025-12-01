package restApi.api.mapper;

import org.mapstruct.Mapper;
import restApi.api.dto.BookingDto;
import restApi.api.model.Booking;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    BookingDto toDto(Booking booking);
    Booking toEntity(BookingDto bookingDto);
    List<BookingDto> toDtoList(List<Booking> bookingList);
}
