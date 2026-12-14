package com.example.instantinfo;

import android.app.Activity;
import android.os.Bundle;
import android.os.Environment;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends Activity {
  RecyclerView recyclerView;
  List<Instant> allList;
  InstantInfoAdapter adapter;
  CardView cardView;

  @Override
  protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    setContentView(R.layout.activity_main);
    recyclerView = findViewById(R.id.recycler_view);
    recyclerView.setLayoutManager(new LinearLayoutManager(this));

    if (allList == null)
      allList = new ArrayList<Instant>();
    prepareAllList();
    adapter = new InstantInfoAdapter(this, allList);
    recyclerView.setAdapter(adapter);
  }

  public void prepareAllList() {
    String root = Environment.getExternalStorageDirectory() + "/instant_info_images/";
    
    Instant i3 = new Instant();
    i3.setImagePath(root + "img03.jpg");
    i3.setImageName("Dec 14,2026 7PM");
    allList.add(i3);
        Instant i2 = new Instant();
    i2.setImagePath(root + "img02.jpg");
    i2.setImageName("Dec 14,2026");
    allList.add(i2);
    Instant i0 = new Instant();
    i0.setImagePath(root + "img00.jpg");
    i0.setImageName("Dec 13,2026");
    allList.add(i0);
    Instant i1 = new Instant();
    i1.setImagePath(root + "img01.jpg");
    i1.setImageName("Dec 11,2026");
    allList.add(i1);
  }
}
