package com.informatika.mobilecomponentazizah;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.informatika.mobilecomponentazizah.sharedprefs.SharedPrefsActivity;
import com.informatika.mobilecomponentazizah.recyclerview.RecyclerViewActivity;
import com.informatika.mobilecomponentazizah.roomdb.RoomActivity;
import com.informatika.mobilecomponentazizah.alarm.AlarmActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnPrefs = findViewById(R.id.btnPrefs);
        Button btnRecycler = findViewById(R.id.btnRecycler);
        Button btnRoom = findViewById(R.id.btnRoom);
        Button btnAlarm = findViewById(R.id.btnAlarm);

        btnPrefs.setOnClickListener(v -> startActivity(new Intent(this, SharedPrefsActivity.class)));
        btnRecycler.setOnClickListener(v -> startActivity(new Intent(this, RecyclerViewActivity.class)));
        btnRoom.setOnClickListener(v -> startActivity(new Intent(this, RoomActivity.class)));
        btnAlarm.setOnClickListener(v -> startActivity(new Intent(this, AlarmActivity.class)));
    }
}
