import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Setup {
    private static String urlPattern = "https://adventofcode.com/%d/day/%d/input";

    public static void main(String[] args) throws Exception {
        Path sessionFile = Path.of("session.log");
        String id = Files.readString(sessionFile).trim();
        String year = args[0];
        Path path = Path.of("" + year);
        if(!Files.exists(path)) {
            Files.createDirectories(path);
        }
        String day = args[1];
        path = Path.of("" + year, "" + day);
        if(!Files.exists(path)) {
            Files.createDirectories(path);
        }
        createJava(year, day);
        Path inputFile = Path.of("" + year, "" + day, "input" + day + ".txt");
        Files.createFile(inputFile);
        Files.write(inputFile, List.of(fetchPuzzleInput(year, day, id)));
    }

    public static void createJava(String year, String day) throws Exception {
        Path javaFile = Path.of("" + year, "" + day, "Day" + day + ".java");
        Path sourceFile = Path.of("DayX.java");
        Files.createFile(javaFile);
        String output = Files.readString(sourceFile).formatted(day, day);
        Files.write(javaFile, List.of(output));
    }

    public static String fetchPuzzleInput(String year, String day, String id) {
        String urlString = "https://adventofcode.com/%s/day/%s/input".formatted(year, day);
        
        try {
            URI uri = URI.create(urlString);
            HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .header("Cookie", "session=" + id)
                .header("User-Agent", "https://github.com/DatCoder464 by datcoder.hypothermic@gmail.com")
                .GET()
                .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            Thread.sleep(900 + (int) (Math.random() * 900));
            return response.body();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}