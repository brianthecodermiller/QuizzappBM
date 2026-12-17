package com.example.quizappbm;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;

public class leaderBrdjava extends AppCompatActivity {

    private ListView leaderboardListView;
    private Button backToQuizButton;
    private ArrayList<String> leaderboardList;
    private ArrayAdapter<String> adapter;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leader_brdjava);

        leaderboardListView = findViewById(R.id.leaderboardListView);
        backToQuizButton = findViewById(R.id.backToQuizButton);

        leaderboardList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, leaderboardList);
        leaderboardListView.setAdapter(adapter);

        databaseReference = FirebaseDatabase.getInstance("https://fir-demobm1-default-rtdb.firebaseio.com").getReference("leaderboard");

        loadLeaderboardData();

        backToQuizButton.setOnClickListener(v -> {
            Intent intent = new Intent(leaderBrdjava.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void loadLeaderboardData() {
        databaseReference.orderByChild("score").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                leaderboardList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    ScoreEntry entry = dataSnapshot.getValue(ScoreEntry.class);
                    if (entry != null) {
                        leaderboardList.add(entry.getUsername() + ": " + entry.getScore() + " pts");
                    }
                }
                // Reverse list so highest score is at top
                Collections.reverse(leaderboardList);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(leaderBrdjava.this, "Failed to load leaderboard", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
