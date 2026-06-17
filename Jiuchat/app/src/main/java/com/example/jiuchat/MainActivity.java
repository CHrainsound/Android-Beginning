package com.example.jiuchat;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ChatAdapter adapter;
    private ArrayList<ChatData>dataList;
    private RecyclerView mRv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initRv();
    }

    private void initRv() {
        mRv = findViewById(R.id.ryc_main);
        ChatAdapter adapter = new ChatAdapter(getChatData());
        mRv.setAdapter(adapter);
        mRv.setLayoutManager(new LinearLayoutManager(this));
        adapter.setOnItemClickListener(new ChatAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(ChatData data) {
                Toast.makeText(MainActivity.this,"功能开发中尽请期待",Toast.LENGTH_SHORT).show();
            }
        });
    }
    private ArrayList<ChatData> getChatData(){
        ArrayList<ChatData> dataList=new ArrayList<>();
        dataList.add(new ChatData("Noshiro","凭这份歌声和指挥官给我的勇气，我不会输给任何人！",R.drawable.img));
        dataList.add(new ChatData("Eugen","指挥官，你对现在这样的偶像欧根已经完全没有抵抗力了？",R.drawable.eugen));
        dataList.add(new ChatData("Enterprise","一场战斗结束后还有下一场战斗在等待、吗…",R.drawable.enterprise));
        dataList.add(new ChatData("Musashi","木秀于林，风必摧之。越是地位显赫之人，越应谨言慎行才是呢，指挥官。",R.drawable.musashi));
        return dataList;
    }
}