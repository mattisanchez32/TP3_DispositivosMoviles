package com.example.trabajopracticonro3.UI.listarProducto;

import static com.example.trabajopracticonro3.MainActivity.*;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.trabajopracticonro3.Model.ProductoModel;

import java.util.Comparator;
import java.util.List;

public class ListarViewModel extends ViewModel {
    private MutableLiveData<List<ProductoModel>> mutable;

    public ListarViewModel() {
        mutable = new MutableLiveData<>();
    }

    public LiveData<List<ProductoModel>> getMutable() {
        if (mutable == null) {
            mutable = new MutableLiveData<>();
        }
        return mutable;
    }

    public void cargarLista() {
        productos.sort(new Comparator<ProductoModel>() {
            @Override
            public int compare(ProductoModel o1, ProductoModel o2) {
                return o1.getDescripcion().compareTo(o2.getDescripcion());
            }
        });
        mutable.setValue(productos);
    }
}