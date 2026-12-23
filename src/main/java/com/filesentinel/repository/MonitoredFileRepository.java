
package com.filesentinel.repository;

import com.filesentinel.entity.MonitoredFile;
import com.filesentinel.entity.User;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MonitoredFileRepository
        extends JpaRepository<MonitoredFile, Long> {

    List<MonitoredFile> findByUser(User user);

    List<MonitoredFile> findByUserId(Long userId);

    boolean existsByUserAndFileName(User user, String fileName);

    Optional<MonitoredFile> findByUserAndFileName(
        User user, String fileName);
}
