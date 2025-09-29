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
import java.lang.reflect.Array;

public class circle extends AppCompatActivity {

    EditText et_j_circle_data;
    TextView tv_j_circle_calculated;
    Button btn_j_circle_back;
    Intent home;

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

        textChangeListenerRadius();

        home = new Intent(circle.this, MainActivity.class);
        homebtnListener();
    }
    // linsters and functs (they getting funky)

    public void textChangeListenerRadius()
    {
        et_j_circle_data.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s)
            {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after)
            {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setCalculatedCircle(et_j_circle_data.getText().toString());
            }
        });
    }

    public void setCalculatedCircle(String r)
    {
        if(r.isEmpty())
        {
            return;
        }
        double radius = Double.parseDouble(r);
        double pi = Math.PI;

        double area = pi = Math.pow(radius, 2);
        double perimeter = 2 * pi * radius;

        tv_j_circle_calculated.setText("Area = " + area + "\nPerimeter = " + perimeter);
    }

    public void homebtnListener()
    {
        btn_j_circle_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(home);
            }
        });
    }


}