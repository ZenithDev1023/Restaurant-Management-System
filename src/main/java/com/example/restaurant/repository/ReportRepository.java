package com.example.restaurant.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.restaurant.model.entity.TableEntity;



@Repository
public interface ReportRepository extends JpaRepository<TableEntity, Long> {
    
    Optional<TableEntity> findByTableNumber(int tableNumber);

    boolean existsByTableNumber(int tableNumber);

    void deleteByTableNumber(int tableNumber);
}
