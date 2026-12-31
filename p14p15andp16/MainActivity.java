package com.example.p14p15andp16;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    CheckBox cbtnCricket;
    CheckBox cbtnFootball;
    CheckBox cbtnChess;
    TextView resultCbtn;
    RadioButton male;
    RadioButton female;
    RadioButton other;
    TextView resultRbtn;
    RadioGroup rg;
    TextView resultRG;
    Button btnCboxRes,btnRbtnRes,btnRGRes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btnCboxRes=findViewById(R.id.btnCbtnRes);
        btnRbtnRes=findViewById(R.id.btnRbtnSubmit);
        cbtnCricket =findViewById(R.id.cboxcricket);
        cbtnFootball=findViewById(R.id.cboxfootball);
        cbtnChess=findViewById(R.id.cboxchess);
        resultCbtn=findViewById(R.id.txtcbtnresult);
        male=findViewById(R.id.rbtnmale);
        female=findViewById(R.id.rbtnfemale);
        other=findViewById(R.id.rbtnother);
        resultRbtn=findViewById(R.id.txtgenderresult);

        rg=findViewById(R.id.rgroupbtn);
        resultRG=findViewById(R.id.rgresult);
        btnRGRes=findViewById(R.id.rgbtnRes);

        btnRGRes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               int selectedRGID= rg.getCheckedRadioButtonId();
               if(selectedRGID == -1){
                   resultRG.setText("Select Radio Button");
               }else{
                   RadioButton selected=findViewById(selectedRGID);
                   resultRG.setText("Selected Gender:"+selected.getText().toString());
               }
            }
        });

        btnCboxRes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String resCheckBox="Selected Hobbies:";
                if(cbtnCricket.isChecked()){
                    resCheckBox+="Cricket,";
                }
                if(cbtnFootball.isChecked()){
                    resCheckBox+="Football,";
                }
                if(cbtnChess.isChecked()){
                    resCheckBox +="Chess,";
                }
                resultCbtn.setText(resCheckBox);
            }
        });

        btnRbtnRes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String resCheckBox="Selected Gender:";
                if(male.isChecked()){
                    resCheckBox+="Male,";
                }
                if(female.isChecked()){
                    resCheckBox+="Female,";
                }
                if(other.isChecked()){
                    resCheckBox +="Other,";
                }
                resultRbtn.setText(resCheckBox);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}