package ru.unicredit.callbackadapter.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.server.RequestPath;
import org.springframework.web.servlet.config.annotation.ApiVersionConfigurer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class ApiVersionConfig implements WebMvcConfigurer {

    @Override
    public void configureApiVersioning(ApiVersionConfigurer configurer) {
        configurer
                .usePathSegment(1, ApiVersionConfig::isCallbackApiPath)
                .usePathSegment(2, ApiVersionConfig::isMsApiPath)
                .addSupportedVersions("v1", "v4")
                .setVersionRequired(false);
    }

    private static boolean isCallbackApiPath(RequestPath path) {
        return path.pathWithinApplication().value().startsWith("/api/v");
    }

    private static boolean isMsApiPath(RequestPath path) {
        return path.pathWithinApplication().value().startsWith("/api/ms/v");
    }
}
