package com.example.projet_m2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.chip.Chip;

public class Question_page1 extends AppCompatActivity {

    private static final String TAG = "App_repas";
    private RadioButton RBQ1C1;
    private RadioButton RBQ1C2;
    private Button btnsuiv1;
    private Chip chipQ1C1;
    private Chip chipQ1C2;
    private Button btnquit1;
    private Button btnsauvQ1;
    private Button btnsauvQ2;

    private boolean autoSuivi; //provient de main switch

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_question_page1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnsuiv1 = findViewById(R.id.bt_suiv1);
        RBQ1C1 = findViewById(R.id.rb_Q1S1);
        RBQ1C2 = findViewById(R.id.rb_Q1S2);
        chipQ1C1 = findViewById(R.id.chip_Q2C1);
        chipQ1C2 = findViewById(R.id.chip_Q2C2);
        btnquit1 = findViewById(R.id.btn_quit1);

        btnsauvQ1 = findViewById(R.id.btn_sauvQ1);
        btnsauvQ2 = findViewById(R.id.btn_sauvQ2);

        autoSuivi = getIntent().getBooleanExtra("auto_suivi", false);
        Log.d(TAG, "App_repas:etat switch ");

        btnsuiv1.setOnClickListener(v -> suivPage(Question_page2));
        btnquit1.setOnClickListener(v -> exitApp());


    //SAUVEGARDE QUESTION//////////////
    //Manuel
        btnsauvQ1.setOnClickListener(v -> saveQuestion1());
        btnsauvQ2.setOnClickListener(v -> saveQuestion2());

        if (autoSuivi) {
            RBQ1C1.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) saveQuestion1();
            });
            RBQ1C2.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) saveQuestion1();
            });

            chipQ1C1.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) saveQuestion2();
            });
            chipQ1C2.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) saveQuestion2();
            });
        }
    }
    // Sauvegarde Q1 (RadioButtons)
    private void saveQuestion1() {
        String result = "";
        if (RBQ1C1.isChecked()) result = "Q1 : Choix 1";
        if (RBQ1C2.isChecked()) result = "Q1 : Choix 2";
        Log.d(TAG, "saveQuestion1: Response Q1 sauver (comme rayan)");
        //SQLite)
    }
        // Sauvegarde Q2 (Chips)
    private void saveQuestion2() {
        StringBuilder result = new StringBuilder("Q2 : ");
        if (chipQ1C1.isChecked()) result.append("Choix 1 ");
        if (chipQ1C2.isChecked()) result.append("Choix 2 ");

        Log.d(TAG, "Réponse Q2 sauvegardée : ");
        // ==> SQLite
    }

    /// //////////////////////////////////////
    public void suivPage(View v) {
        Log.d(TAG, "App_repas: bouton next clique");
        Intent intent = new Intent(this, Question_page2.class); //doit aller a la page suivante en gardant les info de avant
        startActivity(intent);
    }

    private void exitApp() {
        Log.d(TAG, "App_repas: bouton quit cliqué");
        finish(); // Ferme l’activité

    }
}