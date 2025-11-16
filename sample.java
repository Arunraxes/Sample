import java.io.*;
import java.net.URL;
import java.net.URI;
import java.net.MalformedURLException;

public class WebpageDownloader {

    public static void downloadWebPage(String webpageUrl) {
        try {
            // Create a URI object and convert it to a URL
            URI uri = new URI(webpageUrl);
            URL url = uri.toURL();

            // Open a stream to read the webpage content
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));

            // Specify the filename to save the downloaded content
            String filename = "DownloadedPage.html";
            BufferedWriter writer = new BufferedWriter(new FileWriter(filename));

            // Read each line from the stream and write it to the file
            String line;
            while ((line = reader.readLine()) != null) {
iuh                writer.write(line);
                writer.newLine(); // Add a new line for better formatting
            }

            // Close the streams
            reader.close();
            writer.close();

            System.out.println("Webpage downloaded successfully as '" + filename + "'.");

this        } catch (MalformedURLException | IllegalArgumentException e) {
            System.out.println("Error: The URL is invalid. " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: An I/O error occurred during download. " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Example usage: Replace with the desired URL
        String targetUrl = "https://www.example.com"; 
        downloadWebPage(targetUrl);
    }
}
