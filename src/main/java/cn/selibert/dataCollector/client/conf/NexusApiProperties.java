package cn.selibert.dataCollector.client.conf;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Component
@ConfigurationProperties(prefix = "nexus.api")
@Validated
@Data
public class NexusApiProperties {

    @NotBlank
    private String apiKey;

}