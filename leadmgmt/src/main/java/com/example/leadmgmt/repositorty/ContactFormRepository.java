package com.example.leadmgmt.repositorty;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.leadmgmt.model.ContactForm;

public interface ContactFormRepository extends JpaRepository<ContactForm, Long>{
    List<ContactForm> findByStatus(String status);
    long countByCreatedAtAfter(LocalDateTime time);


}
