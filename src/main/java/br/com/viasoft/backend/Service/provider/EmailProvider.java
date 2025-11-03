package br.com.viasoft.backend.Service.provider;

import br.com.viasoft.backend.dto.EmailDTO;

public interface EmailProvider {
    void enviarEmail(EmailDTO emailDTO);
}
