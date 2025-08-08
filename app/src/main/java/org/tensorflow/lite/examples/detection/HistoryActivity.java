package org.tensorflow.lite.examples.detection;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_history);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        SharedPreferences sharedPreferences = getSharedPreferences(getString(R.string.tfe_od_app_name), MODE_PRIVATE);
        List<String> historyList = List.copyOf(sharedPreferences.getStringSet("history", new HashSet<>()));

        ListView historyListView = findViewById(R.id.history_list_view);
        ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(this,
                R.layout.history_item, R.id.txtName, historyList);
        historyListView.setAdapter(arrayAdapter);

    }
}