package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SupActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.crate_a);
    }
    public void onClick5(View view)
    {
        Intent intent = new Intent(SupActivity3.this, SupActivity6.class);
        startActivity(intent);
    }
}

