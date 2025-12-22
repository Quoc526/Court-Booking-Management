package com.example.booking.dto;

import com.example.booking.entity.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingDTO {

    private Long id;
    private Long userId;
    private LocalDateTime bookingDate;
    private BookingStatus status;
    private String notes;
}
