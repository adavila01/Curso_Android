package com.example.holausuario;

import android.os.Bundle;
import android.app.Activity;
import android.widget.TextView;

public class FrmSaludo extends Activity {
	@Override
	protected void onCreate (Bundle saveInstanceState) {
		super.onCreate(saveInstanceState);
		setContentView(R.layout.activity_saludo);
		//Crear referencia de los controles del layout de esta actividad
		TextView LblSaludo = (TextView)findViewById(R.id.LblSaludo);
		//Creo un Bundle y recupero la informacion enviada por la actividad llamadora
		Bundle mi_bundle = this.getIntent().getExtras();
		/* Construyo el texto que se vera en la definicion de pantalla activity_saludo.xml
		 *  de la actividad FrmSaludo.java usando el objeto LblSaludo que contine la 
		 *  referencia LblSaludo de este layout
		 */
		LblSaludo.setText("Hola " + mi_bundle.getString("NOMBRE"));
	}
}
