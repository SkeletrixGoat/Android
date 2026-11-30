
package com.example.przezroczystosc;

import android.graphics.Color;                    // narzędzia do kolorów: parseColor(), alpha()
import android.os.Bundle;                         // paczka z zapisanym stanem aktywności (onCreate)
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;               // typ naszego panelu
import android.widget.RadioGroup;                 // grupa przycisków radiowych
import android.widget.SeekBar;                    // suwak
import android.widget.TextView;                   // napis

import androidx.appcompat.app.AppCompatActivity;  // bazowa klasa ekranu
import androidx.core.graphics.ColorUtils;         // setAlphaComponent(): podmiana kanału alfa w kolorze

public class MainActivity extends AppCompatActivity {

    private static final int BASE_COLOR = Color.parseColor("#FFFFFF");
    private static final int KWADRAT_BASE_COLOR = Color.parseColor("#AA00BB");
    private static final int PANEL_BASE_COLOR = Color.parseColor("#FF121212");

    // ZAD 1
    private TextView tvNapis;
    private TextView tvInfo;
    private SeekBar seekAlpha;

    // ZAD 2
    private View kwadrat;
    private Button dodaj10;
    private Button odejmij10;
    private TextView tvKwadratInfo;
    private int kwadratAlpha = 100;

    // ZAD 3
    private LinearLayout panel;
    private TextView tvPanelTekst;
    private RadioGroup radioGroup;
    private SeekBar seekPanelAlpha;
    private TextView tvPanelInfo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ZAD 1
        tvNapis = findViewById(R.id.tvNapis);
        tvInfo = findViewById(R.id.tvInfo);
        seekAlpha = findViewById(R.id.seekAlpha);

        seekAlpha.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    applyAlpha(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });


        // ZAD 2
        kwadrat = findViewById(R.id.kwadrat);
        dodaj10 = findViewById(R.id.dodaj10);
        odejmij10 = findViewById(R.id.odejmij10);
        tvKwadratInfo = findViewById(R.id.tvKwadratInfo);

        dodaj10.setOnClickListener(v -> {
            kwadratAlpha = Math.min(100, kwadratAlpha + 10);
            kwadrat.setAlpha(kwadratAlpha / 100f);
            tvKwadratInfo.setText(kwadratAlpha + "%");
        });

        odejmij10.setOnClickListener(v -> {
            kwadratAlpha = Math.max(0, kwadratAlpha - 10);
            kwadrat.setAlpha(kwadratAlpha / 100f);
            tvKwadratInfo.setText(kwadratAlpha + "%");
        });


        // ZAD 3
        panel = findViewById(R.id.panel);
        tvPanelTekst = findViewById(R.id.tvPanelTekst);
        radioGroup = findViewById(R.id.radioGroup);
        seekPanelAlpha = findViewById(R.id.seekPanelAlpha);
        tvPanelInfo = findViewById(R.id.tvPanelInfo);

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            applyPanelAlpha(seekPanelAlpha.getProgress());
        });

        seekPanelAlpha.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    applyPanelAlpha(progress);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        applyPanelAlpha(100);
    }


    // ZAD 1
    private void applyAlpha(int percent) {
        int alpha = Color.alpha(BASE_COLOR) * percent / 100;
        tvNapis.setTextColor(ColorUtils.setAlphaComponent(BASE_COLOR, alpha));
        tvInfo.setText(percent + "%");
    }


    // ZAD 3
    private void applyPanelAlpha(int percent) {

        int alpha = Color.alpha(PANEL_BASE_COLOR) * percent / 100;

        // Przywracamy pełne krycie poprzednich elementów.
        panel.setAlpha(1f);
        panel.setBackgroundColor(PANEL_BASE_COLOR);
        tvPanelTekst.setTextColor(Color.WHITE);

        // Tylko tło: przezroczyste staje się samo tło,
        // a tekst i przycisk pozostają w pełni widoczne.
        if (radioGroup.getCheckedRadioButtonId() == R.id.rbTlo) {
            panel.setBackgroundColor(ColorUtils.setAlphaComponent(PANEL_BASE_COLOR, alpha));
        }

        // Tylko tekst: zmieniamy przezroczystość samego napisu.
        else if (radioGroup.getCheckedRadioButtonId() == R.id.rbTekst) {
            tvPanelTekst.setTextColor(ColorUtils.setAlphaComponent(Color.WHITE, alpha));
        }

        // Cały panel: przezroczyste staje się wszystko w panelu,
        // czyli tło, tekst oraz przycisk.
        else if (radioGroup.getCheckedRadioButtonId() == R.id.rbCaly) {
            panel.setAlpha(percent / 100f);
        }

        tvPanelInfo.setText(percent + "%");
    }
}
