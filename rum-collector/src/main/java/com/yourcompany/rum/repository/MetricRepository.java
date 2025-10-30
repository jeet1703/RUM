package com.yourcompany.rum.repository;

import com.yourcompany.rum.entity.MetricEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MetricRepository extends JpaRepository<MetricEntry, Long> {
}


