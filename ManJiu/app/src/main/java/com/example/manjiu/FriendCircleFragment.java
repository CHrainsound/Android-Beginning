package com.example.manjiu;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class FriendCircleFragment extends Fragment {

    private Button mbtncircle;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_friendcircle, container, false);

        ImageView imageView = view.findViewById(R.id.iv_circle);
        mbtncircle = view.findViewById(R.id.btn_circle);

        mbtncircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(requireContext(), "功能开发中尽请期待", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }
}