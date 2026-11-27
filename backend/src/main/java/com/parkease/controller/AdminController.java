package com.parkease.controller;
import com.parkease.entity.*; import com.parkease.repository.*; import com.parkease.service.BookingService; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/admin")
public class AdminController {
 private final BookingRepository bookings; private final BookingService service; private final LocationRepository locations; private final SlotRepository slots;
 public AdminController(BookingRepository b,BookingService s,LocationRepository l,SlotRepository p){bookings=b;service=s;locations=l;slots=p;}
 @GetMapping("/bookings/pending") public List<Map<String,Object>> pending(){return bookings.findByStatusOrderByCreatedAtAsc(BookingStatus.PENDING).stream().map(this::view).toList();}
 @PutMapping("/bookings/{id}/approve") public Map<String,Object> approve(@PathVariable Long id){return view(service.adminStatus(id,BookingStatus.APPROVED));}
 @PutMapping("/bookings/{id}/reject") public Map<String,Object> reject(@PathVariable Long id){return view(service.adminStatus(id,BookingStatus.CANCELLED));}
 @GetMapping("/stats") public Map<String,Object> stats(){long total=bookings.count();long pending=bookings.findByStatusOrderByCreatedAtAsc(BookingStatus.PENDING).size();int totalSlots=slots.findAll().size();return Map.of("totalBookings",total,"pendingBookings",pending,"totalSlots",totalSlots,"locations",locations.count());}
 private Map<String,Object> view(Booking b){return Map.of("id",b.getId(),"userName",b.getUser().getName(),"email",b.getUser().getEmail(),"location",b.getSlot().getLocation().getName(),"slotNumber",b.getSlot().getSlotNumber(),"startTime",b.getStartTime(),"endTime",b.getEndTime(),"amount",b.getAmount(),"status",b.getStatus().name());}
}
