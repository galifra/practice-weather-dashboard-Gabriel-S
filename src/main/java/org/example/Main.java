package org.example;

import java.util.Scanner;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONObject;
import java.io.IOException;

public class Main {

    // API constants must be inside the class
    private static final String API_KEY = "73b67d6b9164a1fcd0087cb118eb6456"; // Replace with your OpenWeatherMap key
    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // List of cities
        String[] cities = {"New York", "London", "Tokyo"};

        while (true) {
            System.out.println("\n=== Weather Dashboard ===");
            for (int i = 0; i < cities.length; i++) {
                System.out.println((i + 1) + ". " + cities[i]);
            }
            System.out.println("0. Exit");

            System.out.print("Choose a city: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            if (choice < 1 || choice > cities.length) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            String city = cities[choice - 1];
            OkHttpClient client = new OkHttpClient();
            String url = BASE_URL + "?q=" + city + "&appid=" + API_KEY + "&units=metric";

            Request request = new Request.Builder()
                    .url(url)
                    .build();

            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    System.out.println("Failed to get weather data.");
                    continue;
                }

                String jsonData = response.body().string();
                JSONObject obj = new JSONObject(jsonData);

                double temp = obj.getJSONObject("main").getDouble("temp");
                int humidity = obj.getJSONObject("main").getInt("humidity");
                String description = obj.getJSONArray("weather").getJSONObject(0).getString("description");

                System.out.println("\nWeather in " + city + ":");
                System.out.println("Temperature: " + temp + "°C");
                System.out.println("Humidity: " + humidity + "%");
                System.out.println("Description: " + description);

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
