package com.nathan.tujengejamii.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Donation;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DonationAdapter extends RecyclerView.Adapter<DonationAdapter.ViewHolder> {

    private final List<Donation> donations;

    public DonationAdapter(List<Donation> donations) {
        this.donations = donations;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_donation, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Donation donation = donations.get(position);

        holder.tvDonor.setText(donation.getDonorName() != null
                ? donation.getDonorName()
                : "Anonymous");

        holder.tvAmount.setText(donation.getFormattedAmount());

        holder.tvPurpose.setText(donation.getPurpose() != null
                ? donation.getPurpose()
                : "General Support");

        holder.tvMethod.setText(donation.getPaymentMethod() != null
                ? donation.getPaymentMethod()
                : "Unknown");

        holder.tvStatus.setText(donation.getStatus() != null
                ? capitalize(donation.getStatus())
                : "Unknown");

        // Format date
        Date timestamp = donation.getTimestamp();
        if (timestamp != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy • hh:mm a", Locale.getDefault());
            holder.tvDate.setText(sdf.format(timestamp));
        } else {
            holder.tvDate.setText("Date unknown");
        }

        // Optional: color-code status
        switch (donation.getStatus() != null ? donation.getStatus().toLowerCase() : "") {
            case "completed":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.colorSuccess));
                break;
            case "pending":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.colorWarning));
                break;
            case "failed":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.colorError));
                break;
            default:
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.colorTextSecondary));
        }
    }

    @Override
    public int getItemCount() {
        return donations.size();
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvDonor, tvAmount, tvPurpose, tvMethod, tvStatus, tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDonor    = itemView.findViewById(R.id.tvDonor);
            tvAmount   = itemView.findViewById(R.id.tvAmount);
            tvPurpose  = itemView.findViewById(R.id.tvPurpose);
            tvMethod   = itemView.findViewById(R.id.tvMethod);
            tvStatus   = itemView.findViewById(R.id.tvStatus);
            tvDate     = itemView.findViewById(R.id.tvDate);
        }
    }
}