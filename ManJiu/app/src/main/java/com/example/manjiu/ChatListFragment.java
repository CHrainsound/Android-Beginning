package com.example.manjiu;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ChatListFragment extends Fragment {

    private RecyclerView recyclerView;
    private ChatAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_chat_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        recyclerView = view.findViewById(R.id.rv_chat_list);
        adapter = new ChatAdapter(getChatData());
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter.setOnItemClickListener(data ->
                Toast.makeText(getContext(), "功能开发中，尽请期待", Toast.LENGTH_SHORT).show()
        );
    }

    private ArrayList<ChatData> getChatData() {
        ArrayList<ChatData> dataList = new ArrayList<>();
        dataList.add(new ChatData("Noshiro", "凭这份歌声和指挥官给我的勇气，我不会输给任何人！", R.drawable.img));
        dataList.add(new ChatData("Eugen", "指挥官，你对现在这样的偶像欧根已经完全没有抵抗力了？", R.drawable.eugen));
        dataList.add(new ChatData("Enterprise", "一场战斗结束后还有下一场战斗在等待、吗…", R.drawable.enterprise));
        dataList.add(new ChatData("Musashi", "木秀于林，风必摧之。越是地位显赫之人，越应谨言慎行才是呢，指挥官。", R.drawable.musashi));
        dataList.add(new ChatData("Hindenburg", "趁我还对你要说什么感兴趣前，把话讲清楚。", R.drawable.hindenburg));
        dataList.add(new ChatData("Admiral Hipper", "练习结束了。真是的，为什么要做这种事啊···！", R.drawable.admiralhipper));
        dataList.add(new ChatData(" Sakawa", "你不是想说“很喜欢你”吗？现在我替你说了，所以好好想想怎么回复我吧。我的喜欢会越攒越多哦~", R.drawable.sakawa));
        return dataList;
    }
}