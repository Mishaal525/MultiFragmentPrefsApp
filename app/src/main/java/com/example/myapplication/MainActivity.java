package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.appcompat.app.AppCompatActivity; // For AppCompatActivity
import androidx.fragment.app.Fragment;           // For Fragment class
import androidx.fragment.app.FragmentManager;     // For FragmentManager class
import android.os.Bundle;                        // For Bundle
import android.widget.Button;                    // For Button
import android.view.View;                        // For View (used in OnClickListener)

import com.google.android.material.tabs.TabLayout;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // activity_main must contain a FrameLayout (R.id.fragment_container)

        // Initial fragment load
        if (savedInstanceState == null) {
            loadFragment(new SettingsFragment());
        }

        Button btnSettings = findViewById(R.id.btn_settings_nav);
        Button btnProfile = findViewById(R.id.btn_profile_nav);

        // Navigation Bar/Buttons [cite: 18]
        btnSettings.setOnClickListener(v -> loadFragment(new SettingsFragment()));
        btnProfile.setOnClickListener(v -> loadFragment(new ProfileFragment()));
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment) // R.id.fragment_container is the ID of the FrameLayout in activity_main.xml
                .commit();
    }
}