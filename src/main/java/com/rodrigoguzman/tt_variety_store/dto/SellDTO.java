package com.rodrigoguzman.tt_variety_store.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SellDTO {
    private Long clientId;
    private LocalDate date;
    private Double total;
    private List<SellDetailDTO> sellsDetails;
}
