package com.rodrigoguzman.tt_variety_store.mapper;

import java.util.Collections;
import java.util.List;

import com.rodrigoguzman.tt_variety_store.dto.ClientDTO;
import com.rodrigoguzman.tt_variety_store.dto.ProductDTO;
import com.rodrigoguzman.tt_variety_store.dto.SellDTO;
import com.rodrigoguzman.tt_variety_store.dto.SellDetailDTO;
import com.rodrigoguzman.tt_variety_store.model.Client;
import com.rodrigoguzman.tt_variety_store.model.Product;
import com.rodrigoguzman.tt_variety_store.model.Sell;
import com.rodrigoguzman.tt_variety_store.model.SellDetail;

public class Mapper {
    // Client to ClientDTO
    public static ClientDTO toDTO(Client c) {
        if (c == null)
            return null;

        List<Sell> sells = c.getSells();
        List<SellDTO> sellDTOs = (sells == null || sells.isEmpty())
                ? Collections.emptyList()
                : sells.stream().map(Mapper::toDTO).toList();

        return ClientDTO.builder()
                .name(c.getName())
                .lastName(c.getLastName())
                .documentNumber(c.getDocumentNumber())
                .sells(sellDTOs)
                .build();
    }

    // Sell to SellDTO
    public static SellDTO toDTO(Sell s) {
        if (s == null)
            return null;

        List<SellDetail> details = s.getSellsDetails();
        List<SellDetailDTO> detailDTOs = (details == null || details.isEmpty())
                ? Collections.emptyList()
                : details.stream().map(Mapper::toDTO).toList();

        return SellDTO.builder()
                .clientId(s.getClient().getId())
                .date(s.getDate())
                .total(s.getTotal())
                .sellsDetails(detailDTOs)
                .build();
    }

    // SellDetail to SellDetailDTO
    public static SellDetailDTO toDTO(SellDetail sd) {
        if (sd == null)
            return null;

        return SellDetailDTO.builder()
                .quantity(sd.getQuantity())
                .product(toDTO(sd.getProduct()))
                .build();
    }

    // Product to ProductDTO
    public static ProductDTO toDTO(Product p) {
        if (p == null)
            return null;

        return ProductDTO.builder()
                .id(p.getId())
                .name(p.getName())
                .brand(p.getBrand())
                .price(p.getPrice())
                .availableQuantity(p.getAvailableQuantity())
                .build();
    }
}
