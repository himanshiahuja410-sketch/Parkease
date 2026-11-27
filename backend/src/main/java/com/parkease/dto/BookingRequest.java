package com.parkease.dto;
import jakarta.validation.constraints.NotNull; import java.time.LocalDateTime;
public record BookingRequest(@NotNull Long slotId,@NotNull LocalDateTime startTime,@NotNull LocalDateTime endTime) {}
