package com.example.myapplication;

import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity1020 extends AppCompatActivity implements View.OnClickListener {

    FragmentManager fm;
    Fragment f1, f2, f3;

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

        // 初始化Fragment
        f1 = new Fragment1();
        f2 = new Fragment2(); // 假设您有Fragment2类
        f3 = new Fragment3(); // 假设您有Fragment3类


        // 设置点击监听
        findViewById(R.id.tvfragment1).setOnClickListener(this);
        findViewById(R.id.tvfragment2).setOnClickListener(this); // 假设布局中有这个ID
        findViewById(R.id.tvfragment3).setOnClickListener(this); // 假设布局中有这个ID

        fm = getFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.add(R.id.frame, f1)
                .add(R.id.frame, f2)
                .add(R.id.frame, f3)
                .hide(f2)
                .hide(f3)
                .commit();
    }

    private void hideAllFragments() {
        FragmentTransaction ft = fm.beginTransaction();
        ft.hide(f1).hide(f2).hide(f3);
        ft.commit();
    }

    @Override
    public void onClick(View v) {
        hideAllFragments();

        FragmentTransaction ft = fm.beginTransaction();

        int id = v.getId();
        if (id == R.id.tvfragment1) {
            System.out.println("1");
            ft.show(f1);
        } else if (id == R.id.tvfragment2) {
            System.out.println("2");
            ft.show(f2);
        } else if (id == R.id.tvfragment3) {
            System.out.println("3");
            ft.show(f3);
        } else {
            ft.show(f1);
        }
        ft.commit();
    }
}