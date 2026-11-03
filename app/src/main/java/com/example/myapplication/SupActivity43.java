package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class SupActivity43 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.crate_e);
    }
    public void onClick55(View view)
    {
        Intent intent = new Intent(SupActivity43.this, SupActivity55.class);
        startActivity(intent);
    }
}

