package com.sam.yoga.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
public class EmailSendResult {
    private long successCount;
    private long failedCount;
    private Set<EmailResult> details;
}
