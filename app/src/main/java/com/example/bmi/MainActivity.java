package com.example.bmi;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
            EditText edtweightkg, edtheightft, edtheightin;
            Button btncal;
            TextView tvrslt;
            LinearLayout main;

            edtweightkg = findViewById(R.id.edtweightkg);
            edtheightft = findViewById(R.id.edtheightft);
            edtheightin = findViewById(R.id.edtheightin);
            btncal = findViewById(R.id.btncal);
            tvrslt = findViewById(R.id.tvrslt);
            main = findViewById(R.id.main);

            btncal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   int wt = Integer.parseInt(edtweightkg.getText().toString());
                   int ft = Integer.parseInt(edtheightft.getText().toString());
                   int in = Integer.parseInt(edtheightin.getText().toString());

                   int totalIn = ft*12 +in;
                   double totalCm = totalIn*2.53;
                   double totalM = totalCm/100;

                   double bmi = wt/(totalM*totalM);
                   if (bmi>25){
                       tvrslt.setText("You're Overweight!");

                   } else if (bmi<18){
                       tvrslt.setText("You're underweight");
                   } else {
                       tvrslt.setText("You're healthy");
                   }

                }
            });

        });
    }
}