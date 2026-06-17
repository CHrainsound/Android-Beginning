package com.example.myapplication;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HomeActivity extends AppCompatActivity {

    private TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initView();
        initEvent();
        }
    private void initView(){
        textView=findViewById(R.id.tv_home_word);
        }
    private void initEvent(){
        Intent intent=getIntent();
        String username= intent.getStringExtra("username");
        String dps=intent.getStringExtra("密码");
        textView.setText(username+"aowu~"+dps);
    }
    public static void startActivity(Context context,String username,String password){
        Intent intent=new Intent(context,HomeActivity.class);
        intent.putExtra("username",username);
        intent.putExtra("password",password);
        context.startActivity(intent);
    }
    }
