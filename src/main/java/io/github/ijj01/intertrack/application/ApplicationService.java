package io.github.ijj01.intertrack.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    private Application findAppOrThrow(Long id) {
        Optional<Application> application = applicationRepository.findById(id);
        return application.orElseThrow(
                () -> new ApplicationNotFoundException(id));
    }

    private ApplicationResponse toAppResponse(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getCompany(),
                application.getContactInfo(),
                application.getRoleTitle(),
                application.getStatus(),
                application.getSource(),
                application.isRemoteFlag(),
                application.getLocation(),
                application.getLink(),
                application.getDeadline(),
                application.getAppliedDate(),
                application.getCreatedAt()
        );
    }

    @Transactional
    public ApplicationResponse create(ApplicationRequest request) {
        Application application = new Application();
        application.setCompany(request.company());
        application.setContactInfo(request.contactInfo());
        application.setRoleTitle(request.roleTitle());
        application.setSource(request.source());
        application.setRemoteFlag(Boolean.TRUE.equals(request.remoteFlag()));
        application.setLocation(request.location());
        application.setLink(request.link());
        application.setAppliedDate(request.appliedDate());
        application.setDeadline(request.deadline());

        Application savedApplication = applicationRepository.save(application);

        return toAppResponse(savedApplication);
    }

    @Transactional(readOnly = true)
    public ApplicationResponse getById(Long id) {
        return toAppResponse(findAppOrThrow(id));
    }
}
