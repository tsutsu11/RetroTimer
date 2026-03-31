package com.example.mytimer;

import android.app.Activity;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {
    private TextView timerText;
    private Button btnExtend;
    private CountDownTimer countDownTimer;
    private long timeLeftInMillis = 0;
    private boolean timerRunning;
    private Ringtone ringtone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        timerText = (TextView) findViewById(R.id.timerText);
        btnExtend = (Button) findViewById(R.id.btn_extend);

        Uri alert = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM);
        ringtone = RingtoneManager.getRingtone(getApplicationContext(), alert);

        findViewById(R.id.btn_min_plus).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { timeLeftInMillis += 60000; updateText(); }
        });
        findViewById(R.id.btn_sec_plus).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { timeLeftInMillis += 1000; updateText(); }
        });
        findViewById(R.id.btn_start).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { startTimer(); }
        });
        findViewById(R.id.btn_pause).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { pauseTimer(); }
        });
        findViewById(R.id.btn_reset).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { resetTimer(); }
        });
        btnExtend.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (ringtone.isPlaying()) ringtone.stop();
                btnExtend.setVisibility(View.GONE);
                timeLeftInMillis = 60000;
                startTimer();
            }
        });
    }

    private void startTimer() {
        if (timerRunning || timeLeftInMillis <= 0) return;
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override public void onTick(long ms) { timeLeftInMillis = ms; updateText(); }
            @Override public void onFinish() {
                timerRunning = false;
                ringtone.play();
                btnExtend.setVisibility(View.VISIBLE);
            }
        }.start();
        timerRunning = true;
    }

    private void pauseTimer() {
        if (countDownTimer != null) countDownTimer.cancel();
        timerRunning = false;
    }

    private void resetTimer() {
        pauseTimer();
        if (ringtone.isPlaying()) ringtone.stop();
        timeLeftInMillis = 0;
        updateText();
        btnExtend.setVisibility(View.GONE);
    }

    private void updateText() {
        int m = (int) (timeLeftInMillis / 1000) / 60;
        int s = (int) (timeLeftInMillis / 1000) % 60;
        timerText.setText(String.format("%02d:%02d", m, s));
    }
}