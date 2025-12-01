package restApi.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import restApi.api.dto.BookingDto;
import restApi.api.service.BookingService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/booking")
public class BookingApi {
    private final BookingService bookingService;

    @GetMapping
    public ResponseEntity<?> getall(){
        return new ResponseEntity<>(bookingService.getAll(), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id) {
        return new ResponseEntity<>(bookingService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addBooking(@RequestBody BookingDto bookingDto) {
        bookingService.addBooking(bookingDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBooking(@PathVariable(name = "id") Long id, @RequestBody BookingDto bookingDto) {
        bookingService.updateBooking(id, bookingDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBooking(@PathVariable(name = "id") Long id) {
        bookingService.deleteBooking(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
