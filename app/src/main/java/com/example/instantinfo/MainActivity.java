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
    Instant i8 = new Instant(root + "img08.jpg", "Dec 16,2026 08:45PM");
    allList.add(i8);
    Instant i7 = new Instant(root + "img07.jpg", "Dec 16,2026 02:45PM");
    allList.add(i7);
    Instant i6 = new Instant(root + "img06.jpg", "Dec 16,2026 11:00AM");
    allList.add(i6);
    Instant i5 = new Instant(root + "img05.jpg", "Dec 15,2026");
    allList.add(i5);
    Instant i4 = new Instant(root + "img04.jpg", "Dec 15,2026 7PM");
    allList.add(i4);
    Instant i3 = new Instant(root + "img03.jpg", "Dec 14,2026 7PM");
    allList.add(i3);
    Instant i2 = new Instant(root + "img02.jpg", "Dec 14,2026");
    allList.add(i2);
    Instant i0 = new Instant(root + "img00.jpg", "Dec 13,2026");
    allList.add(i0);
  }
}
