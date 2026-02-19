package com.example.taxcalcuator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class SecondActivity extends AppCompatActivity {



    TextInputEditText tvText1,tvText2,tvText3,tvText4,tvText5,tvText6,tvText7,tvText8,tvText9,tvText10,tvText11,tvText12,tvText13;
    Button button;

    TextView edShow;




    String [] item = {"General Man - BDT 350,000","Woman - BDT 400,000 ","65 years or older citizen - BDT 400,000",
            "Physical or Mental unfit person - BDT 475,000","Gazetted Freedom Fighter - BDT 500,000","Third Gender - BDT 475,000"};
    AutoCompleteTextView autoCompleteTextView;
    ArrayAdapter<String> adapterItem;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        tvText1 = findViewById(R.id.tvText1);
        tvText2 = findViewById(R.id.tvText2);
        tvText3 = findViewById(R.id.tvText3);
        tvText4 = findViewById(R.id.tvText4);
        tvText5 = findViewById(R.id.tvText5);
        tvText6 = findViewById(R.id.tvText6);
        tvText7 = findViewById(R.id.tvText7);
        tvText8 = findViewById(R.id.tvText8);
        tvText9 = findViewById(R.id.tvText9);
        tvText10 = findViewById(R.id.tvText10);
        tvText11 = findViewById(R.id.tvText11);
        tvText12 = findViewById(R.id.tvText12);
        tvText13 = findViewById(R.id.tvText13);
        edShow = findViewById(R.id.edShow);
        button = findViewById(R.id.button);





        autoCompleteTextView = findViewById(R.id.auto_complete_txt);
        adapterItem = new ArrayAdapter<String>(this,R.layout.list_items,item);
        autoCompleteTextView.setAdapter(adapterItem);


        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                String item = adapterView.getItemAtPosition(i).toString();
                Toast.makeText(SecondActivity.this,"Item" + item,Toast.LENGTH_SHORT).show();

            }
        });



        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {



                String myString1 = tvText1.getText().toString();
                String myString2 = tvText2.getText().toString();
                String myString3 = tvText3.getText().toString();
                String myString4 = tvText4.getText().toString();
                String myString5 = tvText5.getText().toString();
                String myString6 = tvText6.getText().toString();
                String myString7 = tvText7.getText().toString();
                String myString8 = tvText8.getText().toString();
                String myString9 = tvText9.getText().toString();
                String myString10 = tvText10.getText().toString();
                String myString11 = tvText11.getText().toString();
                String myString12 = tvText12.getText().toString();
                String myString13 = tvText13.getText().toString();





                 if (tvText1.length()>0 && tvText2.length()>0 && tvText3.length() >0 && tvText4.length()>0  && tvText5.length() >0 && tvText6.length()>0 && tvText7.length()>0
                 && tvText8.length()>0 && tvText9.length()>0 && tvText10.length()>0 &&tvText11.length()>0 && tvText12.length()>0 && tvText13.length()>0);
                {

                    int myInt1 = Integer.parseInt(myString1);
                    int myInt2 = Integer.parseInt(myString2);
                    int myInt3 = Integer.parseInt(myString3);
                    int myInt4 = Integer.parseInt(myString4);
                    int myInt5 = Integer.parseInt(myString5);
                    int myInt6 = Integer.parseInt(myString6);
                    int myInt7 = Integer.parseInt(myString7);
                    int myInt8 = Integer.parseInt(myString8);
                    int myInt9 = Integer.parseInt(myString9);
                    int myInt10 = Integer.parseInt(myString10);
                    int myInt11 = Integer.parseInt(myString11);
                    int myInt12 = Integer.parseInt(myString12);
                    int myInt13 = Integer.parseInt(myString13);

                    int mainOutput = 0;

                    int result = myInt1 + myInt2 + myInt3 + myInt4 + myInt5 + myInt6 + myInt7 + myInt8 + myInt9 + myInt10 + myInt11 + myInt12 + myInt13;


                    if (result <= 300000) mainOutput = (result * 0);
                    else if (result <= 400000) mainOutput = (int) ((result - 300000) * 0.05);
                    else if (result <= 700000)
                        mainOutput = (int) (50000 + (result - 400000) * 0.10);
                    else if (result <= 1100000) mainOutput = (int) (30000 + result - 700000 * 0.15);
                    else if (result <= 1600000)
                        mainOutput = (int) (60000 + result - 1100000 * 0.20);
                    else
                        mainOutput = (int) (5000 + 30000 + 60000 + 100000 + (result - 1700000) * 0.25);




                    edShow.setText("Your total yearly earning " + result + "\n Your yearly tax " + mainOutput);

                }















            }
        });






















    }
}