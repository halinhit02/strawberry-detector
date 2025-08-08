package org.tensorflow.lite.examples.detection;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class PlacesActivity extends AppCompatActivity {

    private Button btnLogin1;
    private Button btnLogin2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_places);
        //Button
        btnLogin1 = findViewById(R.id.btnLogin1);
        btnLogin2 = (Button) findViewById(R.id.btnLogin2);
        btnLogin1.setOnClickListener(view -> {
            Intent intent = new Intent(PlacesActivity.this, DetectorActivity.class);
            startActivity(intent);
        });
        btnLogin2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //Do something like "Navigate to second Activity"
                Intent intent = new Intent(PlacesActivity.this, HistoryActivity.class);
                startActivity(intent);
            }
        });
    }
}