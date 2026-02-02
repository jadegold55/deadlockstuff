
package laptop;

import java.util.List;

import deadlock_api_client.apis.InfoApi;
import deadlock_api_client.apis.PlayersApi;
import deadlock_api_client.infrastructure.ClientException;
import deadlock_api_client.infrastructure.ServerException;
import deadlock_api_client.models.HeroStats;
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
            //List<Integer> heroIds;
            
           List<Integer> myId = new java.util.ArrayList<>();
           myId.add(accountId);
            // heroIds = history.stream().map(entry -> entry.getAccountId()).distinct().toList();
            List<HeroStats> recentHistory = playersApi.playerHeroStats(myId, "1", (long)accountId, 0L, 0L, 0L, 0L, 0L,0,0,0L,0L);
            System.out.println("Got response!");
            System.out.println("Match History (" + history.size() + " matches):");
            int a = 0;
            for (PlayerMatchHistoryEntry entry : history) {
                
                if(a == 2 ){
                    break;
                }
                a++;
                System.out.println("    Match ID: " + entry.getMatchId());
                System.out.println("  - Match Result: " + entry.getMatchResult());
                System.out.println("entry: " + entry);
                System.out.println("    Kills: " + entry.getPlayerKills());
                System.out.println("    Deaths: " + entry.getPlayerDeaths());     
                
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