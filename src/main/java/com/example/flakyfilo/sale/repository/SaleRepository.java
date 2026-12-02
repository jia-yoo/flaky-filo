package com.example.flakyfilo.sale.repository;

import com.example.flakyfilo.sale.enums.SaleChannel;
import com.example.flakyfilo.sale.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    boolean existsByProductIdAndSaleDateAndChannel (Long productId, LocalDate saleDate, SaleChannel channel);

    @Query("SELECT s from Sale s join fetch s.product WHERE s.saleDate = :saleDate")
    List<Sale> findAllBySaleDate (@Param("saleDate") LocalDate saleDate);

    @Query("SELECT s from Sale s join fetch s.product WHERE s.saleDate = :saleDate and s.channel = :channel")
    List<Sale> findAllBySaleDateAndChannel (@Param("saleDate") LocalDate saleDate, @Param("channel") SaleChannel channel);
}
