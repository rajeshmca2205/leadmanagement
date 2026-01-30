package com.example.leadmgmt.service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class OtpService {
	@Autowired 
	SmsService smsservice;
	private final Map<String, String> otpStore = new HashMap<>();
    private final Map<String, LocalDateTime> expiryStore = new HashMap<>();

    public void generateOtp(String mobileNumber) {

        String otp = String.valueOf(100000 + new Random().nextInt(900000));
        otpStore.put(mobileNumber, otp);
        expiryStore.put(mobileNumber, LocalDateTime.now().plusMinutes(5));

        // Simulate SMS
        System.out.println("OTP for " + mobileNumber + " is: " + otp);
        //otpService.generateOtp(mobileNumber);
        smsservice.sendOtp(mobileNumber, otp);

    }
    
    public boolean verifyOtp(String mobileNumber, String otp) {

        if (!otpStore.containsKey(mobileNumber)) {
            return false;
        }

        if (expiryStore.get(mobileNumber).isBefore(LocalDateTime.now())) {
            otpStore.remove(mobileNumber);
            return false;
        }

        return otpStore.get(mobileNumber).equals(otp);
    }
}
