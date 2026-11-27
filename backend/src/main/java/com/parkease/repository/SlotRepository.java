package com.parkease.repository;
import com.parkease.entity.ParkingSlot; import org.springframework.data.jpa.repository.JpaRepository; import java.util.*;
public interface SlotRepository extends JpaRepository<ParkingSlot,Long> { List<ParkingSlot> findByLocationIdAndActiveTrue(Long locationId); Optional<ParkingSlot> findByIdAndActiveTrue(Long id); boolean existsByLocationIdAndSlotNumber(Long locationId,String slotNumber); }
