package org.pm.doctorservice.controller;

import jakarta.validation.Valid;
import org.pm.doctorservice.DTO.DoctorRequestDTO;
import org.pm.doctorservice.DTO.DoctorResponseDTO;
import org.pm.doctorservice.service.DoctorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    DoctorController(DoctorService doctorService){
        this.doctorService = doctorService;
    }

    @GetMapping("/doctor-details")
    public ResponseEntity<List<DoctorResponseDTO>> getAllDoctors(){
        return ResponseEntity.ok().body(doctorService.getAllDoctors());
    }

    @GetMapping("/doctor-by-id/{id}")
    public ResponseEntity<DoctorResponseDTO> getDoctorById(@PathVariable Long id){
        return ResponseEntity.ok().body(doctorService.getDoctorById(id));
    }

    @PostMapping("/create-doctor")
    public ResponseEntity<DoctorResponseDTO> createDoctor(@Valid @RequestBody DoctorRequestDTO request){
        return ResponseEntity.ok().body(doctorService.createDoctor(request));
    }

    @PutMapping("/update-doctor-details/{id}")
    public ResponseEntity<DoctorResponseDTO> updateDoctorDetails(@PathVariable Long id, @Valid @RequestBody DoctorRequestDTO request){
        return ResponseEntity.ok().body(doctorService.updateDoctorDetails(id, request));
    }

    @GetMapping("/doctor-specialization/{specialization}")
    public ResponseEntity<List<DoctorResponseDTO>> doctorBySpecialization(@PathVariable String specialization){
        return ResponseEntity.ok().body(doctorService.doctorBySpecialization(specialization));
    }

    @DeleteMapping("delete-doctor/{id}")
    public ResponseEntity<Map<String, String>> deleteDoctor(@PathVariable Long id){
         doctorService.deleteDoctor(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Doctor deleted successfully with ID: " + id);
        return ResponseEntity.ok(response);
    }
}
