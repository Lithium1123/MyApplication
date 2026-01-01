package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    Button button1, button2;
    TextView textView1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d("lwj","OnCreate(A3)");

        button1 = findViewById(R.id.button2);
        button2 = findViewById(R.id.button4);
        textView1 = findViewById(R.id.textView3);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
                intent.putExtra("name","hubu");

                startActivity(intent);
            }
        });

    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("lwj","onRestart(A3)");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("lwj","onStop(A3)");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("lwj","onStart(A3)");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("lwj","onPause(A3)");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("lwj","onDestroy(A3)");
    }
}