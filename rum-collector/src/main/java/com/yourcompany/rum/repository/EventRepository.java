package com.yourcompany.rum.repository;

import com.yourcompany.rum.entity.EventEntry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<EventEntry, Long> {
}


