package com.example.rekomendasimakanan.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.rekomendasimakanan.R;
import com.example.rekomendasimakanan.model.Makanan;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class MakananAdapter extends BaseAdapter {

    private Context context;
    private List<Makanan> data;

    public MakananAdapter(Context context, List<Makanan> data) {
        this.context = context;
        this.data = data;
    }

    @Override
    public int getCount() {
        return data.size();
    }

    @Override
    public Object getItem(int position) {
        return data.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) {
            view = LayoutInflater.from(context)
                    .inflate(R.layout.item_makanan, parent, false);
        }

        TextView tvNama = view.findViewById(R.id.tvNamaMakanan);
        TextView tvHarga = view.findViewById(R.id.tvHargaMakanan);
        TextView tvDeskripsi = view.findViewById(R.id.tvDeskripsiMakanan);

        Makanan m = data.get(position);
        tvNama.setText(m.getNama());

        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        tvHarga.setText(nf.format(m.getHarga()));

        tvDeskripsi.setText(m.getDeskripsi());

        return view;
    }
}
