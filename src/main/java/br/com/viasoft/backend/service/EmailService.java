package br.com.viasoft.backend.service;

import br.com.viasoft.backend.service.provider.EmailProvider;
import br.com.viasoft.backend.dto.EmailDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class EmailService {

    private final Map<String, EmailProvider> providers;
    private final String integracao;

    public EmailService(Map<String, EmailProvider> providers,
                        @Value("${mail.integracao}") String integracao) {
        this.providers = providers;
        this.integracao = integracao;
    }

    public void processar(EmailDTO email) {
        EmailProvider provider = providers.get(integracao.toUpperCase());
        if (provider == null) {
            throw new IllegalArgumentException("Provedor não configurado: " + integracao);
        }
        provider.enviarEmail(email);
    }

}

