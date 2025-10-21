package com.example.lesson_21_10_2025;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText login = findViewById(R.id.login);
        EditText password = findViewById(R.id.password);
        Button loginBtn = findViewById(R.id.login_btn);
        loginBtn.setOnClickListener((b) -> {
            Intent intent = new Intent(this, SecondActivity.class);
            UserLogin l = new UserLogin();
            l.login = login.getText().toString();
            l.password = password.getText().toString();
            intent.putExtra("login", l);
            startActivity(intent);
        });
        TextView welcome = findViewById(R.id.welcome);
        welcome.setText(R.string.welcome_label);
    }


}