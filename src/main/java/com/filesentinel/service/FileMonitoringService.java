
package com.filesentinel.service;

import com.filesentinel.entity.MonitoredFile;
import com.filesentinel.entity.ScanHistory;
import com.filesentinel.entity.User;
import com.filesentinel.repository.MonitoredFileRepository;
import com.filesentinel.repository.ScanHistoryRepository;

import java.nio.file.Paths;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileMonitoringService {

    private final MonitoredFileRepository fileRepository;
    private final FileHashService fileHashService;
    private final ScanHistoryRepository scanHistoryRepository;

    public FileMonitoringService(
            MonitoredFileRepository fileRepository,
            FileHashService fileHashService,
            ScanHistoryRepository scanHistoryRepository) {

        this.fileRepository = fileRepository;
        this.fileHashService = fileHashService;
        this.scanHistoryRepository = scanHistoryRepository;
    }

    public MonitoredFile saveBaseline(
            MultipartFile file, User user) throws Exception {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Please select a file.");
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null || originalName.isBlank()) {
            throw new IllegalArgumentException("Invalid file name.");
        }

        String fileName = Paths.get(originalName)
                .getFileName().toString();

        if (fileRepository.existsByUserAndFileName(user, fileName)) {
            throw new IllegalArgumentException(
                    "This file is already registered for monitoring.");
        }

        String hash = fileHashService.calculateSHA256(file);

        MonitoredFile monitoredFile = new MonitoredFile();
        monitoredFile.setFileName(fileName);
        monitoredFile.setSha256Hash(hash);
        monitoredFile.setUser(user);

        return fileRepository.save(monitoredFile);
    }

    public List<MonitoredFile> getUserFiles(User user) {
        return fileRepository.findByUser(user);
    }

    public String scanFile(MultipartFile file, User user)
            throws Exception {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please select a file to scan.");
        }

        String originalName = file.getOriginalFilename();

        if (originalName == null || originalName.isBlank()) {
            throw new IllegalArgumentException("Invalid file name.");
        }

        String fileName = Paths.get(originalName)
                .getFileName().toString();

        MonitoredFile baseline = fileRepository
                .findByUserAndFileName(user, fileName)
                .orElseThrow(() -> new IllegalArgumentException(
                        "This file is not registered for monitoring."));

        String currentHash = fileHashService.calculateSHA256(file);

        String status;

        if (baseline.getSha256Hash().equals(currentHash)) {
            status = "UNCHANGED";
        } else {
            status = "MODIFIED";
        }

        // Save this scan result in the database
        ScanHistory history = new ScanHistory();
        history.setMonitoredFile(baseline);
        history.setStatus(status);
        history.setCurrentHash(currentHash);

        scanHistoryRepository.save(history);

        return status;
    }

    public List<ScanHistory> getUserScanHistory(User user) {

        List<MonitoredFile> files = fileRepository.findByUser(user);

        if (files.isEmpty()) {
            return List.of();
        }

        return scanHistoryRepository
                .findByMonitoredFileInOrderByScannedAtDesc(files);
    }
}
