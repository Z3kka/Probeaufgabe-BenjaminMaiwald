package de.benjaminmaiwald.insurancepricing.common.versicherungsnehmer;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VersicherungsnehmerRepository
    extends JpaRepository<VersicherungsnehmerEntity, Long> {}
