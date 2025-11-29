package com.example.demo.entity;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Trip {
    private int id;
    private Bus bus;       // asociere
    private Driver driver; // asociere
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;

}
