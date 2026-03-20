package com.example.citysync;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Ορισμός του XML layout
        setContentView(R.layout.activity_main);

        // Σύνδεση με το κουμπί αναφοράς προβλήματος (FAB)
        FloatingActionButton fabReport = findViewById(R.id.fab_report);
        
        fabReport.setOnClickListener(view -> {
            // Λογική ανοίγματος της φόρμας
            Toast.makeText(MainActivity.this, "Άνοιγμα φόρμας αναφοράς προβλήματος!", Toast.LENGTH_SHORT).show();
        });
        
        // Σημείωση: Η αρχικοποίηση του χάρτη και του Firebase θα γίνει στα επόμενα στάδια.
    }
}
