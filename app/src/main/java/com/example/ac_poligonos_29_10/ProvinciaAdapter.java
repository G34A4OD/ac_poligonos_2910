package com.example.ac_poligonos_29_10;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ProvinciaAdapter extends ArrayAdapter<Provincia> {

    private final LayoutInflater inflater;
    private final int itemLayoutRes;
    private final int dropDownLayoutRes;

    public ProvinciaAdapter(@NonNull Context context,
                            int itemLayoutRes,
                            int dropDownLayoutRes,
                            @NonNull List<Provincia> objects) {
        super(context, itemLayoutRes, objects);
        this.inflater = LayoutInflater.from(context);
        this.itemLayoutRes = itemLayoutRes;
        this.dropDownLayoutRes = dropDownLayoutRes;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return bind(position, convertView, parent, itemLayoutRes);
    }

    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return bind(position, convertView, parent, dropDownLayoutRes);
    }

    private View bind(int position, @Nullable View convertView, @NonNull ViewGroup parent, int layout) {
        View row = convertView;
        if (row == null) {
            row = inflater.inflate(layout, parent, false);
        }

        TextView tvNombre = row.findViewById(R.id.tvNombre);
        TextView tvCapital = row.findViewById(R.id.tvCapital);

        Provincia p = getItem(position);
        if (p != null) {
            tvNombre.setText(p.getNombre());
            tvCapital.setText(p.getCapital());
        }
        return row;
    }
}
