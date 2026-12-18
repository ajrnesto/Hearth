package com.arnoldarnesto.hearth.methods;

import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;

import java.util.HashMap;
import java.util.Map;

public final class UserProfile {

    private static final String DEFAULT_PHOTO_URL = "https://2.bp.blogspot.com/-ZwYKR5Zu28s/U6Qo2qAjsqI/AAAAAAAAhkM/HkbDZEJwvPs/s400/omocha_robot.png";

    private UserProfile() {
    }

    // accounts are shared with other apps, so a signed in user might not have a Hearth profile yet
    public static boolean exists(DataSnapshot userSnapshot) {
        return userSnapshot.child("firstname").exists() && userSnapshot.child("familyname").exists();
    }

    public static Task<Void> create(String uid, String firstname, String familyname) {
        HearthDB hearthDB = HearthDB.getInstance();
        hearthDB.userGold(uid).setValue(0);
        hearthDB.userXp(uid).setValue(0);

        // written in one go, so that a profile is never left half-finished
        Map<String, Object> profile = new HashMap<>();
        profile.put("uid", uid);
        profile.put("firstname", capitalizeWords(firstname));
        profile.put("familyname", capitalizeWords(familyname));
        profile.put("photourl", DEFAULT_PHOTO_URL);
        return hearthDB.user(uid).updateChildren(profile);
    }

    private static String capitalizeWords(String name) {
        StringBuilder capitalized = new StringBuilder();
        for (String word : name.trim().split("\\s+")) {
            if (word.isEmpty()) {
                continue;
            }
            if (capitalized.length() > 0) {
                capitalized.append(" ");
            }
            capitalized.append(word.substring(0, 1).toUpperCase()).append(word.substring(1));
        }
        return capitalized.toString();
    }
}
