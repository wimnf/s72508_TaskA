
package com.example.themefontprefslab;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {


    LinearLayout rootLayout;
    TextView txtTitle, txtPreview, txtFontLabel;
    Spinner spTheme;
    SeekBar seekFont;
    Button btnSave;
    Button btnReset;


    PrefManager pm;

    String[] themes = {"light", "dark", "blue"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Sets the main layout [cite: 99]

        rootLayout = findViewById(R.id.rootLayout);
        txtTitle = findViewById(R.id.txtTitle);
        txtPreview = findViewById(R.id.txtPreview);
        txtFontLabel = findViewById(R.id.txtFontLabel);
        spTheme = findViewById(R.id.spTheme);
        seekFont = findViewById(R.id.seekFont);
        btnSave = findViewById(R.id.btnSave);

        pm = new PrefManager(this);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                themes
        );
        spTheme.setAdapter(adapter);

        String savedTheme = pm.getTheme();
        int savedFontSize = safeFont(pm.getFontSize());

        spTheme.setSelection(themeIndex(savedTheme));
        seekFont.setProgress(savedFontSize);
        txtFontLabel.setText("Font Size: " + savedFontSize);

        applyTheme(savedTheme);
        applyFontSize(savedFontSize);

        btnSave.setOnClickListener(v -> {
            String selectedTheme = spTheme.getSelectedItem().toString();
            int selectedFont = safeFont(seekFont.getProgress());

            pm.saveSettings (selectedTheme, selectedFont);

            applyTheme(selectedTheme);
            applyFontSize(selectedFont);
            txtFontLabel.setText("Font Size: " + selectedFont);
        });

        btnReset = findViewById(R.id.btnReset);
        btnReset.setOnClickListener(v -> {

            String defaultTheme = "blue";
            int defaultFont = 18;

            pm.saveSettings(defaultTheme, defaultFont);

            spTheme.setSelection(themeIndex(defaultTheme));
            seekFont.setProgress(defaultFont);

            applyTheme(defaultTheme);
            applyFontSize(defaultFont);
            txtFontLabel.setText("Font Size: " + defaultFont);
        });


        seekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                txtFontLabel.setText("Font Size: " + safeFont(progress));
            }
            @Override public void onStartTrackingTouch (SeekBar seekBar) {}
            @Override public void onStopTrackingTouch (SeekBar seekBar) {}
        });
    }

    private int safeFont(int value) {
        return (value < 12) ? 12 : value;
    }


    private int themeIndex(String theme) {
        for (int i = 0; i < themes.length; i++) {
            if (themes[i].equals(theme)) return i;
        }
        return 2;
    }

    private void applyFontSize(int fontSize) {
        txtTitle.setTextSize(fontSize + 4);
        txtPreview.setTextSize(fontSize);
        txtFontLabel.setTextSize(Math.max(12, fontSize - 2));
    }

    private void applyTheme(String theme) {
        if (theme.equals("dark")) {
            rootLayout.setBackgroundColor(0xFF222222);
            txtTitle.setTextColor(0xFFFFFFFF);
            txtPreview.setTextColor(0xFFFFFFFF);
            txtFontLabel.setTextColor(0xFFFFFFFF);
        } else if (theme.equals("blue")) {
            rootLayout.setBackgroundColor(0xFF0D47A1);
            txtTitle.setTextColor(0xFFFFFFFF);
            txtPreview.setTextColor(0xFFFFFFFF);
            txtFontLabel.setTextColor(0xFFFFFFFF);
        } else {
            rootLayout.setBackgroundColor(0xFFFFFFFF);
            txtTitle.setTextColor(0xFF000000);
            txtPreview.setTextColor(0xFF000000);
            txtFontLabel.setTextColor(0xFF000000);
        }
    }
}