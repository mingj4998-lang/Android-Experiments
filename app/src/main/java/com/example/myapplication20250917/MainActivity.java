package com.example.myapplication20250917;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



public class MainActivity extends AppCompatActivity {

    Button button1;//创建一个Button控件变量用于调用xml中的btton控件，为其定义操作
    TextView textView4,textView5,textView6;
    RatingBar ratingBar;
    CalendarView calendarView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);//此处在Java文件中导入了xml整个文件
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    button1=findViewById(R.id.button);//将Java中button控件与xml中关联起来

    textView6=findViewById(R.id.textView6);
    textView4=findViewById(R.id.textView4);
    textView5=findViewById(R.id.textView5);

    ratingBar=findViewById(R.id.RatingBar1);

    calendarView=findViewById(R.id.calendarView);

    calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
        @Override
        public void onSelectedDayChange(@NonNull CalendarView view, int year, int month, int dayOfMonth) {
            textView5.setText(year+"年"+month+"月"+dayOfMonth+"日");
        }
    });

    textView4.setText("");
    ratingBar.setOnRatingBarChangeListener(new RatingBar.OnRatingBarChangeListener() {
        @Override
        public void onRatingChanged(RatingBar ratingBar, float rating, boolean fromUser) {
            String displyText=String.format("您给出了%.1f星评价",rating);
            textView4.setText(displyText);
        }
    });

    button1.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
                textView6.setText("welcome to my world!");
        }
    });

    }

}