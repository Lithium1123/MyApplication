package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DBActivity1112 extends AppCompatActivity {
    private MyDbHelper myDbHelper;
    private SQLiteDatabase database;

    Button button1,button2,button3,button4;
    EditText editText1,editText2,editText3;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dbactivity1112);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        myDbHelper = new MyDbHelper(this,"test_db",null,1);
        database = myDbHelper.getReadableDatabase();
        database.execSQL(" CREATE TABLE IF NOT EXISTS person (\n" +
                "                id INTEGER PRIMARY KEY AUTOINCREMENT,\n" +
                "                name TEXT NOT NULL,\n" +
                "                age INTEGER" +
                ");"
        );

//        String sql = "delete from person where id != 1" ;
//        database.execSQL(sql);

        button1 = findViewById(R.id.button13);
        button2 = findViewById(R.id.button14);
        button3 = findViewById(R.id.button15);
        button4 = findViewById(R.id.button16);

        editText1 = findViewById(R.id.editTextText);
        editText2 = findViewById(R.id.editTextText2);
        editText3 = findViewById(R.id.editTextText3);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ContentValues values = new ContentValues();
                values.put("name",editText1.getText().toString());
                values.put("age",Integer.valueOf(editText2.getText().toString()));
                database.insert("person",null,values);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取输入的姓名和年龄
                String name = editText1.getText().toString().trim();
                String ageStr = editText2.getText().toString().trim();
                String id = editText3.getText().toString().trim();
                // 验证输入不为空
                if (name.isEmpty() || ageStr.isEmpty() || id.isEmpty()) {
                    return; // 输入为空时不执行删除
                }
                try {
                    // 将年龄转换为整数
                    int age = Integer.parseInt(ageStr);
                    // 构建删除条件：姓名和年龄同时匹配
                    String whereClause = "id = ?";
                    String[] whereArgs = {String.valueOf(id)};
                    // 执行删除操作
                    int deletedRows = database.delete("person", whereClause, whereArgs);
                    // （可选）这里可以添加删除结果的提示，比如Toast
                    Toast.makeText(DBActivity1112.this, "删除了" + deletedRows + "条记录", Toast.LENGTH_SHORT).show();
                } catch (NumberFormatException e) {
                    // 处理年龄输入不是数字的情况
                    Toast.makeText(DBActivity1112.this, "年龄请输入数字", Toast.LENGTH_SHORT).show();
                }
            }
        });

//        ContentValues values = new ContentValues();
//        values.put("id",1);
//        values.put("name","li");
//        values.put("age",20);
//        database.insert("person",null,values);
//        ContentValues values2 = new ContentValues();
//        values.put("age",21);
//        database.update("person",values2,"",new String[]{});

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取输入的姓名和新年龄
                String name = editText1.getText().toString().trim();
                String newAgeStr = editText2.getText().toString().trim();
                String id = editText3.getText().toString().trim();
                // 验证输入不为空
                if (name.isEmpty() || newAgeStr.isEmpty() || id.isEmpty()) {
                    Toast.makeText(DBActivity1112.this, "姓名和年龄不能为空", Toast.LENGTH_SHORT).show();
                    return;
                }

                try {
                    // 将新年龄转换为整数
                    int newAge = Integer.parseInt(newAgeStr);
                    // 准备要更新的数据
                    ContentValues values = new ContentValues();
                    values.put("age", newAge); // 要更新的字段和值
                    values.put("name",name);
                    // 构建更新条件：根据姓名匹配（姓名不为空且已验证）
                    String whereClause = "id = ?";
                    String[] whereArgs = {id}; // 姓名作为条件参数

                    // 执行更新操作
                    int updatedRows = database.update("person", values, whereClause, whereArgs);

                    // 提示更新结果
                    if (updatedRows > 0) {
                        Toast.makeText(DBActivity1112.this, "成功更新了" + updatedRows + "条记录", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(DBActivity1112.this, "未找到姓名为" + name + "的记录", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException e) {
                    // 处理年龄输入格式错误
                    Toast.makeText(DBActivity1112.this, "年龄请输入有效的数字", Toast.LENGTH_SHORT).show();
                }
            }
        });


        // 需在文件顶部添加导入：import android.database.Cursor;
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取输入的查询姓名
                String queryName = editText1.getText().toString().trim();

                // 验证姓名不为空
                if (queryName.isEmpty()) {
                    Toast.makeText(DBActivity1112.this, "请输入要查询的姓名", Toast.LENGTH_SHORT).show();
                    return;
                }

                // 执行查询：按姓名匹配，查询所有字段
                String[] columns = {"id", "name", "age"};
                String whereClause = "name = ?"; // 仅姓名作为查询条件
                String[] whereArgs = {queryName}; // 传入姓名参数

                Cursor cursor = database.query(
                        "person",
                        columns,
                        whereClause,
                        whereArgs,
                        null,
                        null,
                        "id ASC"
                );

                // 处理查询结果
                StringBuilder result = new StringBuilder();
                result.append("查询结果（姓名：").append(queryName).append("）：\n");

                if (cursor.moveToFirst()) {
                    result.append("共").append(cursor.getCount()).append("条记录\n");
                    do {
                        int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                        String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                        int age = cursor.getInt(cursor.getColumnIndexOrThrow("age"));
                        result.append("ID：").append(id).append(" | 年龄：").append(age).append("\n");
                    } while (cursor.moveToNext());
                } else {
                    result.append("未找到匹配记录");
                }

                cursor.close(); // 关闭游标，避免内存泄漏
                Toast.makeText(DBActivity1112.this, result.toString(), Toast.LENGTH_LONG).show();
            }
        });




    }
}