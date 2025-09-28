package com.yourfavoriteneighborhoodpochacco.hospital_system.repository;

import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.InventoryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryItem, Long>{}