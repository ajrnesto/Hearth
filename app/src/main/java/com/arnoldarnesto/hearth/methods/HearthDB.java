package com.arnoldarnesto.hearth.methods;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public final class HearthDB {

    public static final String ROOT = "apps/hearth";

    private static final HearthDB INSTANCE = new HearthDB();

    private HearthDB() {
    }

    public static HearthDB getInstance() {
        return INSTANCE;
    }

    public DatabaseReference getReference() {
        return FirebaseDatabase.getInstance().getReference(ROOT);
    }

    public DatabaseReference getReference(String path) {
        return getReference().child(path);
    }
}
