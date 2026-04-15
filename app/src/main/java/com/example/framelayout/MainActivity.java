package com.example.framelayout;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnSetor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSetor = findViewById(R.id.btnSetor);

        btnSetor.setOnClickListener(v ->
                Toast.makeText(this, "Tombol Setor diklik", Toast.LENGTH_SHORT).show()
        );
    }
}