package restApi.api.service;

import org.springframework.stereotype.Service;
import restApi.api.dto.BookingDto;
import restApi.api.model.Booking;
import lombok.RequiredArgsConstructor;
import restApi.api.repository.BookingRepository;
import restApi.api.mapper.BookingMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;

    public List<BookingDto> getAll() {
        return bookingMapper.toDtoList(bookingRepository.findAll());
    }

    public BookingDto getById(Long id) {
        return bookingRepository.findById(id)
                .map(bookingMapper::toDto)
                .orElse(null);
    }

    public void addBooking(BookingDto bookingDto) {
        Booking booking = bookingMapper.toEntity(bookingDto);
        bookingRepository.save(booking);
    }

    public void updateBooking(Long id, BookingDto bookingDto) {
        Booking updateBooking = bookingRepository.findById(id).orElse(null);

        if (updateBooking != null) {
            updateBooking.setTickets(bookingDto.getTickets());
            updateBooking.setPrice(bookingDto.getPrice());

            bookingRepository.save(updateBooking);
        }
    }
        public void deleteBooking (Long id){
            bookingRepository.deleteById(id);
        }
    }