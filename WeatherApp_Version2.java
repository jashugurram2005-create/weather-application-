import java.io.*;
import java.net.*;
import org.json.*;

public class WeatherApp {
    public static void main(String[] args) throws Exception {
        String city = "London";
        String apiKey = "YOUR_API_KEY"; // Replace with your actual API key
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q=" +
                           city + "&appid=" + apiKey + "&units=metric";
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder json = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            json.append(line);
        }
        reader.close();

        JSONObject obj = new JSONObject(json.toString());
        double temp = obj.getJSONObject("main").getDouble("temp");
        int humidity = obj.getJSONObject("main").getInt("humidity");
        String weather = obj.getJSONArray("weather").getJSONObject(0).getString("main");

        System.out.println("Weather in " + city + ": " + weather);
        System.out.println("Temperature: " + temp + "°C");
        System.out.println("Humidity: " + humidity + "%");
    }
}