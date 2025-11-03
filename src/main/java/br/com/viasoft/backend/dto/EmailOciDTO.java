package br.com.viasoft.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmailOciDTO {

    @Email @NotBlank @Size(max = 40)
    private String recipientEmail;
    @NotBlank @Size(max = 50)
    private String recipientName;
    @Email @NotBlank @Size(max = 40)
    private String senderEmail;
    @NotBlank @Size(max = 100)
    private String subject;
    @NotBlank @Size(max = 250)
    private String body;
}
