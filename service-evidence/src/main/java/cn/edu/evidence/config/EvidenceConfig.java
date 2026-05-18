package cn.edu.evidence.config;

import cn.edu.evidence.service.VideoService;
import lombok.AllArgsConstructor;
import org.fisco.bcos.sdk.client.Client;
import org.fisco.bcos.sdk.crypto.keypair.CryptoKeyPair;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@AllArgsConstructor
public class EvidenceConfig {

    private final ContractConfig config;

    @Bean
    public VideoService getVideoService(Client client, CryptoKeyPair cryptoKeyPair) {
        return new VideoService(client, cryptoKeyPair, config.getEvidenceAddress());
    }
}
