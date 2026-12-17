package org.pm.doctorservice.repository;

import org.pm.doctorservice.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @Query(value = "select nextval('doctor_code_seq')", nativeQuery = true)
    public Long getNextDoctorSequence();

    public List<Doctor> findBySpecialization(String specialization);

}
