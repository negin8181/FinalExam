package com.example.finalexam;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.preference.PreferenceManager;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    TabLayout tabLayout;
    ViewPager2 viewPager;
    Toolbar toolbar;
    LinearLayout mainLayout;

    SharedPreferences pref;

    MediaPlayer mediaPlayer;
    NotificationManager notificationManager;

    static final String CHANNEL_ID = "music_channel";
    static final int NOTIFICATION_ID = 100;

    boolean permissionRequested = false;

    String[] tabTitles = {
            "ListView",
            "RecyclerView",
            "CustomView"
    };

    // 알림 권한 요청
    private final ActivityResultLauncher<String> permissionLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    granted -> {
                        if (granted && mediaPlayer != null) {
                            showNotification();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        toolbar.setTitle("기말 수행 평가");

        mainLayout = findViewById(R.id.main);

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        pref = PreferenceManager
                .getDefaultSharedPreferences(this);

        ViewPagerAdapter adapter =
                new ViewPagerAdapter(this);

        viewPager.setAdapter(adapter);

        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) ->
                        tab.setText(tabTitles[position])
        ).attach();

        // NotificationManager 초기화
        notificationManager =
                getSystemService(NotificationManager.class);

        createNotificationChannel();
    }

    // Option Menu 생성
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(
                R.menu.menu_main, menu);

        return true;
    }

    // Option Menu 선택
    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        if (item.getItemId() == R.id.menu_setting) {

            Intent intent = new Intent(
                    MainActivity.this,
                    SettingsActivity.class);

            startActivity(intent);

            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // 설정 변경 내용 적용
    @Override
    protected void onResume() {
        super.onResume();

        applyBackground();
        applyMusic();
    }

    // 배경 이미지 및 색상 설정
    private void applyBackground() {

        boolean background = pref.getBoolean(
                "background", true);

        String color = pref.getString(
                "color", "0");

        if (background) {

            mainLayout.setBackgroundResource(
                    R.drawable.bg_14);

        } else {

            switch (color) {

                case "0":
                    mainLayout.setBackgroundColor(
                            Color.CYAN);
                    break;

                case "1":
                    mainLayout.setBackgroundColor(
                            Color.YELLOW);
                    break;

                case "2":
                    mainLayout.setBackgroundColor(
                            Color.BLUE);
                    break;

                default:
                    mainLayout.setBackgroundColor(
                            Color.CYAN);
                    break;
            }
        }
    }

    // 배경 음악 설정
    private void applyMusic() {

        boolean music = pref.getBoolean(
                "music", false);

        if (music) {

            if (mediaPlayer == null) {

                mediaPlayer = MediaPlayer.create(
                        this, R.raw.lemontree);

                if (mediaPlayer == null) {
                    return;
                }

                // 무한 반복 재생
                mediaPlayer.setLooping(true);
                mediaPlayer.start();
            }

            // 알림 권한 확인
            if (Build.VERSION.SDK_INT >= 33
                    && ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                if (!permissionRequested) {

                    permissionRequested = true;

                    permissionLauncher.launch(
                            Manifest.permission.POST_NOTIFICATIONS);
                }

            } else {

                showNotification();
            }

        } else {

            permissionRequested = false;
            stopMusic();
        }
    }

    // Notification Channel 생성
    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =
                    new NotificationChannel(
                            CHANNEL_ID,
                            "배경 음악",
                            NotificationManager.IMPORTANCE_LOW);

            channel.setDescription(
                    "배경 음악 재생 상태 알림");

            notificationManager
                    .createNotificationChannel(channel);
        }
    }

    // 음악 재생 알림 표시
    private void showNotification() {

        if (Build.VERSION.SDK_INT >= 33
                && ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {

            return;
        }

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(
                        this, CHANNEL_ID)

                        .setSmallIcon(
                                android.R.drawable.ic_media_play)

                        .setContentTitle(
                                "배경 음악 재생 중")

                        .setContentText(
                                "Lemon Tree")

                        .setPriority(
                                NotificationCompat.PRIORITY_LOW)

                        .setOnlyAlertOnce(true)
                        .setOngoing(true);

        notificationManager.notify(
                NOTIFICATION_ID,
                builder.build());
    }

    // 음악 정지 및 알림 삭제
    private void stopMusic() {

        if (mediaPlayer != null) {

            mediaPlayer.release();
            mediaPlayer = null;
        }

        notificationManager.cancel(NOTIFICATION_ID);
    }

    // 화면을 벗어날 때 음악 정리
    @Override
    protected void onStop() {
        super.onStop();

        stopMusic();
    }
}