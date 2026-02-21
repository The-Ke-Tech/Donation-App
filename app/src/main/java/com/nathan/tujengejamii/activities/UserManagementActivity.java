package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.adapters.UserAdapter;
import com.nathan.tujengejamii.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserManagementActivity extends AppCompatActivity implements UserAdapter.OnUserActionListener {

    private RecyclerView recyclerView;
    private UserAdapter adapter;
    private List<User> userList;
    private List<User> filteredList;
    private ProgressBar progressBar;
    private SwipeRefreshLayout swipeRefresh;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_management);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("User Management");
        }

        db = FirebaseFirestore.getInstance();
        userList = new ArrayList<>();
        filteredList = new ArrayList<>();

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        swipeRefresh = findViewById(R.id.swipeRefresh);

        adapter = new UserAdapter(filteredList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        swipeRefresh.setOnRefreshListener(this::loadUsers);
        loadUsers();
    }

    private void loadUsers() {
        progressBar.setVisibility(View.VISIBLE);
        swipeRefresh.setRefreshing(false);

        db.collection("users")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        progressBar.setVisibility(View.GONE);
                        if (task.isSuccessful()) {
                            userList.clear();
                            for (QueryDocumentSnapshot document : task.getResult()) {
                                User user = document.toObject(User.class);
                                user.setUserId(document.getId()); // set the document ID
                                userList.add(user);
                            }
                            filterList(""); // show all initially
                        } else {
                            Toast.makeText(UserManagementActivity.this,
                                    "Error loading users: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    private void filterList(String query) {
        filteredList.clear();
        if (query.isEmpty()) {
            filteredList.addAll(userList);
        } else {
            for (User user : userList) {
                if (user.getName().toLowerCase().contains(query.toLowerCase()) ||
                        user.getEmail().toLowerCase().contains(query.toLowerCase())) {
                    filteredList.add(user);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_user_management, menu);
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filterList(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filterList(newText);
                return false;
            }
        });
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        } else if (item.getItemId() == R.id.filter_pending) {
            filterByStatus("pending");
            return true;
        } else if (item.getItemId() == R.id.filter_active) {
            filterByStatus("active");
            return true;
        } else if (item.getItemId() == R.id.filter_suspended) {
            filterByStatus("suspended");
            return true;
        } else if (item.getItemId() == R.id.filter_all) {
            filterList("");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void filterByStatus(String status) {
        filteredList.clear();
        for (User user : userList) {
            if (user.getStatus().equalsIgnoreCase(status)) {
                filteredList.add(user);
            }
        }
        adapter.notifyDataSetChanged();
    }

    // ---------- UserAdapter.OnUserActionListener callbacks ----------
    @Override
    public void onApproveUser(User user) {
        updateUserStatus(user, "active");
    }

    @Override
    public void onSuspendUser(User user) {
        updateUserStatus(user, "suspended");
    }

    @Override
    public void onActivateUser(User user) {
        updateUserStatus(user, "active");
    }

    @Override
    public void onChangeRole(User user, String newRole) {
        db.collection("users").document(user.getUserId())
                .update("role", newRole)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Role updated to " + newRole, Toast.LENGTH_SHORT).show();
                        user.setRole(newRole);
                        adapter.notifyDataSetChanged(); // refresh item
                    } else {
                        Toast.makeText(this, "Failed to update role", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void updateUserStatus(User user, String newStatus) {
        db.collection("users").document(user.getUserId())
                .update("status", newStatus)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "User " + newStatus, Toast.LENGTH_SHORT).show();
                        user.setStatus(newStatus);
                        adapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(this, "Failed to update status", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}