package com.example.finalexam;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.preference.PreferenceManager;

import java.io.InputStream;
import java.io.IOException;
import java.util.ArrayList;

public class CustomAdapter extends BaseAdapter {

    Context context;
    ArrayList<Member> members;
    Bitmap myImage;

    public CustomAdapter(Context context,
                         ArrayList<Member> members) {

        this.context = context;
        this.members = members;

        SharedPreferences pref =
                PreferenceManager.getDefaultSharedPreferences(context);

        String imageName = pref.getString(
                "photo", "myImage.jpg");

        // 본인 사진 불러오기
        try (InputStream is =
                     context.getAssets().open(imageName)) {

            BitmapFactory.Options options =
                    new BitmapFactory.Options();

            options.inSampleSize = 4;

            myImage = BitmapFactory.decodeStream(
                    is, null, options);

        } catch (IOException e) {
            myImage = null;
        }

        // 사진이 없는 경우
        if (myImage == null) {
            Toast.makeText(context,
                    "사진이 등록되어 있지 않습니다.",
                    Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public int getCount() {
        return members.size();
    }

    @Override
    public Member getItem(int position) {
        return members.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position,
                        View convertView,
                        ViewGroup parent) {

        if (convertView == null) {

            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_custom,
                            parent, false);
        }

        ImageView imgMember =
                convertView.findViewById(R.id.imgMember);

        TextView txtName =
                convertView.findViewById(R.id.txtName);

        TextView txtInfo =
                convertView.findViewById(R.id.txtInfo);

        TextView txtJob =
                convertView.findViewById(R.id.txtJob);

        Member member = members.get(position);

        txtName.setText(member.name);
        txtInfo.setText(member.age + "세");
        txtJob.setText(member.job);

        // 본인 사진 또는 기본 이미지 표시
        if (position == 0 && myImage != null) {

            imgMember.setImageBitmap(myImage);

        } else {

            imgMember.setImageResource(member.image);
        }

        return convertView;
    }
}