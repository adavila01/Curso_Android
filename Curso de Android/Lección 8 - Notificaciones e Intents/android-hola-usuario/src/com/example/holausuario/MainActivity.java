package com.example.holausuario;
/*Clases iniciales*/
import android.os.Bundle;
import android.app.Activity;
/* Clases para el uso de esos views y widges
 * Tambien admite android.tipo.* por ejemplo
 * adroid.widget.*  o android.view.View.* o
 * android.view.*
 * */

/*Controles*/
import android.view.View;
import android.view.View.OnClickListener;
import android.view.Menu;
/*Widget*/
import android.widget.Button;
import android.widget.EditText;
/*comunicacion entre elementos*/
import android.content.Intent;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    	//Obterner referencia a los controles de la interfaz
    	final EditText TxtNombre = (EditText)findViewById(R.id.TxtNombre);
    	final Button BtnIra = (Button)findViewById(R.id.BtnIra);
    	//Implementacion evento "click"
    	//BtnIra.setOnClickListener(type name = new type(arguments););
    	BtnIra.setOnClickListener(new OnClickListener() {
    		@Override
    		public void onClick(View v){
    			//Creo el Intent
    			Intent mi_intent = new Intent(MainActivity.this,FrmSaludo.class);
    			/*Creamos el objeto Bundle que contendra la informacion a pasar a
    			 * la actividad llamada, para llenar el bundle se usan los metodos
    			 * putString('clave', valor) 
    			 * clave: nombre con el que se identificara en la actividad llamada.
    			 * valor: es lo con contendra el identificador clave. 
    			 */  			
    			Bundle mi_bundle = new Bundle();
    			mi_bundle.putString("NOMBRE",TxtNombre.getText().toString());
    			//añadimos la informacion al Intent
    			mi_intent.putExtras(mi_bundle);
    			//Iniciamos la nueva actividad
    			startActivity(mi_intent);	
    		}
    	});
    	
    } // protected void onCreate(Bundle savedInstance....


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
    
}
