package com.example.pmgame;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button btn10, btn20, ch, submit;
    private TextView num1, num2, right, wrong;
    private EditText answer;

    private String mul;
    private int Fnum, Snum, p , m ;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btn10 = findViewById(R.id.button);
        btn20 = findViewById(R.id.button2);
        ch = findViewById(R.id.button3);
        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.editTextText2);
        answer = findViewById(R.id.editTextText);
        right = findViewById(R.id.right);
        wrong = findViewById(R.id.wrong);
        submit=findViewById(R.id.button4);

        btn10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fnum = (int) (Math.random() * 10);
                Snum = (int) (Math.random() * 10);
                num1.setText(Fnum + "");
                num2.setText(Snum + "");


            }
        });

        btn20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fnum = (int) ((Math.random() * 100 - 10 + 1)) + 10;
                Snum = (int) ((Math.random() * 100 - 10 + 1)) + 10;

                while (Fnum < 10 || Snum < 10) {
                    Fnum = (int) ((Math.random() * 100 - 10 + 1)) + 10;
                    Snum = (int) ((Math.random() * 100 - 10 + 1)) + 10;
                }
                num1.setText(Fnum + "");
                num2.setText(Snum + "");



            }
        });


      ch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Fnum = (int) ((Math.random() * 100 - 10 + 1)) + 10;
                Snum = (int) ((Math.random() * 100 - 10 + 1)) + 10;

                while (Fnum < 10 || Snum < 10) {
                    Fnum = (int) ((Math.random() * 100 - 10 + 1)) + 10;
                    Snum = (int) ((Math.random() * 100 - 10 + 1)) + 10;
                }
                num1.setText(Fnum + "");
                num2.setText(Snum + "");



            }
        });

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String ans=answer.getText().toString();
                mul=Fnum*Snum+"";
                if (ans.equals(mul)){
                   right.setText((p=p+1)+"");}
                else{
                  wrong.setText((m=m+1)+"");
                }

            }
        });

    }
}