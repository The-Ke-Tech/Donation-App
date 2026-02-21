package com.nathan.tujengejamii.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Issue;

import java.util.List;

public class VerifyIssueAdapter extends RecyclerView.Adapter<VerifyIssueAdapter.ViewHolder> {

    private List<Issue> issues;
    private OnVerifyListener listener;

    public interface OnVerifyListener {
        void onApprove(Issue issue);
        void onReject(Issue issue);
    }

    public VerifyIssueAdapter(List<Issue> issues, OnVerifyListener listener) {
        this.issues = issues;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_verify_issue, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Issue issue = issues.get(position);
        holder.tvTitle.setText(issue.getTitle());
        holder.tvDescription.setText(issue.getDescription());
        holder.tvCategory.setText("Category: " + issue.getCategory());
        holder.tvLocation.setText("Location: " + issue.getLocation());

        holder.btnApprove.setOnClickListener(v -> listener.onApprove(issue));
        holder.btnReject.setOnClickListener(v -> listener.onReject(issue));
    }

    @Override
    public int getItemCount() {
        return issues.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvCategory, tvLocation;
        Button btnApprove, btnReject;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            btnApprove = itemView.findViewById(R.id.btnApprove);
            btnReject = itemView.findViewById(R.id.btnReject);
        }
    }
}