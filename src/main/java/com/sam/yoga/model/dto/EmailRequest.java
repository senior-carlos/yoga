package com.sam.yoga.model.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.nio.file.Files;
import java.util.Set;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailRequest {

        private Set<String> to;
        private String subject;
        private String text;
        //TODO set byte ccode instead of file
        @JsonIgnore
        private Files files;

//
//        MimeMessage message = emailSender.createMimeMessage();
//
//        MimeMessageHelper helper = new MimeMessageHelper(message, true);
//
//    helper.setFrom("noreply@baeldung.com");
//    helper.setTo(to);
//    helper.setSubject(subject);
//    helper.setText(text);
//
//        FileSystemResource file
//                = new FileSystemResource(new File(pathToAttachment));
//    helper.addAttachment("Invoice", file);
//
//    emailSender.send(message);

}
