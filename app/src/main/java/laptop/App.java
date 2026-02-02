
package laptop;

import java.util.List;

import deadlock_api_client.apis.InfoApi;
import deadlock_api_client.apis.PlayersApi;
import deadlock_api_client.infrastructure.ClientException;
import deadlock_api_client.infrastructure.ServerException;
import deadlock_api_client.models.PlayerMatchHistoryEntry;
import deadlock_api_client.models.Status;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        System.out.println(new App().getGreeting());
        
        try {
            // Test basic connection first
            System.out.println("Testing API connection...");
            InfoApi infoApi = new InfoApi();
            Status status = infoApi.healthCheck();
            System.out.println("Health Check: OK");
            
            // Get match history for a player
            System.out.println("Fetching match history...");
            PlayersApi playersApi = new PlayersApi();
            // Convert SteamID64 to SteamID3: (SteamID64 - 76561197960265728) / 2
            long steamId64 = 76561198257184179L;
            int accountId = 296918451;
            System.out.println("Account ID (SteamID3): " + accountId);
            
            System.out.println("Making API call...");
            List<PlayerMatchHistoryEntry> history = playersApi.matchHistory(accountId, false, false);
            
            System.out.println("Got response!");
            System.out.println("Match History (" + history.size() + " matches):");
            for (PlayerMatchHistoryEntry entry : history) {
                System.out.println("  - Match: " + entry.getMatchId());
            }
            
            // Get active matches
            System.out.println("Fetching active matches...");
            
        } catch (ClientException e) {
            System.err.println("4xx response: " + e.getMessage());
        } catch (ServerException e) {
            System.err.println("5xx response: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}