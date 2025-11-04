package com.example.androidviews;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.app.Activity;


public class MainActivity extends Activity implements OnClickListener {
	 /*
	  * Lo primero es crear referancias de cada view (objeto)  creado en el activity_main.
	  * El método que usaremos es: 
	  * detectar cualquier click de la pantalla en un solo objeto y despues ver
	  * a cual objeto se hizo click y generar una accion correspondiente.
	  */

	// 	PRIMERO: 
	//	hay que declarar objetos del tipo apropiado aquí (la raiz de la clase)
	// 	para poder controrar los views de los activitys desde cualquier método  de esta clase;
	TextView lblMensaje1;
	EditText edtTexto1; 	
	Button btnButton1;	
	CheckBox chkCheck1;
	RadioButton rbtRadioButton1; 
	RadioButton rbtRadioButton2;


	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		//	SEGUNDO:
		// 	hay que crear la referencia de los objeto declarados en la raiz
		// 	aquí (metodo onCreate) que es el que se ejecuta cuando el 
		// 	acitity (pantalla) se forma.
		// 	NOTA aqui solo hay que asignar los objetos declarados, ya que si
		//	se redefinen en este metodo se convierten en privados del mismo
		lblMensaje1	= (TextView)findViewById(R.id.lblMensaje1);
		edtTexto1 	= (EditText)findViewById(R.id.edtTexto1);
		btnButton1 	= (Button)findViewById(R.id.btnBoton1);
		chkCheck1	= (CheckBox)findViewById(R.id.chkCheck1);
		rbtRadioButton1 = (RadioButton)findViewById(R.id.rbtRadioButton1);
		rbtRadioButton2 = (RadioButton)findViewById(R.id.rbtRadioButton2);

		//	TERCERO
		//	Java no permite multiherncia asi que hay que decirle a cada objeto que  
		// 	deba escuhar un click en que contexto se utilizará, en este ejemplo es 
		//	this (este contexto)
		
		btnButton1.setOnClickListener(this);
		chkCheck1.setOnClickListener(this);
		rbtRadioButton1.setOnClickListener(this);
		rbtRadioButton2.setOnClickListener(this);

	}

	// CUARTO
	// Hay agregar el metodo onClick(View arg0) que recibe como parameto el objeto de
	// tipo view que fue cliqueado y despues hay que averiguar cual fue para poder
	// asignarle una accion
	@Override
	public void onClick(View v) {
		// TODO Auto-generated method stub
		String miMensaje = "EditText dice: " + edtTexto1.getText().toString() + (char)10 +  "El click fue en: ";
		//lblMensaje1.setText("EditText dice: " + edtTexto1.getText().toString() + " | El click fue en: ");
		
		switch (v.getId()) {
		case R.id.btnBoton1:
			miMensaje += "botón " + btnButton1.getText().toString();			
			break;

		case R.id.chkCheck1:
			miMensaje += "check " + chkCheck1.getText().toString();	
			if (chkCheck1.isChecked()) {
				chkCheck1.setText("Casilla chequeada");
			} else {
				chkCheck1.setText("Check en la casilla");
			}
			break;

		case R.id.rbtRadioButton1:
			miMensaje += "Radio " + rbtRadioButton1.getText().toString();			
			break;

		case R.id.rbtRadioButton2:
			miMensaje += "Radio " + rbtRadioButton2.getText().toString();						
			break;

		default:
			break;
		}
		lblMensaje1.setText(miMensaje);
	}


}
