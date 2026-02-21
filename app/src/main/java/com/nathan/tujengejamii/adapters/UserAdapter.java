package com.nathan.tujengejamii.adapters;

import static java.security.AccessController.*;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;


import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.User;

import java.security.AccessController;
import java.util.List;

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.UserViewHolder> {

    private List<User> userList;
    private OnUserActionListener listener;
    private AccessController itemView;

    public interface OnUserActionListener {
        void onApproveUser(User user);
        void onSuspendUser(User user);
        void onActivateUser(User user);
        void onChangeRole(User user, String newRole);
    }

    public UserAdapter(List<User> userList, OnUserActionListener listener) {
        this.userList = userList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        User user = userList.get(position);
        holder.tvName.setText(user.getName());
        holder.tvEmail.setText(user.getEmail());
        holder.tvRole.setText("Role: " + user.getRole());
        holder.tvStatus.setText("Status: " + user.getStatus());

        // Set status color
        switch (user.getStatus().toLowerCase()) {
            case "pending":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.statusPending));
                break;
            case "active":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.statusApproved));
                break;
            case "suspended":
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.statusRejected));
                break;
            default:
                holder.tvStatus.setTextColor(holder.itemView.getContext().getColor(R.color.textColorSecondary));
        }

        // Show/hide buttons based on status
        if ("pending".equalsIgnoreCase(user.getStatus())) {
            holder.btnApprove.setVisibility(View.VISIBLE);
            holder.btnSuspend.setVisibility(View.GONE);
            holder.btnActivate.setVisibility(View.GONE);
        } else if ("active".equalsIgnoreCase(user.getStatus())) {
            holder.btnApprove.setVisibility(View.GONE);
            holder.btnSuspend.setVisibility(View.VISIBLE);
            holder.btnActivate.setVisibility(View.GONE);
        } else if ("suspended".equalsIgnoreCase(user.getStatus())) {
            holder.btnApprove.setVisibility(View.GONE);
            holder.btnSuspend.setVisibility(View.GONE);
            holder.btnActivate.setVisibility(View.VISIBLE);
        } else {
            holder.btnApprove.setVisibility(View.GONE);
            holder.btnSuspend.setVisibility(View.GONE);
            holder.btnActivate.setVisibility(View.GONE);
        }

        // Button click listeners
        holder.btnApprove.setOnClickListener(v -> listener.onApproveUser(user));
        holder.btnSuspend.setOnClickListener(v -> listener.onSuspendUser(user));
        holder.btnActivate.setOnClickListener(v -> listener.onActivateUser(user));

        // Role change click
        holder.tvRole.setOnClickListener(v -> showRoleDialog(user, v));

    }

    private void showRoleDialog(User user, View view) {
        String[] roles = {"citizen", "leader", "ngo", "admin"};

        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
        builder.setTitle("Select new role for " + user.getName());
        builder.setItems(roles, (dialog, which) -> {
            listener.onChangeRole(user, roles[which]);
        });
        builder.show();
    }


    @Override
    public int getItemCount() {
        return userList.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail, tvRole, tvStatus;
        Button btnApprove, btnSuspend, btnActivate;

        UserViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvRole = itemView.findViewById(R.id.tvRole);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnApprove = itemView.findViewById(R.id.btnApprove);
            btnSuspend = itemView.findViewById(R.id.btnSuspend);
            btnActivate = itemView.findViewById(R.id.btnActivate);
        }
    }
}