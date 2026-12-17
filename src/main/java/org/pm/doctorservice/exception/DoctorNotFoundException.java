package org.pm.doctorservice.exception;

public class DoctorNotFoundException extends RuntimeException {
    public DoctorNotFoundException(String message, Long id) {
        super(message);
    }
}
