package com.arnoldarnesto.hearth.methods;

import com.arnoldarnesto.hearth.objects.FamilyMember;
import com.arnoldarnesto.hearth.objects.Leaderboard;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

/**
 * Single source of truth for database paths: {type}/{family code or user uid}/...
 * Keep in sync with database.rules.json in the firebase-shared repo.
 */
public final class HearthDB {

    public static final String ROOT = "apps/hearth";

    private static final HearthDB INSTANCE = new HearthDB();

    private HearthDB() {
    }

    public static HearthDB getInstance() {
        return INSTANCE;
    }

    private DatabaseReference node(String type) {
        return FirebaseDatabase.getInstance().getReference(ROOT).child(type);
    }

    // a single update, so that a family is either created completely or not at all
    public Task<Void> createFamily(String familyCode, String familyName, String photoUrl, FamilyMember admin) {
        Map<String, Object> family = new HashMap<>();
        family.put("familycode", familyCode);
        family.put("familyname", familyName);
        family.put("photourl", photoUrl);

        Map<String, Object> paths = new HashMap<>();
        paths.put("families/" + familyCode, family);
        paths.put("leaderboards/" + familyCode, new Leaderboard(familyName, 0, photoUrl));
        paths.put("familyMembers/" + familyCode + "/" + admin.getUid(), admin);
        paths.put("users/" + admin.getUid() + "/familycode", familyCode);
        return FirebaseDatabase.getInstance().getReference(ROOT).updateChildren(paths);
    }

    // start - family data, keyed by family code
    public DatabaseReference family(String familyCode) {
        return node("families").child(familyCode);
    }

    public DatabaseReference familyMembers(String familyCode) {
        return node("familyMembers").child(familyCode);
    }

    public DatabaseReference familyJoinRequests(String familyCode) {
        return node("familyJoinRequests").child(familyCode);
    }

    public DatabaseReference familyMissions(String familyCode) {
        return node("familyMissions").child(familyCode);
    }

    public DatabaseReference familyMissionsTemp(String familyCode) {
        return node("familyMissionsTemp").child(familyCode);
    }

    public DatabaseReference familyMissionLogs(String familyCode) {
        return node("familyMissionLogs").child(familyCode);
    }

    public DatabaseReference familyItems(String familyCode) {
        return node("familyItems").child(familyCode);
    }

    public DatabaseReference familyItemsTemp(String familyCode) {
        return node("familyItemsTemp").child(familyCode);
    }

    public DatabaseReference familyOrders(String familyCode) {
        return node("familyOrders").child(familyCode);
    }

    public DatabaseReference familyChat(String familyCode) {
        return node("familyChat").child(familyCode);
    }

    public DatabaseReference familyLastMessage(String familyCode) {
        return node("familyLastMessage").child(familyCode);
    }

    public DatabaseReference leaderboards() {
        return node("leaderboards");
    }

    public DatabaseReference leaderboard(String familyCode) {
        return leaderboards().child(familyCode);
    }
    // end - family data

    // start - user data, keyed by user uid
    public DatabaseReference user(String uid) {
        return node("users").child(uid);
    }

    public DatabaseReference userGold(String uid) {
        return node("userGold").child(uid);
    }

    public DatabaseReference userXp(String uid) {
        return node("userXp").child(uid);
    }

    public DatabaseReference userAlarms(String uid) {
        return node("userAlarms").child(uid);
    }

    public DatabaseReference userMissionsCompleted(String uid) {
        return node("userMissionsCompleted").child(uid);
    }

    public DatabaseReference userCompletedOrders(String uid) {
        return node("userCompletedOrders").child(uid);
    }

    public DatabaseReference userJoinRequest(String uid) {
        return node("userJoinRequests").child(uid);
    }
    // end - user data
}
