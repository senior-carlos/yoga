package com.sam.yoga.model.dto;

import com.sam.yoga.enums.MailStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmailResult {
    private String email;
    private MailStatus status;
    private String errorMessage;
}
