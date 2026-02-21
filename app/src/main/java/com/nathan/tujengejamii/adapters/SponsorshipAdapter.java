package com.nathan.tujengejamii.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Sponsorship;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class SponsorshipAdapter extends RecyclerView.Adapter<SponsorshipAdapter.ViewHolder> {

    private final List<Sponsorship> sponsorships;

    public SponsorshipAdapter(List<Sponsorship> sponsorships) {
        this.sponsorships = sponsorships;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sponsorship, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Sponsorship item = sponsorships.get(position);

        holder.tvSponsor.setText(item.getSponsorName() != null
                ? item.getSponsorName()
                : "NGO/Organization");

        holder.tvBeneficiary.setText(item.getBeneficiary() != null
                ? item.getBeneficiary()
                : "Community / Individual");

        holder.tvAmount.setText(item.getFormattedAmount());

        holder.tvPurpose.setText(item.getPurpose() != null
                ? item.getPurpose()
                : "General Support");

        // Status with color coding
        String status = item.getStatusDisplay();
        holder.tvStatus.setText(status);

        int statusColor;
        switch (status.toLowerCase()) {
            case "approved":
            case "completed":
                statusColor = R.color.colorSuccess;
                break;
            case "rejected":
                statusColor = R.color.colorError;
                break;
            case "pending":
            default:
                statusColor = R.color.colorWarning;
                break;
        }
        holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(statusColor));

        // Date
        Date created = item.getCreatedAt();
        if (created != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy • hh:mm a", Locale.getDefault());
            holder.tvDate.setText(sdf.format(created));
        } else {
            holder.tvDate.setText("Date unknown");
        }

        // Optional: show short description preview
        String desc = item.getDescription();
        if (desc != null && desc.length() > 80) {
            desc = desc.substring(0, 77) + "...";
        }
        holder.tvDescription.setText(desc != null ? desc : "");
    }

    @Override
    public int getItemCount() {
        return sponsorships.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSponsor, tvBeneficiary, tvAmount, tvPurpose, tvStatus, tvDate, tvDescription;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSponsor      = itemView.findViewById(R.id.tvSponsor);
            tvBeneficiary  = itemView.findViewById(R.id.tvBeneficiary);
            tvAmount       = itemView.findViewById(R.id.tvAmount);
            tvPurpose      = itemView.findViewById(R.id.tvPurpose);
            tvStatus       = itemView.findViewById(R.id.tvStatus);
            tvDate         = itemView.findViewById(R.id.tvDate);
            tvDescription  = itemView.findViewById(R.id.tvDescription);
        }
    }
}