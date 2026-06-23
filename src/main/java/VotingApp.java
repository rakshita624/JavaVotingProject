import spark.Spark;
import java.util.HashMap;
import java.util.Map;

public class VotingApp {
    // Stores the vote counts in memory
    private static final Map<String, Integer> votes = new HashMap<>();

    public static void main(String[] args) {
        // Initialize our voting choices
        votes.put("Java", 0);
        votes.put("Python", 0);
        votes.put("JavaScript", 0);
        votes.put("C++", 0);

        // Set the web server port to 5000
        Spark.port(5000);

        // Route for the main voting website page
        Spark.get("/", (req, res) -> renderHTML());

        // Route to handle when someone submits a vote
        Spark.post("/vote", (req, res) -> {
            String language = req.queryParams("language");
            if (votes.containsKey(language)) {
                votes.put(language, votes.get(language) + 1);
            }
            // Redirect back to the main page after voting
            res.redirect("/");
            return null;
        });
    }

    private static String renderHTML() {
        StringBuilder optionsHtml = new StringBuilder();
        StringBuilder standingsHtml = new StringBuilder();

        // Build HTML for the radio buttons and the results table dynamically
        for (String lang : votes.keySet()) {
            optionsHtml.append("<label><input type='radio' name='language' value='").append(lang).append("' required> ").append(lang).append("</label><br>");
            standingsHtml.append("<li>").append(lang).append(": <strong>").append(votes.get(lang)).append(" votes</strong></li>");
        }

        return "<!DOCTYPE html>"
                + "<html>"
                + "<head>"
                + "    <title>Java Online Voting System</title>"
                + "    <style>"
                + "        body { font-family: Arial, sans-serif; text-align: center; margin-top: 50px; background-color: #f4f4f9; }"
                + "        .card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); display: inline-block; text-align: left; }"
                + "        h2 { color: #333; }"
                + "        input[type='submit'] { background-color: #007bff; color: white; border: none; padding: 10px 20px; border-radius: 5px; cursor: pointer; margin-top: 15px; }"
                + "        input[type='submit']:hover { background-color: #0056b3; }"
                + "        ul { list-style-type: none; padding: 0; }"
                + "        li { padding: 5px 0; border-bottom: 1px solid #ddd; }"
                + "    </style>"
                + "</head>"
                + "<body>"
                + "    <div class='card'>"
                + "        <h2>Vote for Your Favorite Language!</h2>"
                + "        <form action='/vote' method='POST'>"
                + "            " + optionsHtml.toString()
                + "            <input type='submit' value='Submit Vote'>"
                + "        </form>"
                + "        <hr>"
                + "        <h3>Current Standings:</h3>"
                + "        <ul>"
                + "            " + standingsHtml.toString()
                + "        </ul>"
                + "    </div>"
                + "</body>"
                + "</html>";
    }
}