package com.example.cis183_areacalcmultiintents;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class circle extends AppCompatActivity {

    EditText et_j_circle_data;
    TextView tv_j_circle_calculated;
    Button btn_j_circle_back;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_circle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        et_j_circle_data = findViewById(R.id.et_v_circle_data);
        tv_j_circle_calculated = findViewById(R.id.tv_v_circle_calculated);
        btn_j_circle_back = findViewById(R.id.btn_v_circle_back);

        

    }


}