package org.tensorflow.lite.examples.detection;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

public class WeatherFetcher {

    public interface WeatherCallback {
        void onResult(double temperature, int humidity);

        void onError(String error);
    }

    public static void fetchWeather(WeatherCallback callback) {
        String API_KEY = "160aef11b02f5f306a6b48314136c9b6"; // <-- Thay bằng key thật
        String url = "https://api.openweathermap.org/data/2.5/weather?q=Hanoi,VN&appid=" + API_KEY + "&units=metric";

        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder().url(url).build();

        new Thread(() -> {
            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    callback.onError("API Error: " + response.code());
                    return;
                }
                if (response.body() == null) return;
                String jsonData = response.body().string();
                JSONObject json = new JSONObject(jsonData);

                double temp = json.getJSONObject("main").getDouble("temp");
                int humidity = json.getJSONObject("main").getInt("humidity");

                callback.onResult(temp, humidity);

            } catch (IOException | JSONException e) {
                callback.onError("Network Error: " + e.getMessage());
            }
        }).start();
    }
}
