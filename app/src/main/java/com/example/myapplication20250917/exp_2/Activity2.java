package com.example.myapplication20250917.exp_2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication20250917.R;

public class Activity2 extends AppCompatActivity {

    TextView textView;
    Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d("zjm","onCreate()2...");
        Toast.makeText(getApplicationContext(),"onCreate()2...",Toast.LENGTH_LONG).show();

        textView=findViewById(R.id.textView1);
        button=findViewById(R.id.returnbutton1);

        Intent intent=getIntent();
        String string=intent.getStringExtra("name")+"-"
                +intent.getIntExtra("age",1);

        textView.setText(string);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
    @Override
    protected void onStart(){
        super.onStart();
        Log.d("zjm","onStart()2...");
        Toast.makeText(getApplicationContext(),"onStart()2...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onResume(){
        super.onResume();
        Log.d("zjm","onResume()2...");
        Toast.makeText(getApplicationContext(),"onResume()2...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onStop(){
        super.onStop();
        Log.d("zjm","onStop()2...");
        Toast.makeText(getApplicationContext(),"onStop()2...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onRestart(){
        super.onRestart();
        Log.d("zjm","onRestart()2...");
        Toast.makeText(getApplicationContext(),"onRestart()2...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onPause(){
        super.onPause();
        Log.d("zjm","onPause()2...");
        Toast.makeText(getApplicationContext(),"onPause()2...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("zjm","onDestroy()2...");
        Toast.makeText(getApplicationContext(),"onDestory()2...",Toast.LENGTH_LONG).show();
    }
}