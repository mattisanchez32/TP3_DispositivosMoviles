package com.example.trabajopracticonro3.UI.cargaProducto;

import static com.example.trabajopracticonro3.MainActivity.*;


import android.app.Application;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.trabajopracticonro3.Model.ProductoModel;
public class CargarViewModel extends AndroidViewModel {

    private MutableLiveData<ProductoModel> mutable;


    private final MutableLiveData<Boolean> limpiarCampos = new MutableLiveData<>();
    public LiveData<Boolean> getLimpiarCampos() { return limpiarCampos; }


    public CargarViewModel(@NonNull Application aplication) {
        super(aplication);
    }
    public LiveData getMutable(){
        if (mutable == null){
            mutable = new MutableLiveData<>();
        }
        return mutable;
    }
    public void cargarProducto(String nombre, String codigo, String descripcion, String precioCad){

        if (nombre.isEmpty() || codigo.isEmpty() || descripcion.isEmpty() || precioCad.isEmpty()) {
            Toast.makeText(getApplication(), "Los campos son obligatorios", Toast.LENGTH_LONG).show();
            return;
        }
        double precio;
        try {
            precio = Double.parseDouble(precioCad);
        } catch (NumberFormatException e) {
            Toast.makeText(getApplication(), "el precio debe ser un valor numérico", Toast.LENGTH_LONG).show();
            return;
        }

        ProductoModel p = new ProductoModel(nombre, codigo, descripcion, precio);

        if (productos.contains(p)){
            Toast.makeText(getApplication(), "El codigo se encuentra duplicado.", Toast.LENGTH_LONG).show();
            return;
        }
        productos.add(p);
        Toast.makeText(getApplication(), "Se cargó el producto correctamente.", Toast.LENGTH_LONG).show();


        limpiarCampos.setValue(true);
        limpiarCampos.setValue(false);
    }
}