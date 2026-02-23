package de.benjaminmaiwald.insurancepricing.produkte.hausrat;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HausratProduktRepository extends JpaRepository<HausratProduktEntity, Long> {}
