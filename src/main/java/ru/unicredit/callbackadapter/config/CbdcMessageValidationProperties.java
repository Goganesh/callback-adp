package ru.unicredit.callbackadapter.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import ru.unicredit.callbackadapter.entity.CallbackType;

@Component
@Validated
@ConfigurationProperties(prefix = "app.cbdc-message-validation")
public class CbdcMessageValidationProperties {

    @Valid
    @NotEmpty
    private List<SchemaMapping> schemas = new ArrayList<>();

    public List<SchemaMapping> getSchemas() {
        return schemas;
    }

    public void setSchemas(List<SchemaMapping> schemas) {
        this.schemas = schemas;
    }

    public static class SchemaMapping {

        @NotNull
        private CallbackType callbackType;

        @NotBlank
        private String albumVersion;

        @NotBlank
        private String path;

        public CallbackType getCallbackType() {
            return callbackType;
        }

        public void setCallbackType(CallbackType callbackType) {
            this.callbackType = callbackType;
        }

        public String getAlbumVersion() {
            return albumVersion;
        }

        public void setAlbumVersion(String albumVersion) {
            this.albumVersion = albumVersion;
        }

        public String getPath() {
            return path;
        }

        public void setPath(String path) {
            this.path = path;
        }
    }
}
