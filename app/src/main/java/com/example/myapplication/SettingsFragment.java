package com.example.myapplication;

import androidx.fragment.app.Fragment;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SettingsFragment extends Fragment {

    private EditText etUsername, etEmail;
    private Button btnSave, btnReset;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "UserPrefs";
    private static final String KEY_USERNAME = "username_key";
    private static final String KEY_EMAIL = "email_key";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        // Get SharedPreferences instance 
        sharedPreferences = requireActivity().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        etUsername = view.findViewById(R.id.et_username);
        etEmail = view.findViewById(R.id.et_email);
        btnSave = view.findViewById(R.id.btn_save);
        btnReset = view.findViewById(R.id.btn_reset);

        // Load existing preferences to populate fields (optional, but good UX)
        etUsername.setText(sharedPreferences.getString(KEY_USERNAME, ""));
        etEmail.setText(sharedPreferences.getString(KEY_EMAIL, ""));

        // Save Preferences Button Logic [cite: 12]
        btnSave.setOnClickListener(v -> savePreferences());

        // Reset Preferences Button Logic (Bonus Task) 
        btnReset.setOnClickListener(v -> resetPreferences());

        return view;
    }

    private void savePreferences() {
        String username = etUsername.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        // Data Validation [cite: 20]
        if (username.isEmpty() || email.isEmpty()) {
            Toast.makeText(getContext(), "Username and Email cannot be empty.", Toast.LENGTH_SHORT).show();
            return;
        }
        // Basic Email Validation (can be more complex)
        if (!email.contains("@")) {
            Toast.makeText(getContext(), "Please enter a valid email.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save Data using SharedPreferences.Editor 
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_USERNAME, username);
        editor.putString(KEY_EMAIL, email);
        editor.apply(); // Use apply() for asynchronous saving

        // Confirmation Message 
        Toast.makeText(getContext(), "Preferences saved successfully!", Toast.LENGTH_SHORT).show();
    }

    private void resetPreferences() {
        // Clear stored preferences using clear() 
        sharedPreferences.edit().clear().apply();

        // Clear UI fields
        etUsername.setText("");
        etEmail.setText("");

        Toast.makeText(getContext(), "Preferences reset and cleared!", Toast.LENGTH_SHORT).show();
    }
}