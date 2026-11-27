package com.parkease.entity;
import jakarta.persistence.*;
@Entity @Table(name="parking_locations")
public class ParkingLocation {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private String address;
 @Column(nullable=false) private double pricePerHour;
 @Column(nullable=false) private int totalSlots;
 private String openingHours="Open 24/7";
 protected ParkingLocation() {}
 public ParkingLocation(String name,String address,double pricePerHour,int totalSlots,String openingHours){this.name=name;this.address=address;this.pricePerHour=pricePerHour;this.totalSlots=totalSlots;this.openingHours=openingHours;}
 public Long getId(){return id;} public String getName(){return name;} public String getAddress(){return address;}
 public double getPricePerHour(){return pricePerHour;} public int getTotalSlots(){return totalSlots;} public String getOpeningHours(){return openingHours;}
}
