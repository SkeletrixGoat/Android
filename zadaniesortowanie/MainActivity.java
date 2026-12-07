package com.example.zadaniesortowanie;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText poleliczbowe;
    private Button sortuj;
    private Button wyczysc;
    private TextView polewyniku;
    private TextView polebledu;

    private int[] tablicaliczb = new int[10];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets paskisystemowe = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(paskisystemowe.left, paskisystemowe.top,
                    paskisystemowe.right, paskisystemowe.bottom);
            return insets;
        });

        poleliczbowe = findViewById(R.id.editLiczby);
        sortuj = findViewById(R.id.btnSortuj);
        wyczysc = findViewById(R.id.btnWyczysc);
        polewyniku = findViewById(R.id.txtWynik);
        polebledu = findViewById(R.id.txtBlad);

        sortuj.setOnClickListener(v -> {
            polewyniku.setText("");
            polebledu.setText("");

            String wpisanytekst = poleliczbowe.getText().toString().trim();

            if (wpisanytekst.isEmpty()) {
                polebledu.setText("Pole jest puste. Wpisz 10 liczb.");
            } else {
                wpisanytekst = wpisanytekst.replace(",", " ");
                String[] podzieloneliczby = wpisanytekst.split("\\s+");

                if (podzieloneliczby.length != 10) {
                    polebledu.setText("Podaj dokładnie 10 liczb. Podano: " + podzieloneliczby.length);
                } else {
                    try {
                        for (int i = 0; i < tablicaliczb.length; i++) {
                            tablicaliczb[i] = Integer.parseInt(podzieloneliczby[i]);
                        }
                        sortowaniebabelkowe(tablicaliczb);
                    } catch (NumberFormatException e) {
                        polebledu.setText("Błąd: wszystkie wartości muszą być liczbami całkowitymi.");
                    }
                }
            }
        });

        wyczysc.setOnClickListener(v -> {
            poleliczbowe.setText("");
            polewyniku.setText("");
            polebledu.setText("");
        });
    }

    public void wyswietlwynik(int[] tablicaliczb) {
        String tekstywyniku = "";

        for (int i = 0; i < tablicaliczb.length - 1; i++) {
            tekstywyniku += tablicaliczb[i] + ", ";
        }

        tekstywyniku += tablicaliczb[tablicaliczb.length - 1];
        polewyniku.setText(tekstywyniku);
    }

    public void sortowaniebabelkowe(int[] tablicaliczb) {
        for (int i = 0; i < tablicaliczb.length - 1; i++) {
            for (int j = 0; j < tablicaliczb.length - 1; j++) {
                int poprzednialiczba = tablicaliczb[j];

                if (poprzednialiczba < tablicaliczb[j + 1]) {
                    tablicaliczb[j] = tablicaliczb[j + 1];
                    tablicaliczb[j + 1] = poprzednialiczba;
                }
            }
        }

        wyswietlwynik(tablicaliczb);
    }
}
