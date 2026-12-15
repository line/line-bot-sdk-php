package com.linecorp.linebot.sdk.php.generator.pebble;

import io.pebbletemplates.pebble.error.ClassAccessException;
import org.junit.jupiter.api.Test;
import org.openapitools.codegen.CodegenProperty;

import java.io.IOException;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PebbleTemplateAdapterTest {
    private final PebbleTemplateAdapter adapter = new PebbleTemplateAdapter();

    @Test
    public void allowsOpenApiMetadataGetters() throws IOException {
        CodegenProperty property = new CodegenProperty();
        property.isEnum = true;

        String result = adapter.compileTemplate(
            null,
            Collections.singletonMap("value", property),
            "pebble/metadata-getter.pebble"
        );

        assertEquals("true", result.trim());
    }

    @Test
    public void deniesUnrelatedApplicationGetters() {
        assertThrows(ClassAccessException.class, () -> adapter.compileTemplate(
            null,
            Collections.singletonMap("value", new UnrelatedModel()),
            "pebble/metadata-getter.pebble"
        ));
    }

    public static class UnrelatedModel {
        public boolean getIsEnumOrRef() {
            return true;
        }
    }
}
