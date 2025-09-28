package com.yourfavoriteneighborhoodpochacco.hospital_system.controller;

import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.InventoryItem;
import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.Patient;
import com.yourfavoriteneighborhoodpochacco.hospital_system.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController{
    private final InventoryService service;

    public InventoryController(InventoryService service){
        this.service = service;
    }
    @GetMapping               // GET /inventory
    public List<InventoryItem> getAllInventory() {
        return service.getAllItems();
    }
    @PostMapping              // POST /inventory
    public InventoryItem addInventory(@RequestBody InventoryItem item) {
        return service.saveItem(item);
    }

    @GetMapping("/{id}")      // GET /inventory/123
    public InventoryItem getInventoryById(@PathVariable Long id) {
        return service.getItemById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<InventoryItem> updateInventory(
            @PathVariable Long id,
            @RequestBody InventoryItem updatedInventory) {
        InventoryItem item = service.getItemById(id);  // throw exception if not found
        item.setName(updatedInventory.getName());
        // other fields
        service.saveItem(item);
        return ResponseEntity.ok(item);
    }

    @DeleteMapping("/{id}")   // DELETE /inventory/123
    public void deleteInventory(@PathVariable Long id) {
        service.deleteItem(id);
    }
}