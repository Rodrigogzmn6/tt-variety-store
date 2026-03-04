package com.rodrigoguzman.tt_variety_store.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rodrigoguzman.tt_variety_store.dto.GreatestSellDTO;
import com.rodrigoguzman.tt_variety_store.dto.ProductDTO;
import com.rodrigoguzman.tt_variety_store.dto.SellDTO;
import com.rodrigoguzman.tt_variety_store.model.DaySells;
import com.rodrigoguzman.tt_variety_store.service.ISellService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/sells")
public class SellController {
    @Autowired
    ISellService sellService;

    @PostMapping
    public ResponseEntity<SellDTO> createSell(@RequestBody SellDTO sell) {
        return ResponseEntity.ok(sellService.createSell(sell));
    }

    @GetMapping
    public ResponseEntity<List<SellDTO>> getAllSells() {
        return ResponseEntity.ok(sellService.getAllSells());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SellDTO> getSellById(@PathVariable Long id) {
        return ResponseEntity.ok(sellService.getSellById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SellDTO> updateSell(@PathVariable Long id, @RequestBody SellDTO sell) {
        return ResponseEntity.ok(sellService.updateSell(id, sell));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSell(@PathVariable Long id) {
        sellService.deleteSell(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<List<ProductDTO>> getSellProducts(@PathVariable Long id) {
        return ResponseEntity.ok(sellService.getProductsBySellId(id));
    }

    @GetMapping("/day/{sellDate}")
    public ResponseEntity<DaySells> getDaySellTotals(@PathVariable LocalDate sellDate) {
        return ResponseEntity.ok(sellService.getDaySells(sellDate));
    }

    @GetMapping("/greatest-sell")
    public ResponseEntity<GreatestSellDTO> getGreatestSell() {
        return ResponseEntity.ok(sellService.getGreatestSell());
    }
}
