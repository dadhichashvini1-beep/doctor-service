package org.pm.doctorservice.mapper;

import org.pm.doctorservice.DTO.DoctorRequestDTO;
import org.pm.doctorservice.DTO.DoctorResponseDTO;
import org.pm.doctorservice.model.Doctor;

import java.time.LocalDate;

public class DoctorMapper {
    public static DoctorResponseDTO toDTO(Doctor doctor) {
       return DoctorResponseDTO.builder()
                .id(doctor.getId())
                .doctorCode(doctor.getDoctorCode())
                .fullName(doctor.getFirstName() + " " + doctor.getLastName())
                .specialization(doctor.getSpecialization())
                .email(doctor.getEmail())
                .experience(doctor.getExperience())
                .phoneNumber(doctor.getPhoneNumber())
                .active(doctor.getActive())
                .build();
    }

    public static Doctor toModel(DoctorRequestDTO request, Long sequence) {
        return Doctor.builder()
                .doctorCode("DOC-" + LocalDate.now().getYear() + String.format("%05d", sequence))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .specialization(request.getSpecialization())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .experience(request.getExperience())
                .joiningDate(LocalDate.now())
                .active(request.getActive())
                .build();
    }
}
