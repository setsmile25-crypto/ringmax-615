package com.example.ringmax;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(60, 120, 60, 60);

        TextView title = new TextView(this);
        title.setText("RingMax: Daily 6:15 PM IST (100% Ringtone)");
        title.setTextSize(18f);
        layout.addView(title);

        Button dndBtn = new Button(this);
        dndBtn.setText("1. Grant DND Access");
        dndBtn.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)));
        layout.addView(dndBtn);

        Button alarmPermBtn = new Button(this);
        alarmPermBtn.setText("2. Grant Exact Alarm Permission");
        alarmPermBtn.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                startActivity(new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM));
            }
        });
        layout.addView(alarmPermBtn);

        Button enableBtn = new Button(this);
        enableBtn.setText("3. Enable Daily 6:15 PM IST");
        enableBtn.setOnClickListener(v -> {
            RingtoneReceiver.scheduleNext(this);
            Toast.makeText(this, "Scheduled for 6:15 PM IST daily!", Toast.LENGTH_LONG).show();
        });
        layout.addView(enableBtn);

        Button testBtn = new Button(this);
        testBtn.setText("Test Right Now");
        testBtn.setOnClickListener(v -> sendBroadcast(new Intent(this, RingtoneReceiver.class)));
        layout.addView(testBtn);

        setContentView(layout);
    }
}
