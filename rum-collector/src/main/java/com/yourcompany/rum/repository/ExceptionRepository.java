package com.yourcompany.rum.repository;

import com.yourcompany.rum.entity.ExceptionEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExceptionRepository extends JpaRepository<ExceptionEntry, Long> {
}


