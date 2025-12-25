package com.example.laba4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class StudentFragment extends Fragment {

    private static final String STUDENT_POSITION = "student_position";

    public static StudentFragment newInstance(int position) {
        StudentFragment fragment = new StudentFragment();
        Bundle arg = new Bundle();
        arg.putInt(STUDENT_POSITION, position);
        fragment.setArguments(arg);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_student_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Bundle arg = getArguments();
        if (arg != null) {
            int position = arg.getInt(STUDENT_POSITION, -1);
            Student student = Studenthome.getStudentBypos(position);

            if (student != null) {
                TextView tvFIO = view.findViewById(R.id.tvFIO);
                TextView tvMissedClasses = view.findViewById(R.id.tvMissedClasses);
                TextView tvCompletedLabs = view.findViewById(R.id.tvCompletedLabs);

                tvFIO.setText("ФИО: " + student.getName());
                tvMissedClasses.setText("Пропущено занятий: " + student.getMisslab());
                tvCompletedLabs.setText("Выполнено ЛР: " + student.getCompletedlab());
            }
        }
    }
}