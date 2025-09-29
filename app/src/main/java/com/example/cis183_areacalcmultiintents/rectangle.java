package com.example.cis183_areacalcmultiintents;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class rectangle extends AppCompatActivity {
    //globes

    TextView tv_j_rect_calculated;
    EditText et_j_rect_base;
    EditText et_j_rect_height;
    Button btn_j_rect_back;
    Intent home;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_rectangle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tv_j_rect_calculated = findViewById(R.id.tv_v_rect_Calculated);
        et_j_rect_base = findViewById(R.id.et_v_rect_base);
        et_j_rect_height = findViewById(R.id.et_v_rect_height);
        btn_j_rect_back = findViewById(R.id.btn_v_rect_back);

        rectListener();

        home = new Intent(rectangle.this, MainActivity.class);
        homebtnListener();

    }

    //funscts- yeah :)

    public void rectListener()
    {
        et_j_rect_height.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                rectCalculate(et_j_rect_base.getText().toString(), et_j_rect_height.getText().toString());
            }
        });

        et_j_rect_base.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                rectCalculate(et_j_rect_base.getText().toString(), et_j_rect_height.getText().toString());
            }
        });


    }

    public void rectCalculate(String b, String h)
    {
        if(b.isEmpty())
        {
            return;
        }
        if(h.isEmpty())
        {
            return;
        }

        double base = Double.parseDouble(b);
        double height = Double.parseDouble(h);

        double area = base * height;
        double perimeter = base + base + height + height;

        tv_j_rect_calculated.setText("Area = " + area + "\nPerimeter = " + perimeter);


    }

    public void homebtnListener()
    {
        btn_j_rect_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(home);
            }
        });
    }

}