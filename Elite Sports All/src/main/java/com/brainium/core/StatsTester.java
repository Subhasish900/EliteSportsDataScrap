package com.brainium.core;

public class StatsTester {
    public static void main(String[] args) {
        String playerId = args != null && args.length > 0 ? args[0] : "115161";
        String position = args != null && args.length > 1 ? args[1] : "";
        try {
            System.out.println("Fetching stats for playerId=" + playerId);
            String raw = EliteProspectsAPI.fetchStatsFromAPI(playerId);
            System.out.println("--- RAW RESPONSE START ---");
            System.out.println(raw);
            System.out.println("--- RAW RESPONSE END ---");

            System.out.println("Parsing...");
            String parsed = EliteProspectsAPI.parsePlayerStats(position, raw);
            System.out.println("--- PARSED OUTPUT START ---");
            System.out.println(parsed);
            System.out.println("--- PARSED OUTPUT END ---");
        } catch (Exception e) {
            System.err.println("Error during stats test: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
