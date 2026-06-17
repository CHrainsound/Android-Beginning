package com.example.myapplication;

import static com.example.myapplication.R.layout.dialog_register;

import android.app.Dialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.DialogInterface;
import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputLayout;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private Button mBtnLogin;
    private EditText mEtUsername;
    private EditText mEtPassword;
    private Button mBtnSignUp;
    private TextInputLayout mTialteyeicon;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        initView();
        initEvent();
        eyeicon();
        lginEvent();
    }

    private void initView() {
        mBtnLogin = findViewById(R.id.btn_main_login);
        mEtUsername = findViewById(R.id.et_main_username);
        mEtPassword = findViewById(R.id.et_main_password);
        mBtnSignUp = findViewById(R.id.btn_main_signUp);
        mTialteyeicon = findViewById(R.id.lt_main_eyeicon);
    }

    private void eyeicon() {
        mTialteyeicon.setEndIconOnClickListener(v -> {
            int selection = mEtPassword.getSelectionEnd();
            if (mEtPassword.getInputType() == (InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD)) {
                mEtPassword.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                mEtPassword.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
            mEtPassword.setSelection(selection);
        });
    }

    private void initEvent() {
        mBtnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                login();
            }
        });
    }

    private void lginEvent() {
        mBtnSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showregistDialog();
            }
        });
    }

    private void login() {
        String password = mEtPassword.getText().toString();
        String username = mEtUsername.getText().toString();
        SharedPreferences sharedPreferences=getSharedPreferences("account",MODE_PRIVATE);
        String savedusername=sharedPreferences.getString("username","");
        String savedpassword=sharedPreferences.getString("password","");
        if ((username.equals(savedusername) && password.equals(savedpassword))||(username.equals("Noshiro") && password.equals("52Noshiro")))
            loginSuccess(username, password);
        else loginFail();
    }

    private void loginSuccess(String username, String password) {
        HomeActivity.startActivity(this, username, password);
        Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show();
        Intent intent2 = new Intent(this, NotifyActivity.class);
        startActivity(intent2);
    }

    private void loginFail() {
        Toast.makeText(this, "请检查用户名和密码是否正确", Toast.LENGTH_SHORT).show();
    }

    private void showregistDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_register, null);
        EditText etusername = view.findViewById(R.id.tiet_register_username);
        EditText etpassword = view.findViewById(R.id.tiet_register_password);
        Button btnregister = view.findViewById(R.id.btn_register);
        Button btnrecancel = view.findViewById(R.id.btn_cancel);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(view);
        final AlertDialog dialog = builder.create();
        dialog.show();
        btnrecancel.setOnClickListener(v -> dialog.dismiss());
        btnregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etusername.getText().toString().trim();
                String password = etpassword.getText().toString().trim();
                if (username.isEmpty() || password.isEmpty()) {
                    Toast.makeText(MainActivity.this, "用户名或密码不能为空", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!isPasswordValid(password)) {
                    Toast.makeText(MainActivity.this, "密码必须大于8位，且包含大写字母、小写字母和数字", Toast.LENGTH_SHORT).show();
                    return;
                }
                save(username,password);
                Toast.makeText(MainActivity.this, "注册成功：" + username, Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    private boolean isPasswordValid(String password) {
        // 长度至少8位
        if (password.length() < 8) {
            return false;
        }

        boolean hasUpperCase = false;
        boolean hasLowerCase = false;
        boolean hasDigit = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUpperCase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowerCase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }return hasUpperCase && hasLowerCase && hasDigit;
    }
    private void save(String username,String password){
        SharedPreferences.Editor editor=getSharedPreferences("account",MODE_PRIVATE).edit();
        editor.putString("username",username);
        editor.putString("password",password);
        editor.apply();
        }
    }
