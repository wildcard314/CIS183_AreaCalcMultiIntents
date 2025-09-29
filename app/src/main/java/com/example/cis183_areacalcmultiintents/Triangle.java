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

public class Triangle extends AppCompatActivity {

    //globals
    EditText et_j_tri_sideA;
    EditText et_j_tri_sideB;
    EditText et_j_tri_sideC;
    EditText et_j_tri_base;
    EditText et_j_tri_height;
    TextView tv_j_tri_Calculated;
    Button btn_j_tri_back;

    Intent home;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_triangle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //matching them up
        et_j_tri_sideA = findViewById(R.id.et_v_tri_sideA);
        et_j_tri_sideB = findViewById(R.id.et_v_tri_sideB);
        et_j_tri_sideC = findViewById(R.id.et_v_tri_sideC);
        et_j_tri_base = findViewById(R.id.et_v_tri_Base);
        et_j_tri_height = findViewById(R.id.et_v_tri_height);
        tv_j_tri_Calculated = findViewById(R.id.tv_v_tri_calculated);
        btn_j_tri_back = findViewById(R.id.btn_v_tri_back);

        triTextChangeListener();

        home = new Intent(Triangle.this, MainActivity.class);
        homebtnListener();


    }
    //functs and things (listeners that i hate but love)

    public void triTextChangeListener()
    {
        // i really hope there was an easier way to do this
        et_j_tri_sideA.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setChangeTri(et_j_tri_sideA.getText().toString(),et_j_tri_sideB.getText().toString(),et_j_tri_sideC.getText().toString(),et_j_tri_base.getText().toString(),et_j_tri_height.getText().toString());
            }
        });

        et_j_tri_sideB.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setChangeTri(et_j_tri_sideA.getText().toString(),et_j_tri_sideB.getText().toString(),et_j_tri_sideC.getText().toString(),et_j_tri_base.getText().toString(),et_j_tri_height.getText().toString());
            }
        });

        et_j_tri_sideC.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setChangeTri(et_j_tri_sideA.getText().toString(),et_j_tri_sideB.getText().toString(),et_j_tri_sideC.getText().toString(),et_j_tri_base.getText().toString(),et_j_tri_height.getText().toString());
            }
        });

        et_j_tri_base.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setChangeTri(et_j_tri_sideA.getText().toString(),et_j_tri_sideB.getText().toString(),et_j_tri_sideC.getText().toString(),et_j_tri_base.getText().toString(),et_j_tri_height.getText().toString());
            }
        });

        et_j_tri_height.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {

            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count)
            {
                setChangeTri(et_j_tri_sideA.getText().toString(),et_j_tri_sideB.getText().toString(),et_j_tri_sideC.getText().toString(),et_j_tri_base.getText().toString(),et_j_tri_height.getText().toString());
            }
        });





    }

    public void setChangeTri(String A,String B,String C,String Ba,String H)
    {
        if(A.isEmpty())
        {
            return;
        }
        if(B.isEmpty())
        {
            return;
        }
        if(C.isEmpty())
        {
            return;
        }
        if(Ba.isEmpty())
        {
            return;
        }
        if(H.isEmpty())
        {
            return;
        }

        double sideA = Double.parseDouble(A);
        double sideB = Double.parseDouble(B);
        double sideC = Double.parseDouble(C);
        double sideBa = Double.parseDouble(Ba);
        double sideH = Double.parseDouble(H);

        double perimeter = sideA + sideB + sideC;
        double Area = .5*sideBa*sideH;

        tv_j_tri_Calculated.setText("Area = " + Area + "\nPerimeter = " + perimeter);


    }

    public void homebtnListener()
    {
        btn_j_tri_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(home);
            }
        });
    }





}