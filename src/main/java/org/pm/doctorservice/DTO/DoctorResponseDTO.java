package org.pm.doctorservice.DTO;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DoctorResponseDTO {

    private Long id;
    private String doctorCode;
    private String fullName;
    private String specialization;
    private String email;
    private String phoneNumber;
    private Integer experience;
    private Boolean active;
}
