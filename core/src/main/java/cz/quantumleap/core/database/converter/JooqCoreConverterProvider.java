package cz.quantumleap.core.database.converter;

import cz.quantumleap.core.database.entity.EntityIdentifier;
import org.jetbrains.annotations.Nullable;
import org.jooq.Converter;
import org.jooq.ConverterProvider;
import org.jooq.JSON;
import org.jooq.types.YearToSecond;
import org.springframework.stereotype.Component;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;

@Component
public class JooqCoreConverterProvider implements ConverterProvider {

    private final ObjectMapper objectMapper;

    public JooqCoreConverterProvider(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    @SuppressWarnings("unchecked")
    public @Nullable <T, U> Converter<T, U> provide(Class<T> tType, Class<U> uType) {
        if (tType == JSON.class) {
            return Converter.ofNullable(
                    tType, uType,
                    t -> convertJsonToUserType((JSON) t, uType),
                    u -> (T) convertValueToJson(u)
            );
        } else if (tType == YearToSecond.class && uType == Duration.class) {
            return Converter.ofNullable(
                    tType, uType,
                    t -> (U) ((YearToSecond) t).toDuration(),
                    u -> (T) YearToSecond.valueOf((Duration) u)
            );
        } else if (tType == String.class && uType == EntityIdentifier.class) {
            return Converter.ofNullable(
                    tType, uType,
                    t -> (U) EntityIdentifier.parse((String) t),
                    u -> (T) u.toString()
            );
        } else {
            return null;
        }
    }

    private <U> U convertJsonToUserType(JSON json, Class<U> userType) {
        return objectMapper.readValue("" + json, userType);
    }

    private <T> JSON convertValueToJson(T value) {
        var jsonString = objectMapper.writeValueAsString(value);
        return JSON.valueOf(jsonString);
    }
}
