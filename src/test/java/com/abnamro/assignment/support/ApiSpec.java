package com.abnamro.assignment.support;

import com.abnamro.assignment.config.GitLabConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.util.Set;

/**
 * Builds the shared REST Assured request spec (base URI + auth header + content type)
 * used by all step definitions when calling the GitLab Issues API.
 * Logs every request and response so test runs show the real HTTP traffic.
 */
public final class ApiSpec {

    private ApiSpec() {
    }

    public static RequestSpecification build(GitLabConfig config) {
        Set<String> blacklistedHeaders = Set.of("PRIVATE-TOKEN");

        return new RequestSpecBuilder()
                .setBaseUri(config.baseUrl())
                .addHeader("PRIVATE-TOKEN", config.token())
                .setContentType(ContentType.JSON)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL, true, System.out, true, blacklistedHeaders))
                .addFilter(new ResponseLoggingFilter())
                .build();
    }
}