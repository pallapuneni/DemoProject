package com.example.mockauth.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SendOtpRequest {

    @JsonProperty("bankId")
    @NotBlank(message = "bankId is required")
    private String bankId;

    @JsonProperty("userId")
    @NotBlank(message = "userId is required")
    private String userId;

    @JsonProperty("txnType")
    @NotBlank(message = "txnType is required")
    private String txnType;
}


