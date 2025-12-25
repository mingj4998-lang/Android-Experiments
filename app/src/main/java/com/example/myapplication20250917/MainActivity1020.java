package com.example.myapplication20250917;

import static android.app.ProgressDialog.show;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;


public class MainActivity1020 extends AppCompatActivity {

    FragmentManager fm;//设置fragment管理器

    TextView tv1,tv2,tv3;
    Fragment f1,f2,f3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main1020);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tv1=findViewById(R.id.tvfragment1);
        tv2=findViewById(R.id.tvfragment2);
        tv3=findViewById(R.id.tvfragment3);

        f1=new Fragment_1();
        f2=new Fragment_2();
        f3=new Fragment_3();

        // 使用 getSupportFragmentManager() 而不是 getFragmentManager()
        fm = getSupportFragmentManager();

        FragmentTransaction ft=fm.beginTransaction();     //交互

        // 添加一个 Fragment 实例，并为每个添加设置 tag
        ft.add(R.id.frame,f1)
                .add(R.id.frame,f2)
                .add(R.id.frame,f3)
                .commit();
     //   hide(ft);

        tv1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hide();
                show(f1);
            }
        });
        tv2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hide();
                show(f2);
            }
        });
        tv3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                hide();
                show(f3);
            }
        });

    }

    private void show(Fragment f) {
        FragmentTransaction ft=fm.beginTransaction();
        ft.show(f)
                .commit();
    }

    private void hide() {
        FragmentTransaction ft=fm.beginTransaction();
        ft.hide(f1)
                .hide(f2)
                .hide(f3)
                .commit();
    }



}