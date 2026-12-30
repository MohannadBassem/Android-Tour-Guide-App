package com.example.tourguideappprototype4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class TheAdapterOfPlace extends ArrayAdapter<Place> {

    TheAdapterOfPlace(@NonNull Context context, @NonNull ArrayList<Place> places) {
        super(context, 0, places);
    }

    private static class ViewHolder {
        final TextView nameTextView;
        final TextView infoTextView;
        final ImageView imageView;

        ViewHolder(View view) {
            nameTextView = view.findViewById(R.id.PlaceName);
            infoTextView = view.findViewById(R.id.PlaceDescription);
            imageView = view.findViewById(R.id.PlacePhoto);
        }
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.theitems, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Place currentPlace = getItem(position);
        if (currentPlace == null) {
            return convertView;
        }

        holder.nameTextView.setText(currentPlace.getPlaceName());
        holder.infoTextView.setText(currentPlace.getPlaceInfo());

        if (currentPlace.hasImage()) {
            holder.imageView.setImageResource(currentPlace.getPlaceImage());
            holder.imageView.setVisibility(View.VISIBLE);
        } else {
            holder.imageView.setVisibility(View.GONE);
        }

        return convertView;
    }
}
