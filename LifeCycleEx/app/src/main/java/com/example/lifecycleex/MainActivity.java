package com.example.lifecycleex;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView txtCreate;
    TextView txtResume;
    TextView txtSave;
    TextView txtRestore;

    private int count=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        txtCreate = findViewById(R.id.txtCreate);
        txtResume = findViewById(R.id.txtResume);
        txtSave = findViewById(R.id.txtSave);

        txtCreate.setText(" Created: "+count);
        Log.d("TAG","onCreate");

        Button btnReset = findViewById(R.id.btnReset);

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                count = 0;
                txtCreate.setText(" Created: "+count);
                txtResume.setText(" Resume: "+count);
                txtSave.setText(" Save: "+count);
            }
        });

    }
    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("TAG","onRestart");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("TAG","onStart");
    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        count=savedInstanceState.getInt("Counter");
        Log.d("TAG",count+" Counter was restored");
    }

    @Override
    protected void onResume() {
        super.onResume();
        count++;
        txtResume.setText("Resume Counter: "+ count);
        Log.d("TAG","onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("TAG","onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("TAG","onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("TAG","onDestroy");
    }


    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("Counter",count);
        txtSave.setText("Save Counter: "+ count);
        Log.d("TAG",count+" Counter  was saved ");
    }
}