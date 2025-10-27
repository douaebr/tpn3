package com.example.tpn3;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import android.view.Gravity;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 50, 50, 50);
        layout.setGravity(Gravity.CENTER);


        TextView titre = new TextView(this);
        titre.setText("Convertisseur Température");
        layout.addView(titre);


        EditText input = new EditText(this);
        input.setHint("Entrez la température");
        layout.addView(input);


        RadioGroup group = new RadioGroup(this);
        RadioButton rbCtoF = new RadioButton(this);
        rbCtoF.setText("Celsius → Fahrenheit");
        RadioButton rbFtoC = new RadioButton(this);
        rbFtoC.setText("Fahrenheit → Celsius");
        group.addView(rbCtoF);
        group.addView(rbFtoC);
        layout.addView(group);


        Button btnConvertir = new Button(this);
        btnConvertir.setText("Convertir");
        layout.addView(btnConvertir);

        TextView resultat = new TextView(this);
        layout.addView(resultat);

        btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texte = input.getText().toString();

                if (texte.isEmpty()) {
                    resultat.setText("Veuillez entrer une valeur !");
                    return;
                }

                double valeur = Double.parseDouble(texte);
                double res;

                if (rbCtoF.isChecked()) {
                    res = (valeur * 9 / 5) + 32;
                    resultat.setText(valeur + " °C = " + res + " °F");
                } else if (rbFtoC.isChecked()) {
                    res = (valeur - 32) / 1.8;
                    resultat.setText(valeur + " °F = " + res + " °C");
                } else {
                    resultat.setText("Choisissez un sens de conversion !");
                }
            }
        });

        setContentView(layout);
    }
}
