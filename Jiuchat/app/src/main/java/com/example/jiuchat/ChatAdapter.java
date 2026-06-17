package com.example.jiuchat;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ChatAdapter extends RecyclerView.Adapter<ChatAdapter.ViewHolder> {
    public interface OnItemClickListener{
        void onItemClick(ChatData data);
    }
    private static OnItemClickListener listener;
    public void setOnItemClickListener(OnItemClickListener listener){
        this.listener=listener;
    }
    private static ArrayList<ChatData> dataList;
    public ChatAdapter(ArrayList<ChatData> dataList){
        this.dataList=dataList;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view=
                LayoutInflater.from(parent.getContext()).inflate(R.layout.chat_main,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position){
        holder.bind(dataList.get(position));
    }
    @Override
    public int getItemCount(){
        return dataList.size();
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView mChatName;
        ImageView mChatHeadPhoto;
        TextView mChatContent;
        public ViewHolder(@NonNull View itemView){
            super(itemView);
            mChatContent=itemView.findViewById(R.id.tv_main_content);
            mChatName=itemView.findViewById(R.id.tv_main_name);
            mChatHeadPhoto=itemView.findViewById(R.id.sip_main_headphoto);
            itemView.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View view){
                    int pos=getBindingAdapterPosition();
                    ChatData data=dataList.get(pos);
                    listener.onItemClick(data);
                }
            });
        }
        public void bind(ChatData data){
            mChatName.setText(data.getChatName());
            mChatContent.setText(data.getChatContent());
            mChatHeadPhoto.setImageResource(data.getImageId());
        }
    }


}
