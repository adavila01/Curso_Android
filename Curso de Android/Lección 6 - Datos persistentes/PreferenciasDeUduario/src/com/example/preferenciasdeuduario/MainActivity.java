package com.example.preferenciasdeuduario;

import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;

public class MainActivity extends Activity {

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);
		//String pp = getResources().getString(R.string.msgToast);
		final TextView edtNombre = (TextView)findViewById(R.id.edtNombre);
		final TextView edtEmail = (TextView)findViewById(R.id.edtEmail);
		final Button btnGrabar = (Button)findViewById(R.id.btnGrabar);
		final SharedPreferences pref = getSharedPreferences("MisPreferencias", Context.MODE_PRIVATE);
		edtNombre.setHint(pref.getString("nombre", getResources().getString(R.string.edtNombre)));
		edtEmail.setHint(pref.getString("email", getResources().getString(R.string.edtEmail)));
		
		btnGrabar.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				SharedPreferences.Editor editor = pref.edit();
				editor.putString("nombre", edtNombre.getText().toString());
				editor.putString("email", edtEmail.getText().toString());
				editor.commit();
				 Context context = getApplicationContext();
	             Toast toast = Toast.makeText(context, getResources().getString(R.string.msgToast), Toast.LENGTH_LONG);
	             toast.show();
				//Toast.makeText(this, getResources().getString(R.string.msgToast), Toast.LENGTH_LONG ).show();
				//Toast toast = toast.makeText(this, "text", LE)
				//Toast.class.Toast.makeText(this, getResources().getString(R.string.msgToast), Toast.LENGTH_LONG ).show();
				
			}
		});

		
	}


}
