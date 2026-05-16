package com.carol22.demo.domain.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.carol22.demo.model.YogurtBatch;
import com.carol22.demo.model.YogurtBatch.BatchStatus;

public interface YogurtBatchRepository extends JpaRepository<YogurtBatch, Long> {
    
    List<YogurtBatch> findByStatus(BatchStatus status);
    
    List<YogurtBatch> findByRecipeId(Long recipeId);
    
    @Query("SELECT yb FROM YogurtBatch yb WHERE yb.status = :status AND yb.createdAt BETWEEN :startDate AND :endDate")
    List<YogurtBatch> findByStatusAndDateRange(
        @Param("status") BatchStatus status, 
        @Param("startDate") LocalDateTime startDate, 
        @Param("endDate") LocalDateTime endDate
    );
    
    @Query("SELECT yb FROM YogurtBatch yb WHERE yb.batchCode LIKE %:code%")
    List<YogurtBatch> searchByBatchCode(@Param("code") String code);
    
    long countByStatus(BatchStatus status); 
}