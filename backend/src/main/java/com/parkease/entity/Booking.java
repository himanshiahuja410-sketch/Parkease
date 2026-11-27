package com.parkease.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private User user;
 @ManyToOne(optional=false) private ParkingSlot slot;
 @Column(nullable=false) private LocalDateTime startTime;
 @Column(nullable=false) private LocalDateTime endTime;
 @Column(nullable=false) private double amount;
 @Enumerated(EnumType.STRING) @Column(nullable=false) private BookingStatus status=BookingStatus.PENDING;
 @Column(nullable=false) private LocalDateTime createdAt=LocalDateTime.now();
 protected Booking() {}
 public Booking(User user,ParkingSlot slot,LocalDateTime startTime,LocalDateTime endTime,double amount){this.user=user;this.slot=slot;this.startTime=startTime;this.endTime=endTime;this.amount=amount;}
 public Long getId(){return id;} public User getUser(){return user;} public ParkingSlot getSlot(){return slot;}
 public LocalDateTime getStartTime(){return startTime;} public LocalDateTime getEndTime(){return endTime;}
 public double getAmount(){return amount;} public BookingStatus getStatus(){return status;} public LocalDateTime getCreatedAt(){return createdAt;}
 public void setStatus(BookingStatus status){this.status=status;}
}
