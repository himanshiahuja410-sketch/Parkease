package com.parkease.service;
import com.parkease.dto.BookingRequest; import com.parkease.entity.*; import com.parkease.repository.*; import org.springframework.http.HttpStatus; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import org.springframework.web.server.ResponseStatusException; import java.time.*; import java.util.*;
@Service
public class BookingService {
 private final BookingRepository bookings; private final SlotRepository slots; private final UserRepository users;
 public BookingService(BookingRepository b,SlotRepository s,UserRepository u){bookings=b;slots=s;users=u;}
 @Transactional public Booking create(String email,BookingRequest r){
  if(!r.endTime().isAfter(r.startTime()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"End time must be after start time");
  if(r.startTime().isBefore(LocalDateTime.now()))throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Start time cannot be in the past");
  ParkingSlot slot=slots.findByIdAndActiveTrue(r.slotId()).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Parking slot not found"));
  if(bookings.hasOverlap(slot.getId(),r.startTime(),r.endTime()))throw new ResponseStatusException(HttpStatus.CONFLICT,"This slot is already booked for that time");
  User user=users.findByEmail(email).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED));
  long minutes=Duration.between(r.startTime(),r.endTime()).toMinutes();double amount=Math.ceil(minutes/60.0)*slot.getLocation().getPricePerHour();
  return bookings.save(new Booking(user,slot,r.startTime(),r.endTime(),amount));
 }
 public List<Booking> mine(String email){User u=users.findByEmail(email).orElseThrow();return bookings.findByUserIdOrderByCreatedAtDesc(u.getId());}
 @Transactional public Booking cancel(String email,Long id){Booking b=bookings.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found"));if(!b.getUser().getEmail().equals(email))throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Not your booking");if(b.getStatus()==BookingStatus.CANCELLED||b.getStatus()==BookingStatus.COMPLETED)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Booking cannot be cancelled");b.setStatus(BookingStatus.CANCELLED);return b;}
 @Transactional public Booking adminStatus(Long id,BookingStatus status){Booking b=bookings.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found"));b.setStatus(status);return b;}
}
