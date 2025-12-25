package com.example.myapplication20250917.exp_4;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import org.jetbrains.annotations.Nullable;
import java.util.ArrayList;
import java.util.List;

public class PersonDao {
    private final SQLiteDatabase db;

    public PersonDao(SQLiteDatabase db) {
        this.db = db;
    }

    // ---------- 增 ----------
    public long insert(String name, String age) {
        ContentValues values = new ContentValues();
        String enname= AESTools.encrypt(name);
        String enage=AESTools.encrypt(age);
        values.put("name", enname);
        values.put("age", enage);
        return db.insert("person", null, values);
    }

    // ---------- 删 ----------
    public int delete(@Nullable String name, @Nullable String age) {
        WhereBuilder builder = new WhereBuilder();
        if (name != null && !name.isEmpty())
            builder.add("name=?", AESTools.encrypt(name));

        if (age != null && !age.isEmpty())
            builder.add("age=?", AESTools.encrypt(age));

        return db.delete("person", builder.where, builder.args());
    }

    // ---------- 改 ----------
    public int updateAge(@Nullable String name, @Nullable String age, String newAge) {
        ContentValues values = new ContentValues();
        values.put("age", AESTools.encrypt(newAge));  // 必须加密

        WhereBuilder builder = new WhereBuilder();
        if (name != null && !name.isEmpty())
            builder.add("name=?", AESTools.encrypt(name));     // 必须加密，否则匹配不到

        if (age != null && !age.isEmpty())
            builder.add("age=?", AESTools.encrypt(age));       // 必须加密

        return db.update("person", values, builder.where, builder.args());
    }

    // ---------- 查 ----------
    @SuppressLint("Range")
    public List<Person> query(@Nullable String name, @Nullable String age) {

        WhereBuilder builder = new WhereBuilder();
        if (name != null && !name.isEmpty())
            builder.add("name=?", AESTools.encrypt(name));

        if (age != null && !age.isEmpty())
            builder.add("age=?", AESTools.encrypt(age));

        Cursor c = db.query("person", null,
                builder.where, builder.args(), null, null, null);

        List<Person> list = new ArrayList<>();
        if (c.moveToFirst()) {
            do {
                Person p = new Person();
                p.id = c.getInt(c.getColumnIndex("id"));

                // 解密
                p.name = AESTools.decrypt(c.getString(c.getColumnIndex("name")));
                p.age = Integer.parseInt(AESTools.decrypt(
                        c.getString(c.getColumnIndex("age"))
                ));

                list.add(p);
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    // ---------- WHERE 构造器 ----------
    private static class WhereBuilder {
        StringBuilder sb = new StringBuilder();
        List<String> argsList = new ArrayList<>();
        String where = null;

        void add(String condition, @Nullable String value) {


            if (sb.length() > 0) sb.append(" AND ");
            sb.append(condition);
            argsList.add(value);
            where = sb.toString();
        }

        String[] args() {
            return argsList.toArray(new String[0]);
        }
    }
}
