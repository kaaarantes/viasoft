package br.com.viasoft.backend.controller;

import br.com.viasoft.backend.service.EmailService;
import br.com.viasoft.backend.dto.EmailDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/email")
public class EmailController {
    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping
    public ResponseEntity<Void> enviar(@Valid @RequestBody EmailDTO email) {
        emailService.processar(email);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

}
