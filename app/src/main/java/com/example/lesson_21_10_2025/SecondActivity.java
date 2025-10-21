package com.example.lesson_21_10_2025;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView login = findViewById(R.id.Login);
        TextView password = findViewById(R.id.Password);

        Intent intent = getIntent();
        UserLogin u = intent.getSerializableExtra("login", UserLogin.class);
        if(u != null){
            login.setText(u.login);
            password.setText(u.password);
        }
    }
}
