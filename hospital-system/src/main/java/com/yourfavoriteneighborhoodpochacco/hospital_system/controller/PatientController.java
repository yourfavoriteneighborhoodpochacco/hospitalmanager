package com.yourfavoriteneighborhoodpochacco.hospital_system.controller;

import com.yourfavoriteneighborhoodpochacco.hospital_system.entity.Patient;
import com.yourfavoriteneighborhoodpochacco.hospital_system.service.PatientService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController{
    private final PatientService service;

    public PatientController(PatientService service){
        this.service = service;
    }
    @GetMapping               // GET /patients
    public List<Patient> getAllPatients() {
        return service.getAllPatients();
    }

    @PostMapping              // POST /patients
    public Patient addPatient(@RequestBody Patient patient) {
        return service.savePatient(patient);
    }

    @GetMapping("/{id}")      // GET /patients/123
    public Patient getPatientById(@PathVariable Long id) {
        return service.getPatientById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> updatePatient(
            @PathVariable Long id,
            @RequestBody Patient updatedPatient) {
        Patient patient = service.getPatientById(id);  // throw exception if not found
        patient.setName(updatedPatient.getName());
        patient.setAge(updatedPatient.getAge());
        // other fields
        service.savePatient(patient);
        return ResponseEntity.ok(patient);
    }

    @DeleteMapping("/{id}")   // DELETE /patients/123
    public void deletePatient(@PathVariable Long id) {
        service.deletePatient(id);
    }
}
