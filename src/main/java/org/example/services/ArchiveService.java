package org.example.services;

import org.example.models.Mission;
import org.example.models.MissionEntity;
import org.example.parsers.IMissionParser;
import org.example.parsers.MissionParserFactory;
import org.example.repositories.MissionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.nio.file.Files;

@Service
public class ArchiveService {

    private final MissionRepository repository;

    public ArchiveService(MissionRepository repository) {
        this.repository = repository;
    }

    public Long processAndStore(MultipartFile multipartFile) throws Exception {
        File tempFile = Files.createTempFile("upload-", multipartFile.getOriginalFilename()).toFile();
        multipartFile.transferTo(tempFile);

        try {
            IMissionParser parser = MissionParserFactory.getParser(tempFile);
            Mission missionData = parser.parse(tempFile);

            MissionEntity entity = new MissionEntity();
            entity.setExternalId(missionData.getId());
            entity.setDate(missionData.getDate());
            entity.setLocation(missionData.getLocation());
            entity.setOutcome(missionData.getOutcome());
            entity.setDamage(missionData.getDamage());
            entity.setCurse(missionData.getCurse());
            entity.setSorcerers(missionData.getSorcerers());
            entity.setTechniques(missionData.getTechniques());

            if (missionData.getExtraFields() != null) {
                missionData.getExtraFields().forEach((k, v) ->
                        entity.getExtraFields().put(k, v != null ? v.toString() : "null")
                );
            }

            MissionEntity saved = repository.save(entity);
            return saved.getInternalId();

        } finally {
            tempFile.delete();
        }
    }
}