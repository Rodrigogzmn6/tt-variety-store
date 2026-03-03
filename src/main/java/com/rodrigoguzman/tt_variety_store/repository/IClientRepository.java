package com.rodrigoguzman.tt_variety_store.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rodrigoguzman.tt_variety_store.model.Client;

@Repository
public interface IClientRepository extends JpaRepository<Client, Long> {
}