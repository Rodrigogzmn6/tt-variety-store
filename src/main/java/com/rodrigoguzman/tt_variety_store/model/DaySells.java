package com.rodrigoguzman.tt_variety_store.model;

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
public class DaySells {
    private Double totalSellsAmount;
    private Integer totalSells;
}
