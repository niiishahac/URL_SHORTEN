package org.example;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class UrlShortener {
    private final Map<String, String> codeToUrl = new ConcurrentHashMap<>();
    private final Map<String, String> urlToCode = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(1);
    private final String domain;

    public UrlShortener(String domain) {
        if (domain == null || domain.isBlank()) {
            throw new IllegalArgumentException("Domain must not be empty");
        }
        this.domain = domain.endsWith("/") ? domain.substring(0, domain.length() - 1) : domain;
    }

    public String shorten(String originalUrl) {
        if (originalUrl == null || originalUrl.isBlank()) {
            throw new IllegalArgumentException("URL must not be empty");
        }

        return urlToCode.computeIfAbsent(originalUrl, url -> {
            String code = encode(sequence.getAndIncrement());
            codeToUrl.put(code, url);
            return code;
        });
    }

    public String expand(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Code must not be empty");
        }
        return codeToUrl.get(code);
    }

    public String getShortUrl(String originalUrl) {
        String code = shorten(originalUrl);
        return domain + "/" + code;
    }

    public String getOriginalUrl(String shortUrl) {
        if (shortUrl == null || shortUrl.isBlank()) {
            throw new IllegalArgumentException("Short URL must not be empty");
        }
        if (!shortUrl.startsWith(domain + "/")) {
            throw new IllegalArgumentException("Short URL does not belong to this domain");
        }
        String code = shortUrl.substring(domain.length() + 1);
        return expand(code);
    }

    private static String encode(long value) {
        byte[] bytes = Long.toString(value).getBytes(StandardCharsets.UTF_8);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}