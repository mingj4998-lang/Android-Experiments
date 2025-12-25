package com.example.myapplication20250917.exp_2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication20250917.R;

public class Activity1 extends AppCompatActivity {
    TextView textView;
    Button button1,button2;

    //注册启动器对象，启动一个Activity并接收它的返回结果
    ActivityResultLauncher launcher=registerForActivityResult(new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
        @Override
        public void onActivityResult(ActivityResult o) {
            if(o.getResultCode()==3){
                String string=o.getData().getStringExtra("hint");
                textView.setText(string);
            }
        }
    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Log.d("zjm","onCreate()1...");
        Toast.makeText(getApplicationContext(),"onCreate()1...",Toast.LENGTH_LONG).show();

        textView=findViewById(R.id.textView1);
        button1=findViewById(R.id.dbutton1);
        button2=findViewById(R.id.dbutton2);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1=new Intent(Activity1.this,Activity2.class);

             //   intent.putExtra("name","zjm");
             //   intent.putExtra("age",20);
                Bundle bundle=new Bundle();
                bundle.putString("name","zjm");
                bundle.putInt("age",20);
                intent1.putExtras(bundle);
                startActivity(intent1);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent2=new Intent(Activity1.this,Activity3.class);
                launcher.launch(intent2);
            }
        });



    }


    @Override
    protected void onStart(){
        super.onStart();
        Log.d("zjm","onStart()1...");
        Toast.makeText(getApplicationContext(),"onStart()1...",Toast.LENGTH_LONG).show();
    }
    @Override
    protected void onResume(){
        super.onResume();
        Log.d("zjm","onResume()1...");
        Toast.makeText(getApplicationContext(),"onResume()1...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onStop(){
        super.onStop();
        Log.d("zjm","onStop()1...");
        Toast.makeText(getApplicationContext(),"onStop()1...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onRestart(){
         super.onRestart();

         Log.d("zjm","onRestart()1...");
         Toast.makeText(getApplicationContext(),"onRestart()1...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onPause(){
        super.onPause();
        Log.d("zjm","onPause()1...");
        Toast.makeText(getApplicationContext(),"onPause()1...",Toast.LENGTH_LONG).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("zjm","onDestroy()1...");
        Toast.makeText(getApplicationContext(),"onDestory()1...",Toast.LENGTH_LONG).show();
    }
}