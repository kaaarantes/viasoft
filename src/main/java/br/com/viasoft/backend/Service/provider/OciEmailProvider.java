package br.com.viasoft.backend.Service.provider;

import br.com.viasoft.backend.dto.EmailDTO;
import br.com.viasoft.backend.dto.EmailOciDTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.validation.Validator;
import java.util.Set;

@Service("OCI")
public class OciEmailProvider implements EmailProvider {

    @Autowired
    private Validator validator;

    @Override
    public void enviarEmail(EmailDTO emailDTO) {
        EmailOciDTO oci = new EmailOciDTO(
                emailDTO.getRecipientEmail(),
                emailDTO.getRecipientName(),
                emailDTO.getSenderEmail(),
                emailDTO.getSubject(),
                emailDTO.getContent()
        );

        Set<ConstraintViolation<EmailOciDTO>> violations = validator.validate(oci);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }

        System.out.println("OCI: " + oci);
    }
}
