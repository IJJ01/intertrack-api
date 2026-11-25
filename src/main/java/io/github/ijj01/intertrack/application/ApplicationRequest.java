package io.github.ijj01.intertrack.application;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;



public record ApplicationRequest(
        @NotBlank(message="company name is required")
        @Size(max = 50)
        String company,

        @Size(max = 50)
        String contactInfo,

        @NotBlank(message="role title is required")
        @Size(max = 50)
        String roleTitle,

        @Size(max = 50)
        String source,

        @NotBlank(message="please set remote flag")
        boolean remoteFlag,

        @Size(max = 50)
        String location,

        String link,

        LocalDate deadline,

        LocalDate appliedDate
) {

}
