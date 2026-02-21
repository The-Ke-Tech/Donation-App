package com.nathan.tujengejamii.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Issue;

import java.util.List;

public class IssueAdapter extends RecyclerView.Adapter<IssueAdapter.ViewHolder> {

    private List<Issue> issues;

    public IssueAdapter(List<Issue> issues) {
        this.issues = issues;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_issue, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Issue issue = issues.get(position);
        holder.title.setText(issue.getTitle());
        holder.category.setText(issue.getCategory());
        holder.status.setText(issue.getStatus());
        if (issue.isEmergency()) {
            holder.emergencyIndicator.setVisibility(View.VISIBLE);
        } else {
            holder.emergencyIndicator.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return issues.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, category, status;
        View emergencyIndicator;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.issueTitle);
            category = itemView.findViewById(R.id.issueCategory);
            status = itemView.findViewById(R.id.issueStatus);
            emergencyIndicator = itemView.findViewById(R.id.emergencyIndicator);
        }
    }
}