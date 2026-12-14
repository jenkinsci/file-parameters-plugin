package io.jenkins.plugins.file_parameters;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.fileupload2.core.FileItemHeaders;
import org.apache.commons.fileupload2.core.FileItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class Base64FileParameterValueTest {

    @Test
    void setFileClosesInputStreamAndDeletesFileItem() throws IOException {
        AtomicBoolean closed = new AtomicBoolean(false);
        AtomicBoolean deleted = new AtomicBoolean(false);

        FileItem item = new FileItem() {
            @Override
            public InputStream getInputStream() {
                return new ByteArrayInputStream("hello".getBytes(StandardCharsets.UTF_8)) {
                    @Override
                    public void close() throws IOException {
                        closed.set(true);
                        super.close();
                    }
                };
            }

            @Override
            public String getContentType() { return "text/plain"; }

            @Override
            public String getName() { return "test.txt"; }

            @Override
            public boolean isInMemory() { return true; }

            @Override
            public long getSize() { return 5; }

            @Override
            public byte[] get() { return new byte[0]; }

            @Override
            public String getString(java.nio.charset.Charset toCharset) { return ""; }

            @Override
            public String getString() { return ""; }

            @Override
            public FileItem write(java.nio.file.Path file) { return this; }

            @Override
            public FileItem delete() {
                deleted.set(true);
                return this;
            }

            @Override
            public String getFieldName() { return "file"; }

            @Override
            public FileItem setFieldName(String name) { return this; }

            @Override
            public boolean isFormField() { return false; }

            @Override
            public FileItem setFormField(boolean state) { return this; }

            @Override
            public OutputStream getOutputStream() { return OutputStream.nullOutputStream(); }

            @Override
            public FileItemHeaders getHeaders() { return null; }

            @Override
            public FileItem setHeaders(FileItemHeaders headers) { return this; }
        };

        Base64FileParameterValue value = new Base64FileParameterValue("param");
        value.setFile(item);

        assertTrue(closed.get(), "InputStream should be closed by setFile");
        assertTrue(deleted.get(), "FileItem should be deleted by setFile");
    }
}
