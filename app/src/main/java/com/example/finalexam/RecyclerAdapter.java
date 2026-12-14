package com.example.finalexam;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerAdapter extends
        RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {

    ArrayList<Member> members;

    public RecyclerAdapter(ArrayList<Member> members) {
        this.members = members;
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView txtName, txtInfo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtName = itemView.findViewById(R.id.txtName);
            txtInfo = itemView.findViewById(R.id.txtInfo);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_recycler, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        Member member = members.get(position);

        holder.txtName.setText(member.name);

        holder.txtInfo.setText(
                member.age + "세 / " + member.job);

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    v.getContext(), DetailActivity.class);

            intent.putExtra("name", member.name);
            intent.putExtra("age", member.age);
            intent.putExtra("job", member.job);

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return members.size();
    }
}