package org.pm.doctorservice.DTO;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorRequestDTO {

    @NotBlank(message = "First name should not empty")
    @Size(max = 10)
    private String firstName;

    @NotBlank(message = "Last name should not empty")
    @Size(max = 10)
    private String lastName;

    @NotBlank(message = "specialization can not be empty")
    private String specialization;

    @Email
    private String email;

    @NotNull(message = "Phone number should not empty")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits ")
    private String phoneNumber;

    private Integer experience;

    private Boolean active;
}
