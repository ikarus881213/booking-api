package com.sports.booking_api.dto;

import com.sports.booking_api.entity.SportType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateCourtRequest {
    @NotBlank
    private String name;
    @NotNull
    private SportType sportType;
    @NotNull
    @Positive
    @Digits(integer =8, fraction = 2)
    private BigDecimal pricePerHour;
}
