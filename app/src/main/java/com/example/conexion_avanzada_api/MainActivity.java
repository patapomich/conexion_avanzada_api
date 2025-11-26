package com.example.conexion_avanzada_api;

import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpRetryException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    ArrayList<Producto> listaProductos = new ArrayList<>();
    String apiURL = "http://demoapi.somee.com/api/productos";
    EditText txtProducto, txtPrecio, txtUnidad, txtCategoria;
    Button btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
        StrictMode.setThreadPolicy(policy);
        setContentView(R.layout.activity_main);
        listView = findViewById(R.id.listViewProductos);
        cargarProductos();
        txtProducto = findViewById(R.id.txtProducto);
        txtPrecio = findViewById(R.id.txtPrecio);
        txtUnidad = findViewById(R.id.txtUnidad);
        txtCategoria = findViewById(R.id.txtCategoria);
        btnAgregar = findViewById(R.id.btnAgregar);
        //btnAgregar.setOnClickListener(new View.OnClickListener() {
         //   @Override
         //   public void onClick(View view) {
          //      agregarProducto();
           // }
        //});

    }

    private void cargarProductos() {

        try {
            URL url = new URL(apiURL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;
            while ((linea = reader.readLine()) != null){
                respuesta.append(linea);
            }
            JSONArray array = new JSONArray(respuesta.toString());
            for (int i = 0; i < array.length() ; i++){
                JSONObject obj = array.getJSONObject(i);
                Producto p = new Producto();
                p.setIdProductos(obj.optInt("idProducto",0));
                p.setProducto1(obj.optString("producto1","sin nombre"));
                p.setPrecio(obj.optDouble("precio",0.0));
                p.setUnidadMedida(obj.optString("unidadMedida","NO"));
                p.setCategoria(obj.optString("categoria","NO"));
                listaProductos.add(p);
            }
            ProductAdapter adapter = new ProductAdapter(this, listaProductos);
            listView.setAdapter(adapter);
        } catch (Exception e){
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }
}