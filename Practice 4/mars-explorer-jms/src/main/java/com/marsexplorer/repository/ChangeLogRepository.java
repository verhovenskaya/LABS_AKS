package com.marsexplorer.repository;

import com.marsexplorer.model.ChangeLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChangeLogRepository
        extends JpaRepository<ChangeLog, Long> {
}
