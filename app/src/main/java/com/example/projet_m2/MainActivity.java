package com.example.projet_m2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "App_repas";

    private Button btnstart ;
    private Switch swtautosuiv ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        btnstart = findViewById(R.id.btn_start);
        swtautosuiv=findViewById(R.id.swt_autosuiv);

        btnstart.setOnClickListener(v -> startapp(v));
        swtautosuiv.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Log.d(TAG, "Switch: have action done ");
        });

    }
    public void startapp(View v){
        Log.d(TAG, "App_repas: bouton startclique");
        Intent intent = new Intent(this, Question_page1.class);
        //info sur le switch
        intent.putExtra("auto_suivi", swtautosuiv.isChecked());
        startActivity(intent);
    }


}