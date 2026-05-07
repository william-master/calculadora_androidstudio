package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    EditText txtN1, txtN2, txtRes ;
    Button btAdicionar, btSub ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtN1=findViewById(R.id.txtn1);
        txtN2=findViewById(R.id.txtn2);
        txtRes=findViewById(R.id.txtRes);
        btAdicionar=findViewById(R.id.btadicionar);
        btSub=findViewById(R.id.btsubtrair);

        btAdicionar.setOnClickListener(new View.OnClickListener() {
                   @Override
                   public void onClick(View v) {
                       float n1, n2, res = 0;
                       n1 = Float.parseFloat(txtN1.getText().toString());
                       n2 = Float.parseFloat(txtN2.getText().toString());
                       res = n1 + n2 ;
                       txtRes.setText(""+ res);

                   }
               }
        );

        btSub.setOnClickListener(new View.OnClickListener() {
               @Override
               public void onClick(View v) {
                   float n1, n2, res = 0;
                   n1 = Float.parseFloat(txtN1.getText().toString());
                   n2 = Float.parseFloat(txtN2.getText().toString());
                   res = n1 - n2 ;
                   txtRes.setText(""+ res);

                                           }
                                       }
        );

        }
    }
