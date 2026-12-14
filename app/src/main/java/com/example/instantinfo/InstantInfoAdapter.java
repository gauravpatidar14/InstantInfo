package com.example.instantinfo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.instantinfo.InstantInfoAdapter.InstantInfoViewHolder;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

public class InstantInfoAdapter
    extends RecyclerView.Adapter<InstantInfoAdapter.InstantInfoViewHolder> {
  Context context;
  List<Instant> list;

  public InstantInfoAdapter(Context context, List<Instant> list) {
    this.context = context;
    this.list = list;
  }

  static class InstantInfoViewHolder extends RecyclerView.ViewHolder {
    ImageView iv;
    TextView tv;

    public InstantInfoViewHolder(View v) {
      super(v);
      iv = v.findViewById(R.id.iv);
      tv = v.findViewById(R.id.tv);
    }
  }

  @Override
  public InstantInfoViewHolder onCreateViewHolder(ViewGroup parent, int p1) {
    View v = LayoutInflater.from(context).inflate(R.layout.layout_instant, parent, false);
    return new InstantInfoViewHolder(v);
  }

  @Override
  public void onBindViewHolder(InstantInfoViewHolder holder, int position) {
    String filePath = list.get(position).getImagePath();
    Bitmap bitmap = fileToBitmap(new File(filePath));
    holder.iv.setImageBitmap(bitmap);
    holder.tv.setText(list.get(position).getImageName());
  }

  @Override
  public int getItemCount() {
    return list.size();
  }

  public Bitmap fileToBitmap(File file) {
    Bitmap bitmap = null;
    try (FileInputStream fis = new FileInputStream(file)) {
      bitmap = BitmapFactory.decodeStream(fis);
    } catch (IOException e) {
      e.printStackTrace();
    }
    return bitmap;
  }
}
