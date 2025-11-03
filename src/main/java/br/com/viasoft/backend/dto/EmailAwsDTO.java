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
public class EmailAwsDTO {

    @Email @NotBlank @Size(max = 45)
    private String recipient;
    @NotBlank @Size(max = 60)
    private String recipientName;
    @Email @NotBlank @Size(max = 45)
    private String sender;
    @NotBlank @Size(max = 120)
    private String subject;
    @NotBlank @Size(max = 256)
    private String content;
}
