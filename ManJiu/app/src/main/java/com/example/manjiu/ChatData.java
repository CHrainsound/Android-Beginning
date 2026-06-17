package com.example.manjiu;

public class ChatData {
    private String chatName;
    private String chatContent;
    private int imageId;

    public ChatData(String chatName, String chatContent, int imageId){
        this.chatName=chatName;
        this.chatContent=chatContent;
        this.imageId=imageId;
    }

    public void setImageId(int imageId) {
        this.imageId = imageId;
    }

    public int  getImageId() {
        return imageId;
    }

    public String getChatContent() {
        return chatContent;
    }

    public String getChatName() {
        return chatName;
    }

    public void setChatContent(String chatContent) {
        this.chatContent = chatContent;
    }

    public void setChatName(String chatName) {
        this.chatName = chatName;
    }
}
