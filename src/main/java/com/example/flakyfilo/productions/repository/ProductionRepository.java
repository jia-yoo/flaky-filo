package com.example.flakyfilo.productions.repository;

import com.example.flakyfilo.productions.entity.Production;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ProductionRepository extends JpaRepository<Production, Long> {

    boolean existsByProductIdAndProductionDate(Long productId, LocalDate date);

    @Query("SELECT p FROM Production p JOIN FETCH p.product WHERE p.productionDate = :date")
    List<Production> findAllByProductionDate(@Param("date") LocalDate date);
}
