package com.example.quizappbm;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ScoreActivity extends AppCompatActivity {
    public TextView questionScoreTV;
    public Button viewLeaderboardBtn;
    public Button emailBtn;
    public String username;
    public int score;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        questionScoreTV = findViewById(R.id.questionScore);
        viewLeaderboardBtn = findViewById(R.id.viewLeaderboardBtn);
        emailBtn = findViewById(R.id.EmailBtn);

        Intent intent = getIntent();
        score = intent.getIntExtra("Score", 0);
        username = intent.getStringExtra("USERNAME");

        if (username == null || username.isEmpty()) {
            username = "Anonymous";
        }

        questionScoreTV.setText("Score " + score + "/9");

        // Save score to Firebase
        saveScoreToFirebase(username, score);

        viewLeaderboardBtn.setOnClickListener(v -> {
            Intent leaderboardIntent = new Intent(ScoreActivity.this, leaderBrdjava.class);
            startActivity(leaderboardIntent);
            finish();
        });

        emailBtn.setOnClickListener(v -> composeEmail(new String[]{}, "My Quiz Score: " + score));
    }

    public void saveScoreToFirebase(String username, int score) {
        DatabaseReference databaseReference = FirebaseDatabase.getInstance("https://fir-demobm1-default-rtdb.firebaseio.com").getReference("leaderboard");
        String key = databaseReference.push().getKey();
        ScoreEntry entry = new ScoreEntry(username, score);
        if (key != null) {
            databaseReference.child(key).setValue(entry)
                    .addOnSuccessListener(aVoid -> Toast.makeText(ScoreActivity.this, "Score saved to Firebase!", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e -> Toast.makeText(ScoreActivity.this, "Failed to save score: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }

    public void composeEmail(String[] addresses, String subject) {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra(Intent.EXTRA_EMAIL, addresses);
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        }
    }
}
