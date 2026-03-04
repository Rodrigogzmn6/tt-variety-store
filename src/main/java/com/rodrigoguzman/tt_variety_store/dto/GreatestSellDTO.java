package com.rodrigoguzman.tt_variety_store.dto;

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
public class GreatestSellDTO {
    private Long sellId;
    private Double total, totalProducts;
    private String clientName, clientLastName;
}
