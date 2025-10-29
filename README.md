WeatherApp.java
Purpose:
Fetches and displays current weather data for a specified city using the OpenWeatherMap API.

How it works:

Constructs a URL to query the weather API for a particular city and API key.
Opens an HTTP connection and sends a GET request.
Reads the JSON response from the API.
Parses the JSON to extract key weather data: temperature, humidity, and general weather condition.
Prints the results to the console.
Key Concepts:

HTTP Networking: Uses HttpURLConnection to communicate with a web API.
JSON Parsing: Uses a library (org.json) to interpret the API's response.
API Integration: Demonstrates how Java can use external web services.
Benefits:

Real-world application of Java networking and data parsing.
Teaches how to work with APIs and handle JSON data in Java.
Can be easily extended for more features (e.g., forecasts, multiple cities).
