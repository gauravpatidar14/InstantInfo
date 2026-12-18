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
  List<Instant> allList, sublist;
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
    sublist = getByCategory("apps");
    adapter = new InstantInfoAdapter(this, sublist);
    recyclerView.setAdapter(adapter);
  }

  public void prepareAllList() {
    String root = Environment.getExternalStorageDirectory() + "/instant_info_images/";
    Instant i11 = new Instant(11, root + "img11.jpg", "Dec 17,2026 07:00PM", "apps");
    allList.add(i11);
    Instant i10 = new Instant(10, root + "img10.jpg", "Dec 17,2026 08:20PM", "routine");
    allList.add(i10);
    Instant i9 = new Instant(9, root + "img09.jpg", "Dec 17,2026 08:10PM", "apps");
    allList.add(i9);
    Instant i8 = new Instant(8, root + "img08.jpg", "Dec 16,2026 08:45PM", "apps");
    allList.add(i8);
    Instant i7 = new Instant(7, root + "img07.jpg", "Dec 16,2026 02:45PM", "apps");
    allList.add(i7);
    Instant i6 = new Instant(6, root + "img06.jpg", "Dec 16,2026 11:00AM", "apps");
    allList.add(i6);
    Instant i5 = new Instant(5, root + "img05.jpg", "Dec 15,2026", "routine");
    allList.add(i5);
    Instant i4 = new Instant(4, root + "img04.jpg", "Dec 15,2026 7PM", "apps");
    allList.add(i4);
    Instant i3 = new Instant(3, root + "img03.jpg", "Dec 14,2026 7PM", "apps");
    allList.add(i3);
    Instant i2 = new Instant(2, root + "img02.jpg", "Dec 14,2026", "apps");
    allList.add(i2);
    Instant i0 = new Instant(0, root + "img00.jpg", "Dec 13,2026", "apps");
    allList.add(i0);
  }

  public List<Instant> getByCategory(String category) {
    List<Instant> subList = new ArrayList<>();
    for (Instant I : allList) {
      if (I.getCategory().equalsIgnoreCase(category)) {
        subList.add(I);
      }
    }
    return subList;
  }
}
