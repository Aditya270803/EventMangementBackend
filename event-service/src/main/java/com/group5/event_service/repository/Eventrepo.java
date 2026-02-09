package com.group5.event_service.repository;

import com.group5.event_service.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Eventrepo extends JpaRepository<Event,Integer> {


}
