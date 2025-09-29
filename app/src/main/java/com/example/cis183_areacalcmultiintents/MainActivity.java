package com.example.cis183_areacalcmultiintents;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;

public class MainActivity extends AppCompatActivity {

    //globals

    Spinner sp_j_shapes;
    ArrayAdapter<String> spinneradapter;
    Button btn_j_start_GO;
    Intent circle;
    Intent triangle;
    Intent square;
    Intent rect;

    int shape;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // code down here pal

        sp_j_shapes = findViewById(R.id.sp_v_Shapes);
        btn_j_start_GO = findViewById(R.id.btn_v_start_go);



        //we will use this to populte the spinner
        String[] shapes = new String[] {"Square", "Rectangle", "Circle", "Triangle"};

        //adapter is what links the java code with the xml for the spinner

        spinneradapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,shapes);

        sp_j_shapes.setAdapter(spinneradapter);

        //where to go and how to get there for all cotten eyed joes out there

        circle = new Intent(MainActivity.this, circle.class);
        triangle = new Intent(MainActivity.this, Triangle.class);
        square = new Intent(MainActivity.this, square.class);
        rect = new Intent(MainActivity.this, rectangle.class);

        setupSpinnerChangeListener();

    }
    //listeners and functs
    public void setupSpinnerChangeListener()
    {
        sp_j_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id)
            {
                if(position == 0)
                {
                    //square
                    shape = 0;
                    buttonclickListener(shape);
                }
                else if (position == 1)
                {
                    //rectangle
                    shape = 1;
                    buttonclickListener(shape);

                }
                else if (position == 2)
                {
                    //circle
                    shape = 2;
                    buttonclickListener(shape);
                }
                else if (position == 3)
                {
                    //triangle
                    shape = 3;
                    buttonclickListener(shape);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }

    public void buttonclickListener(int i)
    {
        btn_j_start_GO.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(i == 0)
                {
                    startActivity(square);
                }
                else if(i == 1)
                {
                    startActivity(rect);
                }
                else if (i == 2)
                {
                    startActivity(circle);
                }
                else if(i == 3)
                {
                    startActivity(triangle);
                }
                else
                {
                    return;
                }
            }
        });
    }


}