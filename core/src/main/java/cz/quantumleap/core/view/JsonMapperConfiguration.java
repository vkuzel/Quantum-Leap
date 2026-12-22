package cz.quantumleap.core.view;

import cz.quantumleap.core.database.entity.EntityIdentifier;
import cz.quantumleap.core.view.serializer.EntityIdentifierDeserializer;
import cz.quantumleap.core.view.serializer.EntityIdentifierSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.databind.JacksonModule;
import tools.jackson.databind.module.SimpleModule;

@Configuration
public class JsonMapperConfiguration {

    @Bean
    public JacksonModule entityIdentifierJacksonModule() {
        return new SimpleModule()
                .addSerializer(EntityIdentifier.class, new EntityIdentifierSerializer())
                .addDeserializer(EntityIdentifier.class, new EntityIdentifierDeserializer());
    }
}
