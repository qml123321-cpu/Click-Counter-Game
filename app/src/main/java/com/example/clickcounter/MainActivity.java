package com.example.clickcounter;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView Title, Score, Target;
    Button btnClick, btnRestart;
    RadioGroup R_Language, R_Level;
    RadioButton r_English, r_Arabic, r_Easy, r_Medium, r_Hard;
    SharedPreferences preferences;

    int score = 0;
    int target = 20;
    String language = "English";
    String level = "Easy";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Title = findViewById(R.id.Title);
        Score = findViewById(R.id.Score);
        Target = findViewById(R.id.Target);
        btnClick = findViewById(R.id.btnClick);
        btnRestart = findViewById(R.id.btnRestart);
        R_Language = findViewById(R.id.R_Language);
        R_Level = findViewById(R.id.R_Level);
        r_English = findViewById(R.id.r_English);
        r_Arabic = findViewById(R.id.r_Arabic);
        r_Easy = findViewById(R.id.r_Easy);
        r_Medium = findViewById(R.id.r_Medium);
        r_Hard = findViewById(R.id.r_Hard);

        preferences = getSharedPreferences("Game", MODE_PRIVATE);

        language = preferences.getString("language", "English");
        level = preferences.getString("level", "Easy");

        load_Data();
        setTarget();
        updateText();

        btnClick.setOnClickListener(v -> {
            score++;
            updateText();

            if (score >= target) {
                if (language.equals("Arabic")) {
                    Toast.makeText(this, "فزت!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "You Win!", Toast.LENGTH_SHORT).show();
                }

                btnClick.setEnabled(false);
            }
        });

        btnRestart.setOnClickListener(v -> {
            score = 0;
            btnClick.setEnabled(true);
            updateText();
        });

        R_Language.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.r_Arabic) {
                language = "Arabic";
            } else {
                language = "English";
            }

            saveData();
            updateText();
        });

        R_Level.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.r_Medium) {
                level = "Medium";
            } else if (checkedId == R.id.r_Hard) {
                level = "Hard";
            } else {
                level = "Easy";
            }

            score = 0;
            btnClick.setEnabled(true);

            setTarget();
            saveData();
            updateText();
        });
    }



    private void saveData() {
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("language", language);
        editor.putString("level", level);
        editor.apply();
    }

    private void load_Data() {
        if (language.equals("Arabic")) {
            r_Arabic.setChecked(true);
        } else {
            r_English.setChecked(true);
        }

        if (level.equals("Medium")) {
            r_Medium.setChecked(true);
        } else if (level.equals("Hard")) {
            r_Hard.setChecked(true);
        } else {
            r_Easy.setChecked(true);
        }
    }
    private void setTarget() {
        if (level.equals("Medium")) {
            target = 50;
        } else if (level.equals("Hard")) {
            target = 100;
        } else {
            target = 20;
        }
    }
    private void updateText() {
        if (language.equals("Arabic")) {
            Title.setText("لعبة الضغط");
            Score.setText("النقاط: " + score);
            Target.setText("الهدف: " + target);
            btnClick.setText("اضغط هنا");
            btnRestart.setText("إعادة");

            r_English.setText("الإنجليزية");
            r_Arabic.setText("العربية");
            r_Easy.setText("سهل");
            r_Medium.setText("متوسط");
            r_Hard.setText("صعب");
        } else {
            Title.setText("Click Counter Game");
            Score.setText("Score: " + score);
            Target.setText("Target: " + target);
            btnClick.setText("CLICK ME");
            btnRestart.setText("Restart");

            r_English.setText("English");
            r_Arabic.setText("Arabic");
            r_Easy.setText("Easy");
            r_Medium.setText("Medium");
            r_Hard.setText("Hard");
        }
    }
}