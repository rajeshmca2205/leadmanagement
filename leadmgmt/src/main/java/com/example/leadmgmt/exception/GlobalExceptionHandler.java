package com.example.leadmgmt.exception;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.leadmgmt.model.ErrorLog;
import com.example.leadmgmt.repositorty.ErrorLogRepository;

@ControllerAdvice
public class GlobalExceptionHandler {
	 @Autowired
	    private ErrorLogRepository errorLogRepository;

	    @ExceptionHandler(Exception.class)
	    public String handleException(Exception ex) {
	        ErrorLog log = new ErrorLog();
	        log.setMessage(ex.getMessage());
	        errorLogRepository.save(log);
	        return "error";
	    }
}
