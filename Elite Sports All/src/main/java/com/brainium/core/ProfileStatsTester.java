package com.brainium.core;

import com.brainium.schema.PlayerProfile;

public class ProfileStatsTester {
    public static void main(String[] args) {
        String url = args != null && args.length > 0 ? args[0] : "https://www.eliteprospects.com/player/115161/dmytro-timashov";
        String playerId = args != null && args.length > 1 ? args[1] : "115161";
        try {
            System.out.println("Fetching profile for url=" + url + " id=" + playerId);
            PlayerProfile profile = ProfileScapper.getProfile(url, playerId);
            if (profile == null) {
                System.err.println("Profile returned null");
                return;
            }
            System.out.println("Profile userId=" + profile.userId + " userName=" + profile.userName + " position=" + profile.position);

            System.out.println("Fetching stats using profile.userId");
            String raw = EliteProspectsAPI.fetchStatsFromAPI(profile.userId);
            System.out.println("Raw length: " + (raw != null ? raw.length() : "null"));
            String parsed = EliteProspectsAPI.parsePlayerStats(profile.position, raw);
            System.out.println("Parsed: " + parsed.substring(0, Math.min(800, parsed.length())) + (parsed.length() > 800 ? "..." : ""));
        } catch (Exception e) {
            System.err.println("Error during profile stats test: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
