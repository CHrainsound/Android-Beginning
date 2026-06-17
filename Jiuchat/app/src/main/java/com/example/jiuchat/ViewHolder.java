package com.example.jiuchat;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public  class ViewHolder extends RecyclerView.ViewHolder {
    TextView mChatName;
    ImageView mChatHeadPhoto;
    TextView mChatContent;
    public ViewHolder(@NonNull View itemView){
        super(itemView);
        mChatContent=itemView.findViewById(R.id.tv_main_content);
        mChatName=itemView.findViewById(R.id.tv_main_name);
        mChatHeadPhoto=itemView.findViewById(R.id.sip_main_headphoto);
    }
    public void bind(ChatData data){
        mChatName.setText(data.getChatName());
        mChatContent.setText(data.getChatContent());
        mChatHeadPhoto.setImageResource(data.getImageId());
    }
}
