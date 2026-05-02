package org.example.controllers;

import org.example.output.DetailedSum;
import org.example.output.Sum;
import org.example.output.SumModels;
import org.example.services.ArchiveService;
import org.example.repositories.MissionRepository;
import io.swagger.v3.oas.annotations.Operation;
import org.example.models.MissionEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/missions")
public class MissionController {

    private final ArchiveService archiveService;
    private final MissionRepository repository;

    public MissionController(ArchiveService archiveService, MissionRepository repository) {
        this.archiveService = archiveService;
        this.repository = repository;
    }

    @Operation(summary = "Загрузить миссию", description = "Принимает файл, сохраняет его и перенаправляет в архив")
    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) {
        try {
            archiveService.processAndStore(file);

            HttpHeaders headers = new HttpHeaders();
            headers.add("Location", "/archive");
            return new ResponseEntity<>(headers, HttpStatus.FOUND);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Ошибка загрузки: " + e.getMessage());
        }
    }

    @Operation(summary = "Просмотреть архив (JSON)", description = "Возвращает чистые данные всех миссий")
    @GetMapping
    public List<MissionEntity> getAll() {
        return repository.findAll();
    }

    @Operation(summary = "Получить текстовый отчет", description = "Возвращает сырой текст отчета (для API/Swagger)")
    @GetMapping("/{id}/report-text")
    public String getRawReport(@PathVariable Long id) {
        MissionEntity mission = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Миссия не найдена в архиве"));

        Sum report = new SumModels(mission);
        report = new DetailedSum(report, mission);

        return report.printToString();
    }
}