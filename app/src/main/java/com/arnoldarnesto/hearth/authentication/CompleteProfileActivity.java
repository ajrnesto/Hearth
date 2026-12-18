package com.arnoldarnesto.hearth.authentication;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.arnoldarnesto.hearth.R;
import com.arnoldarnesto.hearth.methods.MyMethods;
import com.arnoldarnesto.hearth.methods.UserProfile;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/**
 * Shown after logging in with an account that has no Hearth profile yet.
 * LoginActivity stays underneath and continues the login when this screen closes.
 */
public class CompleteProfileActivity extends AppCompatActivity {

    private TextInputEditText etFirstName, etFamilyName;
    private MaterialButton btnContinue;
    private CircularProgressIndicator progress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complete_profile);

        etFirstName = findViewById(R.id.etFirstName);
        etFamilyName = findViewById(R.id.etFamilyName);
        btnContinue = findViewById(R.id.btnContinue);
        progress = findViewById(R.id.progress);

        btnContinue.setOnClickListener(view -> saveProfile());
        findViewById(R.id.btnLogout).setOnClickListener(view -> logout());
    }

    private void saveProfile() {
        String firstname = etFirstName.getText().toString().trim();
        String familyname = etFamilyName.getText().toString().trim();

        if (TextUtils.isEmpty(firstname) || TextUtils.isEmpty(familyname)) {
            MyMethods.Generate.warningDialog(this, "Incomplete profile", "Please fill out all fields");
            return;
        }

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            finish();
            return;
        }

        setLoading(true);
        UserProfile.create(user.getUid(), firstname, familyname).addOnCompleteListener(this, task -> {
            if (task.isSuccessful()) {
                finish();
            }
            else {
                setLoading(false);
                MyMethods.Generate.warningDialog(this, "Could not save your profile", "Please try again later");
            }
        });
    }

    private void setLoading(boolean isLoading) {
        progress.setVisibility(isLoading ? View.VISIBLE : View.INVISIBLE);
        btnContinue.setEnabled(!isLoading);
    }

    private void logout() {
        // without signing out, LoginActivity would send the user straight back here
        FirebaseAuth.getInstance().signOut();
        finish();
    }

    @Override
    public void onBackPressed() {
        logout();
    }
}
