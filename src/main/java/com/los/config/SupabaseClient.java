package com.los.config;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Enterprise Supabase Integration Client using Java 21 java.net.http.HttpClient.
 * Interacts with Supabase Auth (GoTrue) and PostgREST endpoints.
 */
// [Hinglish] Ye client class Java 21 HttpClient ka use karke Supabase REST (PostgREST) aur Auth JWKS endpoints ke saath connectivity check aur config access provide karti hai.
public class SupabaseClient {

    private final AppConfig config;
    private final HttpClient httpClient;

    // [Hinglish] Ye default constructor AppConfig ka singleton instance lekar HTTP/2 client (10s connect timeout ke saath) setup karta hai.
    public SupabaseClient() {
        this.config = AppConfig.getInstance();
        this.httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    // [Hinglish] Ye parameterized constructor custom AppConfig instance accept karke HTTP/2 client initialize karta hai.
    public SupabaseClient(AppConfig config) {
        this.config = config;
        this.httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(10))
                .build();
    }

    /**
     * Checks whether the Supabase REST endpoint is responsive using the Secret API Key.
     */
    // [Hinglish] Ye method Supabase secret key headers ke saath '/rest/v1/' endpoint par GET request bhejta hai aur HTTP 200 milne par true return karta hai.
    public boolean testConnection() {
        try {
            String url = config.getSupabaseUrl() + "/rest/v1/";
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("apikey", config.getSupabaseSecretKey())
                    .header("Authorization", "Bearer " + config.getSupabaseSecretKey())
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            System.err.println("[SupabaseClient] Connectivity test error: " + e.getMessage());
            return false;
        }
    }

    /**
     * Verifies JWKS (JSON Web Key Set) endpoint responsiveness.
     */
    // [Hinglish] Ye method Supabase ke JWKS URL par GET request bhej kar check karta hai ki auth keys endpoint active hai ya nahi aur boolean return karta hai.
    public boolean testJwksEndpoint() {
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(config.getSupabaseJwksUrl()))
                    .timeout(Duration.ofSeconds(5))
                    .GET()
                    .build();

            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return response.statusCode() == 200;
        } catch (Exception e) {
            System.err.println("[SupabaseClient] JWKS check error: " + e.getMessage());
            return false;
        }
    }

    // [Hinglish] Ye getter configured Supabase project URL return karta hai.
    public String getSupabaseUrl() {
        return config.getSupabaseUrl();
    }

    // [Hinglish] Ye getter Supabase publishable (anon) API key return karta hai.
    public String getPublishableKey() {
        return config.getSupabasePublishableKey();
    }
}
