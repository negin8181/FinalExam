package com.example.finalexam;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.preference.PreferenceManager;

import java.util.ArrayList;
import java.util.Calendar;

public class MemberData {

    public static ArrayList<Member> getMembers(Context context) {

        ArrayList<Member> members = new ArrayList<>();

        SharedPreferences pref =
                PreferenceManager.getDefaultSharedPreferences(context);

        String name = pref.getString(
                "name", "Negin Hassanzadeh Mojaveri");

        String age = pref.getString("age", "24");

        String job = pref.getString("job", "대학생");

        int myAge;

        try {
            myAge = Integer.parseInt(age);
        } catch (NumberFormatException e) {
            myAge = 24;
        }

        // 본인 정보 추가
        members.add(new Member(
                name, myAge, job, R.drawable.kyungbok));

        // arrays.xml에서 데이터 가져오기
        String[] names = context.getResources()
                .getStringArray(R.array.member);

        String[] births = context.getResources()
                .getStringArray(R.array.birth);

        String[] jobs = context.getResources()
                .getStringArray(R.array.job);

        int[] images = {
                R.drawable.name2,
                R.drawable.lee1,
                R.drawable.lee2,
                R.drawable.name5,
                R.drawable.name6
        };

        int currentYear = Calendar.getInstance()
                .get(Calendar.YEAR);

        for (int i = 0; i < names.length; i++) {

            int memberAge = currentYear
                    - Integer.parseInt(births[i]);

            members.add(new Member(
                    names[i],
                    memberAge,
                    jobs[i],
                    images[i % images.length]
            ));
        }

        return members;
    }
}