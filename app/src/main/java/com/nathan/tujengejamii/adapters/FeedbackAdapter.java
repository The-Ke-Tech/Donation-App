package com.nathan.tujengejamii.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Feedback;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class FeedbackAdapter extends RecyclerView.Adapter<FeedbackAdapter.ViewHolder> {

    private final List<Feedback> feedbackList;

    public FeedbackAdapter(List<Feedback> feedbackList) {
        this.feedbackList = feedbackList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_feedback, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Feedback feedback = feedbackList.get(position);

        // User info
        String userDisplay = feedback.getUserName() != null && !feedback.getUserName().isEmpty()
                ? feedback.getUserName()
                : "User " + (feedback.getUserId() != null ? feedback.getUserId().substring(0, 8) : "Anonymous");
        holder.tvUser.setText(userDisplay);

        // Message (truncate if too long)
        String message = feedback.getMessage();
        if (message != null && message.length() > 120) {
            message = message.substring(0, 117) + "...";
        }
        holder.tvMessage.setText(message != null ? message : "[No message]");

        // Type & Rating
        String typeText = feedback.getType() != null ? capitalize(feedback.getType()) : "Feedback";
        String ratingText = feedback.getRating() > 0 ? " ★ " + feedback.getRating() + "/5" : "";
        holder.tvType.setText(typeText + ratingText);

        // Status with color
        String status = feedback.getStatus() != null ? capitalize(feedback.getStatus()) : "New";
        holder.tvStatus.setText(status);

        switch (status.toLowerCase()) {
            case "resolved":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.colorSuccess));
                break;
            case "in_review":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.colorWarning));
                break;
            case "new":
            default:
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.colorAccent));
        }

        // Date
        Date ts = feedback.getTimestamp();
        if (ts != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy • hh:mm a", Locale.getDefault());
            holder.tvDate.setText(sdf.format(ts));
        } else {
            holder.tvDate.setText("Date unknown");
        }
    }

    @Override
    public int getItemCount() {
        return feedbackList.size();
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvUser, tvMessage, tvType, tvStatus, tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvUser    = itemView.findViewById(R.id.tvUser);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            tvType    = itemView.findViewById(R.id.tvType);
            tvStatus  = itemView.findViewById(R.id.tvStatus);
            tvDate    = itemView.findViewById(R.id.tvDate);
        }
    }
}