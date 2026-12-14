package com.example.finalexam;

import android.app.Dialog;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.preference.PreferenceManager;

import java.io.IOException;
import java.io.InputStream;

public class MemberDialogFragment extends DialogFragment {

    public static MemberDialogFragment newInstance(
            Member member, int position) {

        MemberDialogFragment fragment =
                new MemberDialogFragment();

        Bundle args = new Bundle();

        args.putString("name", member.name);
        args.putInt("age", member.age);
        args.putString("job", member.job);
        args.putInt("image", member.image);
        args.putInt("position", position);

        fragment.setArguments(args);

        return fragment;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {

        View view = getLayoutInflater().inflate(
                R.layout.dialog_member, null);

        ImageView dialogImage =
                view.findViewById(R.id.dialogImage);

        TextView dialogName =
                view.findViewById(R.id.dialogName);

        TextView dialogJob =
                view.findViewById(R.id.dialogJob);

        Button btnConfirm =
                view.findViewById(R.id.btnConfirm);

        Bundle args = requireArguments();

        String name = args.getString("name", "");
        int age = args.getInt("age");
        String job = args.getString("job", "");
        int image = args.getInt("image");
        int position = args.getInt("position");

        // 회원 이름과 나이 출력
        String text = name + " (" + age + "세)";

        SpannableString spannable =
                new SpannableString(text);

        // 나이 부분 빨간색 적용
        spannable.setSpan(
                new ForegroundColorSpan(Color.RED),
                name.length() + 2,
                text.length() - 1,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        dialogName.setText(spannable);

        // 직업 출력
        dialogJob.setText(job);

        // 기본 이미지 설정
        dialogImage.setImageResource(image);

        // 본인 사진 불러오기
        if (position == 0) {

            SharedPreferences pref =
                    PreferenceManager
                            .getDefaultSharedPreferences(
                                    requireContext());

            String imageName = pref.getString(
                    "photo", "myImage.jpg");

            try (InputStream is = requireContext()
                    .getAssets().open(imageName)) {

                BitmapFactory.Options options =
                        new BitmapFactory.Options();

                options.inSampleSize = 4;

                Bitmap bitmap =
                        BitmapFactory.decodeStream(
                                is, null, options);

                if (bitmap != null) {
                    dialogImage.setImageBitmap(bitmap);
                }

            } catch (IOException e) {

                dialogImage.setImageResource(
                        R.drawable.kyungbok);
            }
        }

        // 확인 버튼
        btnConfirm.setOnClickListener(v -> dismiss());

        return new AlertDialog.Builder(requireContext())
                .setView(view)
                .create();
    }
}