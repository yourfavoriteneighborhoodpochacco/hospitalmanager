package com.yourfavoriteneighborhoodpochacco.hospital_system.service;

import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.Room;
import com.yourfavoriteneighborhoodpochacco.hospital_system.repository.RoomRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository repository;

    public RoomService(RoomRepository repository){
        this.repository = repository;
    }

    public List<Room> getAllRooms(){
        return repository.findAll();
    }

    public Room saveRoom(Room room){
        return repository.save(room);
    }

    public Room getRoomById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
    }

    public void deleteRoom(Long id) {
        repository.deleteById(id);
    }
}
