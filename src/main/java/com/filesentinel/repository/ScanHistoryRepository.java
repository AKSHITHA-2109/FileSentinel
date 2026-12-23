package com.filesentinel.repository;

import com.filesentinel.entity.ScanHistory;
import com.filesentinel.entity.MonitoredFile;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScanHistoryRepository
        extends JpaRepository<ScanHistory, Long> {

    List<ScanHistory> findByMonitoredFileInOrderByScannedAtDesc(
            List<MonitoredFile> files);
}