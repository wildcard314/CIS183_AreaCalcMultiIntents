package com.example.cis183_areacalcmultiintents;

import android.os.Bundle;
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


    }
    //listeners and functs
    public void setupSpinnerChangeListener()
    {
        sp_j_shapes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                if(position == 0)
                {
                    //square

                }
                else if (position == 1)
                {
                    //rectangle

                }
                else if (position == 2)
                {
                    //circle

                }
                else if (position == 3)
                {
                    //triangle

                }

            }
        });
    }

    public void buttonclickListener()
    {

    }


}