package br.com.viasoft.backend.service.provider;

import br.com.viasoft.backend.dto.EmailDTO;

public interface EmailProvider {
    void enviarEmail(EmailDTO emailDTO);
}
