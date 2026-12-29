package io.jenkins.plugins.file_parameters;

import java.io.IOException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class AbstractFileParameterValueTest {

    @Test
    void setFilenameHandlesNull() throws IOException {
        Base64FileParameterValue value = new Base64FileParameterValue("param");
        value.setFilename(null);
        assertNull(value.getFilename());

        value.setFilename("/path/to/file.txt");
        assertEquals("file.txt", value.getFilename());
    }
}
