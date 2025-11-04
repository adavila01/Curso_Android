package com.example.cuadrosdedailogo;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;



public class MainActivity extends Activity {
	
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // BtnAlerta
        final Button BtnAlerta = (Button)findViewById(R.id.BtnAlerta);
        BtnAlerta.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				mostrar_DialogoAlerta();
				
			}
		});

        //Boton confirmar
        final Button BtnConfirmacion = (Button)findViewById(R.id.BtnConfirmacion);
        BtnConfirmacion.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				mostrar_DialogoConfirmar();
			}
		});
        
        //Boton seleccionar
        final Button BtnSeleccion = (Button)findViewById(R.id.BtnSeleccion);
        BtnSeleccion.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				mostrar_DialogoSeleccionar();
			}
		});
        
        
    }
        
    
    /*Metodo para mostrar dialogo alerta*/
    private void mostrar_DialogoAlerta() {
    	AlertDialog.Builder builder = new AlertDialog.Builder(this);
    	builder.setMessage("Saldra de la app");
    	builder.setTitle("Error");
    	builder.setCancelable(false);
    	
    	builder.setPositiveButton("Ok", new DialogInterface.OnClickListener() {
			
			@Override
			public void onClick(DialogInterface dialogo, int which) {
				// TODO Auto-generated method stub
				MainActivity.this.finish();
			}
		});
    	
    	builder.show();
    } // mostrar_DialogoAlerta();
    
    
    /*Metodo para mostrar dialogo confirerm*/
    private void mostrar_DialogoConfirmar() {
    	AlertDialog.Builder builder = new AlertDialog.Builder(this);
    	builder.setMessage("Desea salir");
    	builder.setCancelable(false);
    	builder.setPositiveButton("Si", new DialogInterface.OnClickListener() {
			
			@Override
			public void onClick(DialogInterface dialogo, int which) {
				// TODO Auto-generated method stub
				MainActivity.this.finish();
			}
		});
    	
    	builder.setNegativeButton("No", new DialogInterface.OnClickListener() {
			
			@Override
			public void onClick(DialogInterface dialogo, int which) {
				// TODO Auto-generated method stub
				dialogo.cancel();
			}
		});
    	
    	builder.show();
    	
    	
    } //mostrar_Dialogo();
    

    /*Metodo para mostrar dialogo seleccionar*/
    private void mostrar_DialogoSeleccionar(){
    	final String[] items =  {"Ingles","Español","Frances"};
    	AlertDialog.Builder builder = new AlertDialog.Builder(this);
    	builder.setTitle("Elija Idioma");
    	builder.setItems(items, new DialogInterface.OnClickListener() {
			
			@Override
			public void onClick(DialogInterface dialogo, int item) {
				// TODO Auto-generated method stub
				Log.i("Opcion elegida", items[item]);
			}
		});
    	
    	builder.show();
    }// mostrar_Dialogo();
}