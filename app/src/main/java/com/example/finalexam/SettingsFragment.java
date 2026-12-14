package com.example.finalexam;

import android.os.Bundle;
import android.text.InputType;
import android.widget.Toast;

import androidx.preference.EditTextPreference;
import androidx.preference.PreferenceFragmentCompat;

public class SettingsFragment
        extends PreferenceFragmentCompat {

    @Override
    public void onCreatePreferences(
            Bundle savedInstanceState,
            String rootKey) {

        setPreferencesFromResource(
                R.xml.preferences, rootKey);

        // 나이 숫자 입력 설정
        EditTextPreference age =
                findPreference("age");

        if (age != null) {

            age.setOnBindEditTextListener(editText -> {

                editText.setInputType(
                        InputType.TYPE_CLASS_NUMBER);
            });

            age.setOnPreferenceChangeListener(
                    (preference, newValue) -> {

                        try {
                            int value = Integer.parseInt(
                                    newValue.toString());

                            if (value > 0 && value <= 150) {
                                return true;
                            }

                        } catch (NumberFormatException ignored) {
                        }

                        Toast.makeText(requireContext(),
                                "올바른 나이를 입력하세요.",
                                Toast.LENGTH_SHORT).show();

                        return false;
                    });
        }
    }
}