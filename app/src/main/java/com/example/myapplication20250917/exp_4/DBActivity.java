package com.example.myapplication20250917.exp_4;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication20250917.R;

public class DBActivity extends AppCompatActivity {

    Myopenhelper myopenhelper;
    SQLiteDatabase database;
    PersonDao dao;
    Button button1,button2,button3,button4;
    EditText editName,editAge,editNewAge;
    TextView textResult;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_db);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //初始化UI
        button1=findViewById(R.id.dbbutton1);
        button2=findViewById(R.id.dbbutton2);
        button3=findViewById(R.id.dbbutton3);
        button4=findViewById(R.id.dbbutton4);
        editName=findViewById(R.id.dbeditText1);
        editAge=findViewById(R.id.dbeditText2);
        editNewAge=findViewById(R.id.dbeditText3);
        textResult=findViewById(R.id.dbtextView4);
        editName.setHint("请输入姓名");

        //初始化数据库
        myopenhelper=new Myopenhelper(this,"zjm",null,1);
        database=myopenhelper.getWritableDatabase();
        //database.execSQL("DROP TABLE IF EXISTS person");

        //创建表
        database.execSQL(
                "CREATE TABLE IF NOT EXISTS person (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "age TEXT NOT NULL)"
        );

        //初始化DAO
        dao = new PersonDao(database);

        //初始化表中数据
//        ContentValues values1=new ContentValues();//存储键值对
//        values1.put("name","zjm");
//        values1.put("age",20);
//        database.insert("person",null,values1);
//
//        ContentValues values2=new ContentValues();
//        values2.put("age",100);
//        database.update("person",values2,"id=?",new String[]{"1"});


        //增
        button1.setOnClickListener(v -> {
            String name = editName.getText().toString().trim();
            String age = editAge.getText().toString().trim();
            if(name.equals("name")) name="";
            if(age.equals("age")) age="";
            if (name.isEmpty() || age.isEmpty()) {
                Toast.makeText(getApplicationContext(), "姓名和年龄不能为空", Toast.LENGTH_SHORT).show();
                return;
            }

            dao.insert(name, age);
            Toast.makeText(getApplicationContext(), "插入成功", Toast.LENGTH_SHORT).show();
        });


        //删
        button2.setOnClickListener(v -> {
            String name=editName.getText().toString().trim();
            String age=editAge.getText().toString().trim();
            if(name.equals("name")) name="";
            if(age.equals("age")) age="";

            int count = dao.delete(name,age);
            Toast.makeText(getApplicationContext(), "删除了 " + count + " 条记录", Toast.LENGTH_SHORT).show();
        });


        //改
        button3.setOnClickListener(v -> {
            String newAgeStr = editNewAge.getText().toString();
            if (newAgeStr.isEmpty()) {
                Toast.makeText(getApplicationContext(), "请输入新年龄", Toast.LENGTH_SHORT).show();
                return;
            }

            String name=editName.getText().toString().trim();
            String age=editAge.getText().toString().trim();
            if(name.equals("name")) name="";
            if(age.equals("age")) age="";
            if(newAgeStr.equals("age")) newAgeStr="";

            int count = dao.updateAge(name,age,newAgeStr);
            Toast.makeText(getApplicationContext(), "更新了 " + count + " 条记录", Toast.LENGTH_SHORT).show();
        });


        //查
        button4.setOnClickListener((View v) -> {
            String name = editName.getText().toString().trim();
            String age  = editAge.getText().toString().trim();
            if(name.equals("name")) name="";
            if(age.equals("age")) age="";

            List<Person> list = dao.query(name,age);

            textResult.setText("");
            for (Person p : list) {
                textResult.append("姓名：" + p.name + "  年龄：" + p.age + "\n");
            }
            if (list.isEmpty()) {
                textResult.setText("未查询到记录");
            }
        });

    }
}