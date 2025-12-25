package com.example.laba4;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity implements StudentListFragment.OnStudentSelectedListener {

    private static final String KEY_SELECTED_POSITION = "selectedPosition";
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        boolean twoPanel = findViewById(R.id.detail_container) != null;

        if (savedInstanceState != null) {
            selectedPosition = savedInstanceState.getInt(KEY_SELECTED_POSITION, -1);
        }

        FragmentManager fm = getSupportFragmentManager();

        if (twoPanel) {
            fm.beginTransaction()
                    .replace(R.id.list_container, new StudentListFragment())
                    .commit();
        } else
        {
            if (savedInstanceState == null) {
                fm.beginTransaction()
                        .replace(R.id.fragment_container, new StudentListFragment())
                        .commit();
            }
        }
    }

    @Override
    public void onStudentSelected(int position) {
        selectedPosition = position;
        boolean twoPanel = findViewById(R.id.detail_container) != null;

        if (twoPanel) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.detail_container, StudentFragment.newInstance(position))
                    .commit();
        } else {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, StudentFragment.newInstance(position))
                    .addToBackStack(null)
                    .commit();
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_SELECTED_POSITION, selectedPosition);
    }
}