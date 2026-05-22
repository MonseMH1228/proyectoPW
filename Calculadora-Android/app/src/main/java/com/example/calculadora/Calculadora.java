package com.example.calculadora;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Calculadora extends Activity implements View.OnClickListener {

    Button[] btnDigitos = new Button[10];

    EditText pantalla;

    double op1, op2, res;

    Button btnSuma, btnResta, btnMult, btnDiv, btnPunto, btnIgual, btnLimpiar;

    int operacion = 0;
    boolean pintarPunto = true;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout panelPrincipal = new LinearLayout(this);
        panelPrincipal.setBackgroundColor(Color.BLACK);
        panelPrincipal.setOrientation(LinearLayout.VERTICAL);

        panelPrincipal.setPadding(0, 450, 0, 0);

        LinearLayout panelPantalla = new LinearLayout(this);
        panelPantalla.setOrientation(LinearLayout.VERTICAL);
        panelPantalla.setBackgroundColor(Color.GRAY);
        panelPantalla.setMinimumHeight(200);

        TextView cuadro = new TextView(this);
        cuadro.setBackgroundColor(Color.BLUE);
        cuadro.setText("Calculadora - Monse Montiel");
        cuadro.setTextColor(Color.WHITE);
        cuadro.setTextSize(24);
        cuadro.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        cuadro.setPadding(0,20,0,20);

        pantalla = new EditText(this);
        pantalla.setTextColor(Color.WHITE);
        pantalla.setTextSize(40);
        pantalla.setMaxLines(1);
        pantalla.setTextAlignment(EditText.TEXT_ALIGNMENT_TEXT_END);

        panelPantalla.addView(cuadro);
        panelPantalla.addView(pantalla);

        LinearLayout panelControles = new LinearLayout(this);
        panelControles.setBackgroundColor(Color.RED);

        LinearLayout panelBotones1 = new LinearLayout(this);
        panelBotones1.setBackgroundColor(Color.WHITE);
        panelBotones1.setOrientation(LinearLayout.VERTICAL);

        LinearLayout panelBotones2 = new LinearLayout(this);
        panelBotones2.setOrientation(LinearLayout.VERTICAL);
        panelBotones2.setBackgroundColor(Color.GREEN);

        LinearLayout li1 = new LinearLayout(this);
        LinearLayout li2 = new LinearLayout(this);
        LinearLayout li3 = new LinearLayout(this);
        LinearLayout li4 = new LinearLayout(this);

        for (int i = 0; i <= 9; i++) {
            btnDigitos[i] = new Button(this);
            btnDigitos[i].setText(i + "");
            btnDigitos[i].setOnClickListener(this);

            switch (i) {
                case 0:
                    li4.addView(btnDigitos[i]);
                    break;
                case 1:
                case 2:
                case 3:
                    li3.addView(btnDigitos[i]);
                    break;
                case 4:
                case 5:
                case 6:
                    li2.addView(btnDigitos[i]);
                    break;
                case 7:
                case 8:
                case 9:
                    li1.addView(btnDigitos[i]);
                    break;
            }
        }

        btnPunto = new Button(this);
        btnPunto.setText(".");
        btnPunto.setOnClickListener(this);

        btnIgual = new Button(this);
        btnIgual.setText("=");
        btnIgual.setOnClickListener(this);

        btnLimpiar = new Button(this);
        btnLimpiar.setText("C");
        btnLimpiar.setOnClickListener(this);

        li4.addView(btnPunto);
        li4.addView(btnIgual);
        li4.addView(btnLimpiar);

        // OPERACIONES
        btnSuma = new Button(this);
        btnSuma.setText("+");
        btnSuma.setOnClickListener(this);

        btnResta = new Button(this);
        btnResta.setText("-");
        btnResta.setOnClickListener(this);

        btnMult = new Button(this);
        btnMult.setText("*");
        btnMult.setOnClickListener(this);

        btnDiv = new Button(this);
        btnDiv.setText("/");
        btnDiv.setOnClickListener(this);

        panelBotones1.addView(li1);
        panelBotones1.addView(li2);
        panelBotones1.addView(li3);
        panelBotones1.addView(li4);

        panelBotones2.addView(btnSuma);
        panelBotones2.addView(btnResta);
        panelBotones2.addView(btnMult);
        panelBotones2.addView(btnDiv);

        panelPrincipal.addView(panelPantalla);
        panelControles.addView(panelBotones1);
        panelControles.addView(panelBotones2);
        panelPrincipal.addView(panelControles);

        setContentView(panelPrincipal);
    }

    @Override
    public void onClick(View v) {

        // BOTONES NUMÉRICOS
        for(int i = 0; i <= 9; i++){
            if(v == btnDigitos[i]){
                pantalla.setText(pantalla.getText().toString() + i);
            }
        }

        // PUNTO
        if(v == btnPunto){
            if(pintarPunto){
                pantalla.setText(pantalla.getText().toString() + ".");
                pintarPunto = false;
            }
        }

        // SUMA
        if(v == btnSuma){
            operacion = 1;
            op1 = Double.parseDouble(pantalla.getText().toString());
            pantalla.setText("");
            pintarPunto = true;
        }

        // RESTA
        if(v == btnResta){
            operacion = 2;
            op1 = Double.parseDouble(pantalla.getText().toString());
            pantalla.setText("");
            pintarPunto = true;
        }

        // MULTIPLICACIÓN
        if(v == btnMult){
            operacion = 3;
            op1 = Double.parseDouble(pantalla.getText().toString());
            pantalla.setText("");
            pintarPunto = true;
        }

        // DIVISIÓN
        if(v == btnDiv){
            operacion = 4;
            op1 = Double.parseDouble(pantalla.getText().toString());
            pantalla.setText("");
            pintarPunto = true;
        }

        // IGUAL
        if(v == btnIgual){

            op2 = Double.parseDouble(pantalla.getText().toString());

            switch(operacion){

                case 1:
                    res = op1 + op2;
                    break;

                case 2:
                    res = op1 - op2;
                    break;

                case 3:
                    res = op1 * op2;
                    break;

                case 4:
                    if(op2 != 0){
                        res = op1 / op2;
                    }else{
                        pantalla.setText("Error");
                        return;
                    }
                    break;
            }

            pantalla.setText(String.valueOf(res));
        }

        // LIMPIAR
        if(v == btnLimpiar){

            pantalla.setText("");

            op1 = 0;
            op2 = 0;
            res = 0;

            operacion = 0;

            pintarPunto = true;
        }
    }
}