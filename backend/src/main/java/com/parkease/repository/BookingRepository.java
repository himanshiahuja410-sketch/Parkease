package com.parkease.repository;
import com.parkease.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.Query; import org.springframework.data.repository.query.Param; import java.time.LocalDateTime; import java.util.*;
public interface BookingRepository extends JpaRepository<Booking,Long> {
 List<Booking> findByUserIdOrderByCreatedAtDesc(Long userId);
 @Query("select count(b)>0 from Booking b where b.slot.id=:slotId and b.status in (com.parkease.entity.BookingStatus.PENDING, com.parkease.entity.BookingStatus.APPROVED) and b.startTime < :endTime and b.endTime > :startTime")
 boolean hasOverlap(@Param("slotId") Long slotId,@Param("startTime") LocalDateTime startTime,@Param("endTime") LocalDateTime endTime);
 List<Booking> findByStatusOrderByCreatedAtAsc(BookingStatus status);
}
