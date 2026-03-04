package com.rodrigoguzman.tt_variety_store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rodrigoguzman.tt_variety_store.model.Sell;
import java.util.List;
import java.time.LocalDate;

@Repository
public interface ISellRepository extends JpaRepository<Sell, Long> {
    List<Sell> findAllByDate(LocalDate date);

    Sell findTopByOrderByTotalDesc();
}