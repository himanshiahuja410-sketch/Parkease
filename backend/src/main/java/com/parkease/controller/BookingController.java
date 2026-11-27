package com.parkease.controller;
import com.parkease.dto.BookingRequest; import com.parkease.entity.Booking; import com.parkease.service.BookingService; import jakarta.validation.Valid; import org.springframework.security.core.Authentication; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service; public BookingController(BookingService s){service=s;}
 @PostMapping public Map<String,Object> create(Authentication a,@Valid @RequestBody BookingRequest r){return view(service.create(a.getName(),r));}
 @GetMapping("/mine") public List<Map<String,Object>> mine(Authentication a){return service.mine(a.getName()).stream().map(this::view).toList();}
 @PutMapping("/{id}/cancel") public Map<String,Object> cancel(Authentication a,@PathVariable Long id){return view(service.cancel(a.getName(),id));}
 private Map<String,Object> view(Booking b){return Map.of("id",b.getId(),"userName",b.getUser().getName(),"location",b.getSlot().getLocation().getName(),"slotId",b.getSlot().getId(),"slotNumber",b.getSlot().getSlotNumber(),"startTime",b.getStartTime(),"endTime",b.getEndTime(),"amount",b.getAmount(),"status",b.getStatus().name());}
}
