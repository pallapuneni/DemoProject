package com.example.mockauth.dto;

import com.example.mockauth.controller.AuthController;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Data
@JacksonXmlRootElement(localName = "AuthRequest")
public class AuthRequest {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    @JsonProperty("type")
    @JacksonXmlProperty(localName = "type")
    @NotBlank(message = "type is required")
    private String type;

    @JsonProperty("clid")
    @JacksonXmlProperty(localName = "clid")
    @NotBlank(message = "clid is required")
    private String clid;

    @JsonProperty("sec")
    @JacksonXmlProperty(localName = "sec")
    @NotBlank(message = "sec is required")
    private String sec;

    @JsonProperty("username")
    @JacksonXmlProperty(localName = "username")
    @NotBlank(message = "username is required")
    private String username;

    @JsonProperty("password")
    @JacksonXmlProperty(localName = "password")
    @NotBlank(message = "password is required")
    private String password;

    @JsonProperty("ip_address")
    @JacksonXmlProperty(localName = "ip_address")
    @NotBlank(message = "ip_address is required")
    private String ipAddress;

    @JsonProperty("abc")
    @JacksonXmlProperty(localName = "abc")
    @Valid
    @NotNull(message = "abc is required")
    private Abc abc;

    // ---------------- Logging Utility ----------------

    public void logSummary() {
        logger.info("🔹 Received AuthRequest for username: {}", username);
        logger.debug("📦 Full request details (excluding password): {}", this.toSafeString());
    }

    private String toSafeString() {
        return String.format(
                "type=%s, clid=%s, sec=%s, bankId=%s, username=%s, ipAddress=%s",
                type, clid, sec, username, ipAddress
        );
    }

    // ---------------- Nested Classes ----------------

    @Data
    public static class Abc {

        private static final Logger logger = LoggerFactory.getLogger(Abc.class);

        @JsonProperty("VERSION")
        @JacksonXmlProperty(localName = "VERSION")
        @NotBlank(message = "VERSION is required")
        private String version;

        @JsonProperty("abp")
        @JacksonXmlProperty(localName = "abp")
        @Valid
        @NotNull(message = "abp is required")
        private Abp abp;

        @JsonProperty("MAC")
        @JacksonXmlProperty(localName = "MAC")
        private String mac;

        @JsonProperty("ExternalIP")
        @JacksonXmlProperty(localName = "ExternalIP")
        @Pattern(
                regexp = "^(?:[0-9]{1,3}\\.){3}[0-9]{1,3}$",
                message = "ExternalIP must be a valid IPv4 address"
        )
        private String externalIP;

        public void logDetails() {
            logger.debug("📘 Abc details: version={}, mac={}, externalIP={}", version, mac, externalIP);
        }
    }

    @Data
    public static class Abp {

        private static final Logger logger = LoggerFactory.getLogger(Abp.class);

        @JsonProperty("System")
        @JacksonXmlProperty(localName = "System")
        @Valid
        @NotNull(message = "System information is required")
        private SystemInfo system;

        @JsonProperty("Screen")
        @JacksonXmlProperty(localName = "Screen")
        @Valid
        @NotNull(message = "Screen information is required")
        private Screen screen;

        @JsonProperty("Browser")
        @JacksonXmlProperty(localName = "Browser")
        @Valid
        @NotNull(message = "Browser information is required")
        private Browser browser;

        @JsonProperty("Camera")
        @JacksonXmlProperty(localName = "Camera")
        @NotBlank(message = "Camera is required")
        private String camera;

        @JsonProperty("Microphone")
        @JacksonXmlProperty(localName = "Microphone")
        @NotBlank(message = "Microphone is required")
        private String microphone;

        public void logDetails() {
            logger.debug("🧩 Abp details: camera={}, microphone={}", camera, microphone);
        }
    }

    @Data
    public static class SystemInfo {

        private static final Logger logger = LoggerFactory.getLogger(SystemInfo.class);

        @JsonProperty("Platform")
        @JacksonXmlProperty(localName = "Platform")
        @NotBlank(message = "Platform is required")
        private String platform;

        @JsonProperty("Language")
        @JacksonXmlProperty(localName = "Language")
        @NotBlank(message = "Language is required")
        private String language;

        @JsonProperty("Timezone")
        @JacksonXmlProperty(localName = "Timezone")
        @NotNull(message = "Timezone is required")
        private Integer timezone;

        @JsonProperty("Fonts")
        @JacksonXmlProperty(localName = "Fonts")
        @NotBlank(message = "Fonts is required")
        private String fonts;

        public void logDetails() {
            logger.debug("💻 SystemInfo: platform={}, language={}, timezone={}, fonts={}",
                    platform, language, timezone, fonts);
        }
    }

    @Data
    public static class Screen {

        private static final Logger logger = LoggerFactory.getLogger(Screen.class);

        @JsonProperty("FullHeight")
        @JacksonXmlProperty(localName = "FullHeight")
        @NotNull(message = "FullHeight is required")
        private Integer fullHeight;

        @JsonProperty("FontSmoothing")
        @JacksonXmlProperty(localName = "FontSmoothing")
        @NotBlank(message = "FontSmoothing is required")
        private String fontSmoothing;

        @JsonProperty("UpdateInterval")
        @JacksonXmlProperty(localName = "UpdateInterval")
        @NotBlank(message = "UpdateInterval is required")
        private String updateInterval;

        public void logDetails() {
            logger.debug("🖥️ Screen: fullHeight={}, fontSmoothing={}, updateInterval={}",
                    fullHeight, fontSmoothing, updateInterval);
        }
    }

    @Data
    public static class Browser {

        private static final Logger logger = LoggerFactory.getLogger(Browser.class);

        @JsonProperty("UserAgent")
        @JacksonXmlProperty(localName = "UserAgent")
        @NotBlank(message = "UserAgent is required")
        private String userAgent;

        @JsonProperty("CookieEnabled")
        @JacksonXmlProperty(localName = "CookieEnabled")
        @NotNull(message = "CookieEnabled is required")
        private Boolean cookieEnabled;

        public void logDetails() {
            logger.debug("🌐 Browser: userAgent={}, cookieEnabled={}", userAgent, cookieEnabled);
        }
    }
}
