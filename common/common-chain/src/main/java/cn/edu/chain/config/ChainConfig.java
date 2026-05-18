package cn.edu.chain.config;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.fisco.bcos.sdk.BcosSDK;
import org.fisco.bcos.sdk.client.Client;
import org.fisco.bcos.sdk.config.ConfigOption;
import org.fisco.bcos.sdk.config.exceptions.ConfigException;
import org.fisco.bcos.sdk.config.model.ConfigProperty;
import org.fisco.bcos.sdk.contract.precompiled.crud.TableCRUDService;
import org.fisco.bcos.sdk.crypto.CryptoSuite;
import org.fisco.bcos.sdk.crypto.keypair.CryptoKeyPair;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Configuration
@AllArgsConstructor
public class ChainConfig {

    private final FiscoConfig config;

    @Bean
    public Client client() throws Exception {
        try {
            ConfigProperty property = new ConfigProperty();
            configNetwork(property);
            configCryptoMaterial(property);

            ConfigOption configOption = new ConfigOption(property);
            Client client = new BcosSDK(configOption).getClient(config.getGroupId());

            BigInteger blockNumber = client.getBlockNumber().getBlockNumber();
            log.info("Chain connect successful. Current block number {}", blockNumber);

            configCryptoKeyPair(client);
            log.info("is Gm:{}, address:{}", client.getCryptoSuite().cryptoTypeConfig == 1, client.getCryptoSuite().getCryptoKeyPair().getAddress());
            return client;
        } catch (Exception ex) {
            throw new ConfigException("Failed to connect to peers:" + config.getPeers());
        }
    }

    public void configNetwork(ConfigProperty configProperty) {
        Map<String, Object> networkConfig = new HashMap<>();
        networkConfig.put("peers", config.getPeers());
        configProperty.setNetwork(networkConfig);
    }

    public void configCryptoMaterial(ConfigProperty configProperty) {
        Map<String, Object> cryptoMaterials = new HashMap<>();
        cryptoMaterials.put("certPath", config.getCertPath());
        configProperty.setCryptoMaterial(cryptoMaterials);
    }

    public void configCryptoKeyPair(Client client) {
        if (config.getPrivateKey() == null || config.getPrivateKey().isEmpty()) {
            client.getCryptoSuite().setCryptoKeyPair(client.getCryptoSuite().createKeyPair());
            return;
        }
        String privateKey = config.getPrivateKey();
        client.getCryptoSuite().setCryptoKeyPair(client.getCryptoSuite().createKeyPair(privateKey));
    }

    @Bean
    public CryptoSuite getCryptoSuite(Client client) {
        return client.getCryptoSuite();
    }

    @Bean
    public CryptoKeyPair getCryptoKeyPair(CryptoSuite cryptoSuite) {
        return cryptoSuite.getCryptoKeyPair();
    }

    @Bean
    public TableCRUDService getTableCRUDService(Client client, CryptoKeyPair cryptoKeyPair) {
        return new TableCRUDService(client, cryptoKeyPair);
    }
}

