package com.example.leadmgmt.repositorty;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leadmgmt.model.ErrorLog;

public interface ErrorLogRepository extends JpaRepository<ErrorLog, Long>{
    long countByCreatedAtAfter(LocalDateTime time);

}
