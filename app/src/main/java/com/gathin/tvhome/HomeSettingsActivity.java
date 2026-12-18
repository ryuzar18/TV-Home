package com.gathin.tvhome;

import android.app.Activity;
import android.app.role.RoleManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

/** Lets the user change HOME through the system UI, without shell or privileged permissions. The picker is translucent
 *  on Android 14 (permissioncontroller), so this stays behind it as a black backdrop: over Home, its text sat on the
 *  tiles. */
public class HomeSettingsActivity extends Activity {
    @Override
    protected void attachBaseContext(android.content.Context base) {
        super.attachBaseContext(LauncherLocale.wrap(base));   // locale
    }

    private boolean left;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (state != null) { left = true; return; }
        // Ishar fork: ask the system for the HOME role directly (a dialog), because Google TV
        // firmware can hide ACTION_HOME_SETTINGS entirely. Fall back to the settings picker.
        if (Build.VERSION.SDK_INT >= 29) {
            RoleManager rm = getSystemService(RoleManager.class);
            if (rm != null && rm.isRoleAvailable(RoleManager.ROLE_HOME) && !rm.isRoleHeld(RoleManager.ROLE_HOME)) {
                try {
                    startActivityForResult(rm.createRequestRoleIntent(RoleManager.ROLE_HOME), 7);
                    Toast.makeText(this, R.string.home_settings_help, Toast.LENGTH_LONG).show();
                    return;
                } catch (ActivityNotFoundException | SecurityException ignored) { }
            }
        }
        openHomeSettings();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 7 && resultCode != RESULT_OK) openHomeSettings();
        left = true;
    }

    private void openHomeSettings() {
        try {
            startActivity(new Intent(Settings.ACTION_HOME_SETTINGS));
            Toast.makeText(this, R.string.home_settings_help, Toast.LENGTH_LONG).show();
        } catch (ActivityNotFoundException | SecurityException unavailable) {
            Toast.makeText(this, R.string.not_available, Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        left = true;
    }

    /** Back from the picker: this screen was only the backdrop. */
    @Override
    protected void onResume() {
        super.onResume();
        if (left) finish();
    }
}
