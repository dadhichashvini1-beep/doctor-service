package org.pm.doctorservice.service;

import org.pm.doctorservice.DTO.DoctorRequestDTO;
import org.pm.doctorservice.DTO.DoctorResponseDTO;
import org.pm.doctorservice.exception.DoctorNotFoundException;
import org.pm.doctorservice.mapper.DoctorMapper;
import org.pm.doctorservice.model.Doctor;
import org.pm.doctorservice.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private DoctorRepository doctorRepository;

    DoctorService(DoctorRepository doctorRepository){
        this.doctorRepository = doctorRepository;
    }

    public List<DoctorResponseDTO> getAllDoctors(){
        List<Doctor> doctors = doctorRepository.findAll();
        return doctors.stream().map(DoctorMapper::toDTO).toList();
    }

    public DoctorResponseDTO getDoctorById(Long id){
        Doctor doctor = doctorRepository.findById(id).orElseThrow(()-> new DoctorNotFoundException("Doctor not found with ID: {}. ", id));
        return DoctorMapper.toDTO(doctor);
    }

    public DoctorResponseDTO createDoctor(DoctorRequestDTO request){
        //String name = request.getFirstName() + " " + request.getLastName();
        Long sequence = doctorRepository.getNextDoctorSequence();
        Doctor doctor = doctorRepository.save(DoctorMapper.toModel(request, sequence));
        return DoctorMapper.toDTO(doctor);
    }

    public DoctorResponseDTO updateDoctorDetails(Long id, DoctorRequestDTO request){
        Doctor doctor = doctorRepository.findById(id).orElseThrow(()-> new DoctorNotFoundException("Doctor not found with ID: {}. ", id));
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setEmail(request.getEmail());
        doctor.setActive(request.getActive());
        doctor.setExperience(request.getExperience());
        doctor.setPhoneNumber(request.getPhoneNumber());
        doctor.setSpecialization(request.getSpecialization());

        Doctor updatedDoctor = doctorRepository.save(doctor);
        return DoctorMapper.toDTO(updatedDoctor);
    }

    public List<DoctorResponseDTO> doctorBySpecialization(String specialization){
        List<Doctor> doctors = doctorRepository.findBySpecialization(specialization);
        return doctors.stream().map(DoctorMapper::toDTO).toList();
    }

    public void deleteDoctor(Long id){
        try {
            doctorRepository.deleteById(id);
        }catch (Exception ex){
            throw new DoctorNotFoundException("Doctor not present with ID {}: ", id);
        }
    }
}
