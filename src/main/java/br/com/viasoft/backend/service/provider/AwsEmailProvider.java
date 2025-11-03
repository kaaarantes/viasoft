package br.com.viasoft.backend.service.provider;

import br.com.viasoft.backend.dto.EmailAwsDTO;
import br.com.viasoft.backend.dto.EmailDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service("AWS")
public class AwsEmailProvider implements EmailProvider {

    @Autowired
    private Validator validator;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void enviarEmail(EmailDTO emailDTO) {
        EmailAwsDTO aws = new EmailAwsDTO(
                emailDTO.getRecipientEmail(),
                emailDTO.getRecipientName(),
                emailDTO.getSenderEmail(),
                emailDTO.getSubject(),
                emailDTO.getContent()
        );

        Set<ConstraintViolation<EmailAwsDTO>> violations = validator.validate(aws);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }

        try {
            String json = objectMapper.writeValueAsString(aws);
            System.out.println("AWS: " + json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erro ao serializar", e);
        }
    }

}
