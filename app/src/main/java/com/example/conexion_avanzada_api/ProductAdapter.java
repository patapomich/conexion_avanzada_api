package com.example.conexion_avanzada_api;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ProductAdapter extends ArrayAdapter<Producto> {
    public ProductAdapter(Context context, List<Producto> productos){
        super(context,0,productos);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null){
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_producto, parent, false);
        }

        Producto p = getItem(position);

        TextView txtProducto = convertView.findViewById(R.id.txtProducto);
        TextView txtPrecio = convertView.findViewById(R.id.txtPrecio);

        txtProducto.setText(p.getProducto1());
        txtPrecio.setText("precio: "+ p.getPrecio()+ " Bs");

        return convertView;
    }
}
