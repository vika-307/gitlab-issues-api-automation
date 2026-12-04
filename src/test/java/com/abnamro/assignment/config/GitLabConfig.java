package com.abnamro.assignment.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Reads GitLab API connection settings, preferring a local.properties file
 * (project root, gitignored) and falling back to environment variables
 * (used in CI, where secrets are injected as env vars instead).
 * Required: GITLAB_TOKEN, GITLAB_PROJECT_ID.
 * Optional: GITLAB_BASE_URL (defaults to gitlab.com's API).
 */
public final class GitLabConfig {

    private static final String DEFAULT_BASE_URL = "https://gitlab.com/api/v4";
    private static final Path LOCAL_PROPERTIES_PATH = Path.of("local.properties");

    private final String baseUrl;
    private final String token;
    private final String projectId;

    public GitLabConfig() {
        Properties localProperties = loadLocalProperties();
        this.baseUrl = resolveOptional("GITLAB_BASE_URL", localProperties, DEFAULT_BASE_URL);
        this.token = resolveRequired("GITLAB_TOKEN", localProperties);
        this.projectId = resolveRequired("GITLAB_PROJECT_ID", localProperties);
    }

    public String baseUrl() {
        return baseUrl;
    }

    public String token() {
        return token;
    }

    public String projectId() {
        return projectId;
    }

    private static Properties loadLocalProperties() {
        Properties properties = new Properties();
        if (Files.exists(LOCAL_PROPERTIES_PATH)) {
            try (InputStream in = Files.newInputStream(LOCAL_PROPERTIES_PATH)) {
                properties.load(in);
            } catch (IOException e) {
                throw new IllegalStateException("Failed to read local.properties", e);
            }
        }
        return properties;
    }

    private static String resolveRequired(String name, Properties localProperties) {
        String value = resolveOptional(name, localProperties, null);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required setting: " + name
                            + ". Set it in local.properties or as an environment variable."
            );
        }
        return value;
    }

    private static String resolveOptional(String name, Properties localProperties, String defaultValue) {
        String fromProperties = localProperties.getProperty(name);
        if (fromProperties != null && !fromProperties.isBlank()) {
            return fromProperties;
        }
        String fromEnv = System.getenv(name);
        if (fromEnv != null && !fromEnv.isBlank()) {
            return fromEnv;
        }
        return defaultValue;
    }
}