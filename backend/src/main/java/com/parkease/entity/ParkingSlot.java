package com.parkease.entity;
import jakarta.persistence.*;
@Entity @Table(name="parking_slots", uniqueConstraints=@UniqueConstraint(columnNames={"location_id","slot_number"}))
public class ParkingSlot {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false, fetch=FetchType.LAZY) @JoinColumn(name="location_id") private ParkingLocation location;
 @Column(name="slot_number",nullable=false) private String slotNumber;
 @Column(nullable=false) private boolean active=true;
 protected ParkingSlot() {}
 public ParkingSlot(ParkingLocation location,String slotNumber){this.location=location;this.slotNumber=slotNumber;}
 public Long getId(){return id;} public ParkingLocation getLocation(){return location;} public String getSlotNumber(){return slotNumber;} public boolean isActive(){return active;}
}
