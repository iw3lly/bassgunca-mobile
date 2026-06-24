package com.example.bassguncav1.adapter;

import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.bassguncav1.R;

public class FeedAdapter extends RecyclerView.Adapter<FeedAdapter.FeedViewHolder> {

    private Cursor cursor;

    public void setCursor(Cursor cursor) {
        this.cursor = cursor;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FeedViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_feed, parent, false);
        return new FeedViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FeedViewHolder holder, int position) {
        if (cursor.moveToPosition(position)) {
            holder.tvVulgo.setText(cursor.getString(cursor.getColumnIndexOrThrow("usuario_vulgo")));
            holder.tvTexto.setText(cursor.getString(cursor.getColumnIndexOrThrow("texto")));
            holder.tvData.setText(cursor.getString(cursor.getColumnIndexOrThrow("data_post")));
        }
    }

    @Override
    public int getItemCount() {
        return cursor != null ? cursor.getCount() : 0;
    }

    static class FeedViewHolder extends RecyclerView.ViewHolder {
        TextView tvVulgo, tvTexto, tvData;
        FeedViewHolder(View v) {
            super(v);
            tvVulgo = v.findViewById(R.id.tvFeedVulgo);
            tvTexto = v.findViewById(R.id.tvFeedTexto);
            tvData = v.findViewById(R.id.tvFeedData);
        }
    }
}
