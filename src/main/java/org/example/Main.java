package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UrlShortener shortener = new UrlShortener("https://short.ly");

        String original = "https://www.example.com/some/long/path?query=123";
        String shortUrl = shortener.getShortUrl(original);

        System.out.println("Original URL: " + original);
        System.out.println("Short URL: " + shortUrl);
        System.out.println("Expanded URL: " + shortener.getOriginalUrl(shortUrl));
    }
}