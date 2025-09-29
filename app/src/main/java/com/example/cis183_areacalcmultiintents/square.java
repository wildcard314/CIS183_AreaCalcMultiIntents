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

public class square extends AppCompatActivity {

    EditText et_j_sq_length;
    TextView tv_j_sq_calculated;
    Button btn_j_sq_back;

    Intent home;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_square);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        et_j_sq_length = findViewById(R.id.et_v_sq_length);
        tv_j_sq_calculated = findViewById(R.id.tv_v_sq_calculated);
        btn_j_sq_back = findViewById(R.id.btn_v_sq_back);


        squareListener();
        home = new Intent(square.this, MainActivity.class);
        homebtnListener();

    }
    //linsters and fuinctsion - yep

    public void squareListener()
    {
        et_j_sq_length.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                squareCalc(et_j_sq_length.getText().toString());
            }
        });
    }

    public void squareCalc(String l)
    {
        if(l.isEmpty())
        {
            return;
        }

        double length = Double.parseDouble(l);

        double area = length * length;
        double perimeter = length *4;

        tv_j_sq_calculated.setText("Area = " + area + "\nPerimeter = " + perimeter);
    }

    public void homebtnListener()
    {
        btn_j_sq_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(home);
            }
        });
    }

}