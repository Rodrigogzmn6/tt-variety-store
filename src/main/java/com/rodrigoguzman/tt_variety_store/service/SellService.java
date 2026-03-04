package com.rodrigoguzman.tt_variety_store.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rodrigoguzman.tt_variety_store.dto.ProductDTO;
import com.rodrigoguzman.tt_variety_store.dto.SellDTO;
import com.rodrigoguzman.tt_variety_store.dto.GreatestSellDTO;
import com.rodrigoguzman.tt_variety_store.exception.ResourceNotFoundException;
import com.rodrigoguzman.tt_variety_store.mapper.Mapper;
import com.rodrigoguzman.tt_variety_store.model.Client;
import com.rodrigoguzman.tt_variety_store.model.DaySells;
import com.rodrigoguzman.tt_variety_store.model.Product;
import com.rodrigoguzman.tt_variety_store.model.Sell;
import com.rodrigoguzman.tt_variety_store.model.SellDetail;
import com.rodrigoguzman.tt_variety_store.repository.IClientRepository;
import com.rodrigoguzman.tt_variety_store.repository.IProductRepository;
import com.rodrigoguzman.tt_variety_store.repository.ISellRepository;

@Service
public class SellService implements ISellService {
    @Autowired
    ISellRepository sellRepository;

    @Autowired
    IProductRepository productRepository;

    @Autowired
    IClientRepository clientRepository;

    @Override
    public SellDTO createSell(SellDTO sellDTO) {
        if (sellDTO.getSellsDetails() == null || sellDTO.getSellsDetails().isEmpty())
            throw new RuntimeException("You must provide a sells list");

        if (sellDTO.getClientId() == null)
            throw new RuntimeException("You must provide a valid client id");

        Client client = clientRepository.findById(sellDTO.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No client found with id: " + sellDTO.getClientId()));

        List<SellDetail> sellsDetails = new ArrayList<SellDetail>();

        Double total = 0.0;

        for (var sellDetail : sellDTO.getSellsDetails()) {
            Product product = productRepository.findById(sellDetail.getProduct().getId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "No product found with id: " + sellDetail.getProduct().getId()));

            if (sellDetail.getQuantity() > product.getAvailableQuantity())
                throw new RuntimeException("There are no enough available items");

            SellDetail newSellDetail = SellDetail.builder()
                    .quantity(sellDetail.getQuantity())
                    .product(product)
                    .build();

            sellsDetails.add(newSellDetail);

            product.setAvailableQuantity(product.getAvailableQuantity() - sellDetail.getQuantity());
            productRepository.save(product);

            total = total + sellDetail.getQuantity() * product.getPrice();
        }

        Sell newSell = Sell.builder()
                .date(sellDTO.getDate())
                .total(total)
                .client(client)
                .sellsDetails(sellsDetails)
                .build();

        sellsDetails.forEach(sellDetail -> sellDetail.setSell(newSell));

        return Mapper.toDTO(sellRepository.save(newSell));
    }

    @Override
    public List<SellDTO> getAllSells() {
        return sellRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public SellDTO getSellById(Long id) {
        return Mapper.toDTO(sellRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sell not found with id: " + id)));
    }

    @Override
    public SellDTO updateSell(Long id, SellDTO sell) {
        Sell existingSell = sellRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No sell found with id: " + id));

        if (sell.getClientId() != null)
            existingSell.setClient(clientRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("No client found with id: " + id)));

        if (sell.getDate() != null)
            existingSell.setDate(sell.getDate());

        if (sell.getSellsDetails() != null)
            throw new RuntimeException("You cannot update the sells details");

        return Mapper.toDTO(sellRepository.save(existingSell));
    }

    @Override
    public void deleteSell(Long id) {
        sellRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Sell not found with id: " + id));

        sellRepository.deleteById(id);
    }

    @Override
    public List<ProductDTO> getProductsBySellId(Long id) {
        Sell sell = sellRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sell not found with id: " + id));

        List<SellDetail> sellsDetails = sell.getSellsDetails();

        return sellsDetails.stream().map(SellDetail::getProduct).map(Mapper::toDTO).toList();
    }

    @Override
    public DaySells getDaySells(LocalDate date) {
        List<Sell> daySells = sellRepository.findAllByDate(date);

        Integer totalSells = daySells.size();
        Double totalSellsAmount = daySells.stream().map(Sell::getTotal).reduce(0.0, Double::sum);
        return DaySells.builder()
                .totalSellsAmount(totalSellsAmount)
                .totalSells(totalSells)
                .build();
    }

    @Override
    public GreatestSellDTO getGreatestSell() {
        Sell maxTotalSell = sellRepository.findTopByOrderByTotalDesc();

        return GreatestSellDTO.builder()
                .sellId(maxTotalSell.getId())
                .total(maxTotalSell.getTotal())
                .totalProducts(
                        maxTotalSell.getSellsDetails().stream().map(SellDetail::getQuantity).reduce(0.0, Double::sum))
                .clientName(maxTotalSell.getClient().getName())
                .clientLastName(maxTotalSell.getClient().getLastName())
                .build();
    }
}
