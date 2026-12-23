
package com.filesentinel.controller;

import com.filesentinel.entity.User;
import com.filesentinel.entity.MonitoredFile;
import com.filesentinel.entity.ScanHistory;
import com.filesentinel.service.UserService;
import com.filesentinel.service.FileMonitoringService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
public class DashboardController {

    private final UserService userService;
    private final FileMonitoringService fileMonitoringService;

    public DashboardController(
            UserService userService,
            FileMonitoringService fileMonitoringService) {
        this.userService = userService;
        this.fileMonitoringService = fileMonitoringService;
    }

    @GetMapping("/dashboard")
    public String showDashboard(Authentication authentication, Model model) {

        User user = userService.findByEmail(authentication.getName());

        List<MonitoredFile> files =
                fileMonitoringService.getUserFiles(user);

        List<ScanHistory> history =
                fileMonitoringService.getUserScanHistory(user);

        int totalScans = history.size();
        int totalFiles = files.size();
        int unchangedFiles = 0;
        int modifiedFiles = 0;

        Set<Long> countedFiles = new HashSet<>();

        for (ScanHistory scan : history) {

            Long fileId = scan.getMonitoredFile().getId();

            if (countedFiles.add(fileId)) {

                if ("UNCHANGED".equals(scan.getStatus())) {
                    unchangedFiles++;
                } else if ("MODIFIED".equals(scan.getStatus())) {
                    modifiedFiles++;
                }
            }
        }

        model.addAttribute("totalFiles", totalFiles);
        model.addAttribute("unchangedFiles", unchangedFiles);
        model.addAttribute("modifiedFiles", modifiedFiles);
        model.addAttribute("totalScans", totalScans);
        
        return "dashboard";
    }
}
