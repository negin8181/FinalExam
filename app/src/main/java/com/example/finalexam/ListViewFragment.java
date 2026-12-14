package com.example.finalexam;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

public class ListViewFragment extends Fragment {

    ListView listView;
    ArrayList<Member> members;
    ArrayList<String> names;
    ArrayAdapter<String> adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_list_view,
                container, false);

        listView = view.findViewById(R.id.listView);

        names = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                requireContext(),
                R.layout.item_list,
                R.id.txtName,
                names);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(
                (parent, v, position, id) -> {

                    Toast.makeText(
                            requireContext(),
                            names.get(position),
                            Toast.LENGTH_SHORT
                    ).show();
                });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        members = MemberData.getMembers(requireContext());

        names.clear();

        for (Member member : members) {
            names.add(member.name);
        }

        adapter.notifyDataSetChanged();
    }
}