package com.yukiho.cn.ui.settings;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;

import androidx.preference.PreferenceFragmentCompat;

import com.yukiho.cn.R;

public class InnerSettingsFragment extends PreferenceFragmentCompat {
    @SuppressLint("BatteryLife")
    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        setPreferencesFromResource(R.xml.settings_preferences, rootKey);

        androidx.preference.Preference keepApp = findPreference("keep_app_running");
        if (keepApp != null) {
            keepApp.setOnPreferenceClickListener(v -> {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
                intent.setData(Uri.parse("package:" + requireContext().getPackageName()));
                startActivity(intent);
                return true;
            });
        }
    }
}
