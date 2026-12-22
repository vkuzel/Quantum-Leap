package cz.quantumleap.core.view.serializer;

import cz.quantumleap.core.database.entity.EntityIdentifier;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

public class EntityIdentifierDeserializer extends ValueDeserializer<EntityIdentifier> {

    @Override
    public EntityIdentifier deserialize(JsonParser p, DeserializationContext ctxt) throws JacksonException {
        var valueAsString = p.getValueAsString();
        return EntityIdentifier.parse(valueAsString);
    }
}
