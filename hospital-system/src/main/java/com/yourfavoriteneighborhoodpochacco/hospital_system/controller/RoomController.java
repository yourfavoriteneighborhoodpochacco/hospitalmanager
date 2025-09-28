package com.yourfavoriteneighborhoodpochacco.hospital_system.controller;

import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.Patient;
import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.Room;
import com.yourfavoriteneighborhoodpochacco.hospital_system.service.RoomService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService service;

    public RoomController(RoomService service){
        this.service = service;
    }
    @GetMapping               // GET /rooms
    public List<Room> getAllRooms() {
        return service.getAllRooms();
    }

    @PostMapping              // POST /rooms
    public Room addRoom(@RequestBody Room room) {
        return service.saveRoom(room);
    }

    @GetMapping("/{id}")      // GET /rooms/123
    public Room getRoomById(@PathVariable Long id) {
        return service.getRoomById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(
            @PathVariable Long id,
            @RequestBody Patient updatedRoom) {
        Room room = service.getRoomById(id);  // throw exception if not found
        room.setRoomNumber(updatedRoom.getName());
        // other fields
        service.saveRoom(room);
        return ResponseEntity.ok(room);
    }

    @DeleteMapping("/{id}")   // DELETE /rooms/123
    public void deleteRoom(@PathVariable Long id) {
        service.deleteRoom(id);
    }
}