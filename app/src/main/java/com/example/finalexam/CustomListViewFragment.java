package com.example.finalexam;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class CustomListViewFragment extends Fragment {

    ListView customListView;
    ArrayList<Member> members;
    CustomAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_custom_list_view,
                container, false);

        customListView =
                view.findViewById(R.id.customListView);

        // 회원 클릭 시 DialogFragment 실행
        customListView.setOnItemClickListener(
                (parent, v, position, id) -> {

                    Member member = members.get(position);

                    MemberDialogFragment dialog =
                            MemberDialogFragment.newInstance(
                                    member, position);

                    dialog.show(
                            getParentFragmentManager(),
                            "MemberDialog");
                });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        members = MemberData.getMembers(requireContext());

        adapter = new CustomAdapter(
                requireContext(), members);

        customListView.setAdapter(adapter);
    }
}