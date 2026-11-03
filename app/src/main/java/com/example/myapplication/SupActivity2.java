package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class SupActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.crate_c);
    }
    public void onClick55(View view)
    {
        Intent intent = new Intent(SupActivity2.this, SupActivity3.class);
        startActivity(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.event, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Toast toast = Toast.makeText(getApplicationContext(),"",Toast.LENGTH_LONG);
        switch (item.getItemId())
        {
            case R.id.menu1:
                toast.setText("샘플입니다.");
                break;
            case R.id.menu2:
                toast.setText("샘플입니다");
                break;
            case R.id.menu3:
                toast.setText("샘플입니다");
                break;
            case R.id.menu4:
                toast.setText("샘플입니다");
                break;
            case R.id.menu5:
                toast.setText("샘플입니다");
                break;
        }
        toast.show();
        return super.onOptionsItemSelected(item);
    }
}
