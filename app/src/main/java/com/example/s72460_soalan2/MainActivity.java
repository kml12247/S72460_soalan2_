package com.example.s72460_soalan2;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private int counter = 0;//initialize the count
    private static final String KEY_COUNTER = "counter";
    private TextView counterTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate called");
        setContentView(R.layout.activity_main);

        counterTextView = findViewById(R.id.counterTextView);

        if (savedInstanceState != null) {
            // Recreated sebab skrin rotation then dia akak increment by 1
            counter = savedInstanceState.getInt(KEY_COUNTER) + 1;
        } else {
            // launched untuk pertama kali
            counter = 0;
        }
// akan display bilangan counter
        counterTextView.setText(String.valueOf(counter));
    }

    protected void onStart(){
        super.onStart();
        Log.d(TAG, "onStart called");
    }

    protected void onResume(){
        super.onResume();
        Log.d(TAG, "onResume called");
    }

    protected void onPause(){
        super.onPause();
        Log.d(TAG, "onPause called");
    }

    protected void onStop(){
        super.onStop();
        Log.d(TAG, "onStop called");
    }

    protected void onDestroy(){
        super.onDestroy();
        Log.d(TAG, "onDestroy called");
    }
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState called");
        outState.putInt(KEY_COUNTER, counter);
    }
}