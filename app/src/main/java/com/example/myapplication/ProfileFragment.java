package com.example.myapplication;

import androidx.fragment.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class ProfileFragment extends Fragment {

    private TextView tvUsername, tvEmail;
    private SharedPreferences sharedPreferences;
    private SharedPreferences.OnSharedPreferenceChangeListener preferenceChangeListener;
    private static final String PREFS_NAME = "UserPrefs";
    private static final String KEY_USERNAME = "username_key";
    private static final String KEY_EMAIL = "email_key";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Get SharedPreferences instance 
        sharedPreferences = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        tvUsername = view.findViewById(R.id.tv_profile_username);
        tvEmail = view.findViewById(R.id.tv_profile_email);

        // Initialize the listener for dynamic updates
        preferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() {
            @Override
            public void onSharedPreferenceChanged(SharedPreferences sp, String key) {
                // This ensures dynamic updates whenever data changes in Fragment 1 
                updateProfileUI();
            }
        };

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Register the listener to receive updates when this fragment is active 
        sharedPreferences.registerOnSharedPreferenceChangeListener(preferenceChangeListener);
        updateProfileUI(); // Load data on start/resume
    }

    @Override
    public void onPause() {
        super.onPause();
        // Unregister the listener to prevent memory leaks
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(preferenceChangeListener);
    }

    private void updateProfileUI() {
        // Retrieve and display persistent data [cite: 14, 23]
        String username = sharedPreferences.getString(KEY_USERNAME, "Username Not Set");
        String email = sharedPreferences.getString(KEY_EMAIL, "Email Not Set");

        tvUsername.setText("Username: " + username);
        tvEmail.setText("Email: " + email);
    }
}