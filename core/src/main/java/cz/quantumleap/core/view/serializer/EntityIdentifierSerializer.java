package cz.quantumleap.core.view.serializer;

import cz.quantumleap.core.database.entity.EntityIdentifier;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

public class EntityIdentifierSerializer extends ValueSerializer<EntityIdentifier> {

    @Override
    public void serialize(EntityIdentifier entityIdentifier, JsonGenerator gen, SerializationContext context) throws JacksonException {
        gen.writeString(entityIdentifier.toString());
    }
}
