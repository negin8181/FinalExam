package com.example.finalexam;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    TextView txtDetail;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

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

        txtDetail = findViewById(R.id.txtDetail);
        btnBack = findViewById(R.id.btnBack);

        // Intent로 회원 정보 가져오기
        Intent intent = getIntent();

        String name = intent.getStringExtra("name");
        int age = intent.getIntExtra("age", 0);
        String job = intent.getStringExtra("job");

        // 회원 정보 출력
        String ageText = age + "세";

        String text = name + "\n"
                + ageText + "\n"
                + job;

        // SpannableString을 이용한 글자 색상 변경
        SpannableString spannable =
                new SpannableString(text);

        int ageStart = name.length() + 1;
        int ageEnd = ageStart + ageText.length();

        int jobStart = ageEnd + 1;
        int jobEnd = text.length();

        // 나이 빨간색
        spannable.setSpan(
                new ForegroundColorSpan(Color.RED),
                ageStart,
                ageEnd,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        // 직업 파란색
        spannable.setSpan(
                new ForegroundColorSpan(Color.BLUE),
                jobStart,
                jobEnd,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        txtDetail.setText(spannable);

        // 이전 화면으로 돌아가기
        btnBack.setOnClickListener(v -> finish());
    }
}