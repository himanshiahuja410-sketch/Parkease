package com.parkease.repository;
import com.parkease.entity.ParkingLocation; import org.springframework.data.jpa.repository.JpaRepository;
public interface LocationRepository extends JpaRepository<ParkingLocation,Long> {}
