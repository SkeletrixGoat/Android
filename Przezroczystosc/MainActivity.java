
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

    // --------------------------------------------------------
    // KOLOR BAZOWY
    // static final = stała wspólna dla całej klasy, której nie można zmienić.
    // Color.parseColor("#FFFFFFFF") zamienia tekst #AARRGGBB na liczbę int (format ARGB):
    //   FF = alfa 255 (100% krycia), FF FF FF = biały.
    // Od tego koloru liczymy procenty: 100% = alfa 255, 50% = alfa 127, 0% = alfa 0.
    // --------------------------------------------------------
    private static final int biały = Color.parseColor("#FFFFFF");
    private static final int kolorPanelu = Color.parseColor("#FF121212");
    private static final int kolorTekstuPanelu = Color.parseColor("#FF00FF00");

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
                    applyAlpha(progress);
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
            // Ograniczamy wartość do zakresu 0-100:
            // Math.min() wybiera mniejsza z dwoch wartosci
            //   Math.min(100, ...) = nie więcej niż 100
            //   Math.max(0, ...)       = nie mniej niż 0
            kwadratAlpha = Math.min(100, kwadratAlpha + 10);
            float pomocnicza = kwadratAlpha / 100f;
            kwadrat.setAlpha(pomocnicza);
            tvKwadratInfo.setText(kwadratAlpha + "%");
        });

        odejmij10.setOnClickListener(v -> {
            kwadratAlpha = Math.max(0, kwadratAlpha - 10);
            float pomocnicza = kwadratAlpha / 100f;
            kwadrat.setAlpha(pomocnicza);
            tvKwadratInfo.setText(kwadratAlpha + "%");
        });


        // ZAD 3
        tvPanelTekst = findViewById(R.id.tvPanelTekst);
        radioGroup = findViewById(R.id.radioGroup);
        seekPanelAlpha = findViewById(R.id.seekPanelAlpha);
        tvPanelInfo = findViewById(R.id.tvPanelInfo);
        panel = findViewById(R.id.panel);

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
        // ---- Obliczenie alfy ----
        // Color.alpha(bialy) wyciąga kanał alfa z koloru bazowego (tu 255).
        // Skalujemy go przez percent / 100:
        //   100% daje 255, 50% daje 127, 0% daje 0.
        // KOLEJNOŚĆ MA ZNACZENIE: najpierw mnożymy, potem dzielimy.
        // Zapis percent / 100 * 255 byłby błędny, bo dzielenie liczb całkowitych
        // dałoby 0 (dla percent poniżej 100) i napis zawsze by znikał.
        // Wynik zawsze mieści się w 0-255, więc setAlphaComponent nie rzuci wyjątku.
        int alpha = Color.alpha(biały) * percent / 100;
        tvNapis.setTextColor(ColorUtils.setAlphaComponent(biały, alpha));
        tvInfo.setText(percent + "%");
    }


    // ZAD 3
    private void applyPanelAlpha(int percent) {

        int alpha = Color.alpha(kolorPanelu) * percent / 100;

        // Przywracamy pełne krycie poprzednich elementów.
        panel.setAlpha(1f);
        tvPanelTekst.setTextColor(kolorTekstuPanelu);

        // Tylko tło: przezroczyste staje się samo tło,
        // a tekst i przycisk pozostają w pełni widoczne.
        if (radioGroup.getCheckedRadioButtonId() == R.id.rbTlo) {
            panel.setBackgroundColor(ColorUtils.setAlphaComponent(kolorPanelu, alpha));
        }

        // Tylko tekst: zmieniamy przezroczystość samego napisu.
        else if (radioGroup.getCheckedRadioButtonId() == R.id.rbTekst) {
            tvPanelTekst.setTextColor(ColorUtils.setAlphaComponent(kolorTekstuPanelu, alpha));
        }

        // Cały panel: przezroczyste staje się wszystko w panelu,
        // czyli tło, tekst oraz przycisk.
        else if (radioGroup.getCheckedRadioButtonId() == R.id.rbCaly) {
            panel.setAlpha(percent / 100f);
        }

        tvPanelInfo.setText(percent + "%");
    }
}
