package com.parkease.controller;
import com.parkease.entity.*; import com.parkease.repository.*; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/locations")
public class LocationController {
 private final LocationRepository locations; private final SlotRepository slots; private final BookingRepository bookings;
 public LocationController(LocationRepository l,SlotRepository s,BookingRepository b){locations=l;slots=s;bookings=b;}
 @GetMapping public List<Map<String,Object>> all(){return locations.findAll().stream().map(l->Map.<String,Object>of("id",l.getId(),"name",l.getName(),"address",l.getAddress(),"pricePerHour",l.getPricePerHour(),"totalSlots",l.getTotalSlots(),"openingHours",l.getOpeningHours())).toList();}
 @GetMapping("/{id}/slots") public List<Map<String,Object>> getSlots(@PathVariable Long id,@RequestParam java.time.LocalDateTime startTime,@RequestParam java.time.LocalDateTime endTime){
  return slots.findByLocationIdAndActiveTrue(id).stream().map(s->{boolean busy=bookings.hasOverlap(s.getId(),startTime,endTime);return Map.<String,Object>of("id",s.getId(),"slotNumber",s.getSlotNumber(),"available",!busy);}).toList();
 }
}
