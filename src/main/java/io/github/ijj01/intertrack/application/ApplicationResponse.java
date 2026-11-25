package io.github.ijj01.intertrack.application;

import java.time.Instant;
import java.time.LocalDate;

public record ApplicationResponse(
        Long id,
        String company,
        String contactInfo,
        String roleTitle,
        ApplicationStatus status,
        String source,
        boolean remoteFlag,
        String location,
        String link,
        LocalDate deadline,
        LocalDate appliedDate,
        Instant createdAt
) {
}
