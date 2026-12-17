package org.pm.doctorservice.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "doctor")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "doctor_code")
    private String doctorCode;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private String specialization;

    private String email;

    @Column(name = "phone_number")
    private String phoneNumber;

    private Integer experience;

    private Boolean active;

    @Column(name = "joining_date")
    private LocalDate joiningDate;
}
