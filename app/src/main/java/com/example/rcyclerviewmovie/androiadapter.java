package com.example.rcyclerviewmovie;


    import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

    public class androiadapter extends ArrayAdapter<androiv> {

        public androiadapter(Context context, List<androiv> versions) {
            super(context, 0, versions);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {

            if (convertView == null) {
                convertView = LayoutInflater.from(getContext())
                        .inflate(R.layout.row2, parent, false);
            }

            androiv item = getItem(position);

            ImageView img = convertView.findViewById(R.id.imgAndroid);
            TextView txtName = convertView.findViewById(R.id.txtName);
            TextView txtVersion = convertView.findViewById(R.id.txtVersion);
            TextView txtid = convertView.findViewById(R.id.txtid);

            img.setImageResource(item.image);
            txtName.setText(item.name);
            txtVersion.setText(item.version);
             txtid.setText(item.id);
            return convertView;
        }
    }


