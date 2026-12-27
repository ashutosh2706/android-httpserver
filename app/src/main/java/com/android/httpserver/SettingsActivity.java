package com.android.httpserver;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

public class SettingsActivity extends AppCompatActivity {

    private SwitchCompat switchEnable;
    private TextView txtLoginCode;

    private SharedPreferences preferences;

    private static final String PREF_NAME = "AppSettings";
    private static final String KEY_ANONYMOUS_ACCESS = "anonymous_access";
    private static final String KEY_PASSWORD = "login_code";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Settings");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        switchEnable = findViewById(R.id.anonymousConnectionSwitch);
        txtLoginCode = findViewById(R.id.txtLoginCode);
        preferences = getSharedPreferences(
                PREF_NAME,
                MODE_PRIVATE
        );

        boolean anonymousEnabled =
                preferences.getBoolean(KEY_ANONYMOUS_ACCESS, true);

        String savedValue =
                preferences.getString(KEY_PASSWORD, "0000");

        switchEnable.setChecked(anonymousEnabled);

        updateLoginCodeDisplay(savedValue);
        updateLoginCodeState(anonymousEnabled);

        // Switch listener
        switchEnable.setOnCheckedChangeListener((buttonView, isChecked) -> {

            preferences.edit()
                    .putBoolean(KEY_ANONYMOUS_ACCESS, isChecked)
                    .apply();

            updateLoginCodeState(isChecked);
        });

        // Click to edit login code
        txtLoginCode.setOnClickListener(v -> {

            if (!switchEnable.isChecked()) {
                showLoginCodeDialog();
            }

        });
    }

    private void updateLoginCodeState(boolean anonymousEnabled) {
        boolean enabled = !anonymousEnabled;
        txtLoginCode.setEnabled(enabled);
        txtLoginCode.setAlpha(enabled ? 1.0f : 0.5f);
    }

    private void updateLoginCodeDisplay(String value) {
        if (value == null || value.isEmpty()) {
            txtLoginCode.setText("Not configured");
        } else {
            txtLoginCode.setText(value);
        }
    }

    private void showLoginCodeDialog() {

        String currentValue = preferences.getString(KEY_PASSWORD, "0000");

        EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setSingleLine(true);
        input.setText(currentValue);
        input.setSelection(input.length());
        input.setHint("Enter password");

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Connection password")
                .setView(input)
                .setPositiveButton("Save", null)
                .setNegativeButton("Cancel", null)
                .create();

        dialog.setOnShowListener(d -> {

            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {

                        String newValue = input.getText()
                                .toString()
                                .trim();

                        // Save value
                        preferences.edit()
                                .putString(KEY_PASSWORD, newValue)
                                .apply();

                        // Update displayed value
                        updateLoginCodeDisplay(newValue);
                        dialog.dismiss();
                    });

        });

        dialog.show();
    }
}
