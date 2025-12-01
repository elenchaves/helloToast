package com.antonia.hellotoast;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editNome = findViewById(R.id.editNome);
        Button btnMostrar = findViewById(R.id.btnMostrar);

        btnMostrar.setOnClickListener(v -> {
            String nomeDigitado = editNome.getText().toString();

            Toast.makeText(
                MainActivity.this,
                "Olá, " + nomeDigitado,
                Toast.LENGTH_LONG
            ).show();
        });
    }
}
