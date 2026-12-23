
package com.filesentinel.controller;
import org.springframework.ui.Model;
import com.filesentinel.entity.User;
import com.filesentinel.service.FileMonitoringService;
import com.filesentinel.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FileController {

    private final FileMonitoringService fileMonitoringService;
    private final UserService userService;

    public FileController(
            FileMonitoringService fileMonitoringService,
            UserService userService) {

        this.fileMonitoringService = fileMonitoringService;
        this.userService = userService;
    }

    @GetMapping("/files")
public String viewFiles(Authentication authentication, Model model) {

    User user = userService.findByEmail(authentication.getName());

    model.addAttribute("files", fileMonitoringService.getUserFiles(user));

    model.addAttribute(
            "scanHistory",
            fileMonitoringService.getUserScanHistory(user)
    );

    return "files";
}

    @PostMapping("/files/upload")
    public String uploadFile(
            @RequestParam("file") MultipartFile file,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        try {
            User user = userService.findByEmail(
                    authentication.getName());

            fileMonitoringService.saveBaseline(file, user);

            redirectAttributes.addFlashAttribute(
                    "success", "File registered successfully!");

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "error", e.getMessage());

        } catch (Exception e) {

            redirectAttributes.addFlashAttribute(
                    "error", "Unable to process the file. Please try again.");
        }

        return "redirect:/files";
    }

@PostMapping("/files/scan")
public String scanFile(
        @RequestParam("file") MultipartFile file,
        Authentication authentication,
        RedirectAttributes redirectAttributes) {

    try {
        User user = userService.findByEmail(authentication.getName());

        String result = fileMonitoringService.scanFile(file, user);

        if (result.equals("UNCHANGED")) {
            redirectAttributes.addFlashAttribute(
                    "scanResult", "File is unchanged. Integrity verified!");
        } else {
            redirectAttributes.addFlashAttribute(
                    "scanResult", "WARNING: File has been modified!");
        }

    } catch (IllegalArgumentException e) {
        redirectAttributes.addFlashAttribute(
                "error", e.getMessage());

    } catch (Exception e) {
        redirectAttributes.addFlashAttribute(
                "error", "Unable to scan the file. Please try again.");
    }

    return "redirect:/files";
}

}
