package com.rodrigoguzman.tt_variety_store.service;

import java.time.LocalDate;
import java.util.List;

import com.rodrigoguzman.tt_variety_store.dto.ProductDTO;
import com.rodrigoguzman.tt_variety_store.dto.SellDTO;
import com.rodrigoguzman.tt_variety_store.dto.GreatestSellDTO;
import com.rodrigoguzman.tt_variety_store.model.DaySells;

public interface ISellService {
    SellDTO createSell(SellDTO sell);

    List<SellDTO> getAllSells();

    SellDTO getSellById(Long id);

    SellDTO updateSell(Long id, SellDTO sell);

    void deleteSell(Long id);

    List<ProductDTO> getProductsBySellId(Long id);

    DaySells getDaySells(LocalDate date);

    GreatestSellDTO getGreatestSell();
}
