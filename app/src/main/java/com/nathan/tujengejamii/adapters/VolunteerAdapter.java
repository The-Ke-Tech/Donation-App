package com.nathan.tujengejamii.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Volunteer;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class VolunteerAdapter extends RecyclerView.Adapter<VolunteerAdapter.ViewHolder> {

    private final List<Volunteer> volunteers;

    public VolunteerAdapter(List<Volunteer> volunteers) {
        this.volunteers = volunteers;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_volunteer, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Volunteer volunteer = volunteers.get(position);

        holder.tvName.setText(volunteer.getFullName() != null
                ? volunteer.getFullName()
                : "Unnamed Volunteer");

        holder.tvLocation.setText(volunteer.getLocation() != null
                ? volunteer.getLocation()
                : "Location not specified");

        holder.tvSkills.setText(volunteer.getSkills() != null
                ? volunteer.getSkills()
                : "No skills listed");

        // Status with color
        String status = volunteer.getStatusDisplay();
        holder.tvStatus.setText(status);

        int colorRes;
        switch (status.toLowerCase()) {
            case "approved":
            case "active":
                colorRes = R.color.colorSuccess;
                break;
            case "rejected":
                colorRes = R.color.colorError;
                break;
            case "pending":
            default:
                colorRes = R.color.colorWarning;
                break;
        }
        holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(colorRes));

        // Applied date
        Date applied = volunteer.getAppliedAt();
        if (applied != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy • hh:mm a", Locale.getDefault());
            holder.tvDate.setText(sdf.format(applied));
        } else {
            holder.tvDate.setText("Date unknown");
        }

        // Short motivation preview
        String motivation = volunteer.getMotivation();
        if (motivation != null && motivation.length() > 90) {
            motivation = motivation.substring(0, 87) + "...";
        }
        holder.tvMotivation.setText(motivation != null ? motivation : "");
    }

    @Override
    public int getItemCount() {
        return volunteers.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvLocation, tvSkills, tvStatus, tvDate, tvMotivation;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName        = itemView.findViewById(R.id.tvName);
            tvLocation    = itemView.findViewById(R.id.tvLocation);
            tvSkills      = itemView.findViewById(R.id.tvSkills);
            tvStatus      = itemView.findViewById(R.id.tvStatus);
            tvDate        = itemView.findViewById(R.id.tvDate);
            tvMotivation  = itemView.findViewById(R.id.tvMotivation);
        }
    }
}