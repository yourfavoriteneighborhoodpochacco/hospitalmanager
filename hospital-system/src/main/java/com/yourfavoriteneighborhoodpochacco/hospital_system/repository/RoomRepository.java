package com.yourfavoriteneighborhoodpochacco.hospital_system.repository;

import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long>{}