package com.yourcompany.rum.repository;

import com.yourcompany.rum.entity.LogEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogRepository extends JpaRepository<LogEntry, Long> {
}


