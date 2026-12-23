
package com.filesentinel.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "scan_history")
public class ScanHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "file_id", nullable = false)
    private MonitoredFile monitoredFile;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false, length = 64)
    private String currentHash;

    private LocalDateTime scannedAt;

    public ScanHistory() {
    }

    @PrePersist
    protected void onCreate() {
        scannedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public MonitoredFile getMonitoredFile() {
        return monitoredFile;
    }

    public void setMonitoredFile(MonitoredFile monitoredFile) {
        this.monitoredFile = monitoredFile;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCurrentHash() {
        return currentHash;
    }

    public void setCurrentHash(String currentHash) {
        this.currentHash = currentHash;
    }

    public LocalDateTime getScannedAt() {
        return scannedAt;
    }
}
