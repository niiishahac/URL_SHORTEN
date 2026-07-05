package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class UrlShortenerTest {
    @Test
    void shortenAndExpandShouldWork() {
        UrlShortener shortener = new UrlShortener("https://short.ly");

        String original = "https://www.example.com/page";
        String shortUrl = shortener.getShortUrl(original);

        assertNotNull(shortUrl);
        assertTrue(shortUrl.startsWith("https://short.ly/"));
        assertEquals(original, shortener.getOriginalUrl(shortUrl));
    }

    @Test
    void sameUrlShouldReturnSameCode() {
        UrlShortener shortener = new UrlShortener("https://short.ly");

        String original = "https://www.example.com/page";
        String first = shortener.getShortUrl(original);
        String second = shortener.getShortUrl(original);

        assertEquals(first, second);
    }

    @Test
    void invalidUrlShouldThrow() {
        UrlShortener shortener = new UrlShortener("https://short.ly");

        assertThrows(IllegalArgumentException.class, () -> shortener.getShortUrl("  "));
        assertThrows(IllegalArgumentException.class, () -> shortener.getOriginalUrl(""));
    }
}
