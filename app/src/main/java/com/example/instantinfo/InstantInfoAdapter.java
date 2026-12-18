package com.example.instantinfo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.example.instantinfo.InstantInfoAdapter.InstantInfoViewHolder;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class InstantInfoAdapter
    extends RecyclerView.Adapter<InstantInfoAdapter.InstantInfoViewHolder> {
  static Context context;
  static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MMM dd,yyyy hh:mm a");
  static List<Instant> list;
  String filePath = Environment.getExternalStorageDirectory().toString()
      + "/Plan_Data/comment2.json";
  public static ArrayList<HashMap<Integer, ArrayList<CommentModel>>> commentsMapList;
  String jsonString;
  static Gson gson;
  static Type listType;

  public InstantInfoAdapter(Context context, List<Instant> list) {
    this.context = context;
    this.list = list;
    commentsMapList = new ArrayList<>();
    jsonString = readLocalStorageJsonFile(new File(filePath));
    gson = new Gson();
    listType = new TypeToken<ArrayList<HashMap<Integer, ArrayList<CommentModel>>>>() {
    }.getType();
    if (jsonString != null) {
      commentsMapList = gson.fromJson(jsonString, listType);
      syncCommentDataFromStorage();
    }
  }

  public void syncCommentDataFromStorage() {
    for (int t = 0; t < commentsMapList.size(); t++) {
      for (Map.Entry<Integer, ArrayList<CommentModel>> entry : commentsMapList.get(t).entrySet()) {

        for (Instant I : list) {
          if (Objects.equals(I.getId(), Integer.parseInt(String.valueOf(entry.getKey())))) {
            I.setCommentNewList(entry.getValue());
            Toast.makeText(context, "ID Match :" + I.getId()+" size is :"+I.getCommentList().size(), Toast.LENGTH_SHORT).show();
            break;
          }
        }
      }

    }
  }

  static class InstantInfoViewHolder extends RecyclerView.ViewHolder {
    ImageView iv, iv_comments, ib_send_comment;
    TextView tv, tv_comments_list;
    EditText et_comment;
    RelativeLayout lay_comment;

    public InstantInfoViewHolder(View v) {
      super(v);
      iv = v.findViewById(R.id.iv);
      tv = v.findViewById(R.id.tv);
      iv_comments = v.findViewById(R.id.iv_comments);
      et_comment = v.findViewById(R.id.et_comment);
      tv_comments_list = v.findViewById(R.id.tv_comments_list);
      lay_comment = v.findViewById(R.id.lay_comment);
      ib_send_comment = v.findViewById(R.id.ib_send_comment);
      iv_comments.setOnClickListener(view -> {
               int pos = getAdapterPosition();
                       if(list.get(pos).getCommentList()!=null&&list.get(pos).getCommentList().size()>0){
                        String allComments=fetchCommentFromList(pos);
                         tv_comments_list.setText(allComments);
                         tv_comments_list.setVisibility(View.VISIBLE);
                       }
        iv_comments.setVisibility(View.INVISIBLE);

        if (pos != RecyclerView.NO_POSITION) {
          lay_comment.setVisibility(View.VISIBLE);
          ib_send_comment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              final String comm = et_comment.getText().toString();
              String timestamp = LocalDateTime.now().format(dtf);
              CommentModel cm = new CommentModel(comm, timestamp);
              tv_comments_list.append(comm);
              lay_comment.setVisibility(View.GONE);
              et_comment.setText("");
              tv_comments_list.setVisibility(View.VISIBLE);
              iv_comments.setVisibility(View.VISIBLE);

              if (list.get(pos).getCommentList() != null
                  && list.get(pos).getCommentList().size() >= 0) {
                if (commentsMapList != null && commentsMapList.size() >= 0) {
                  addToCommentMapList(cm, list.get(pos).getId(),pos);
                  saveCommentListToStorage();
                  String allComment = fetchCommentFromList(pos);
                  tv_comments_list.setText(allComment);
                }
              }
            }

          });
        }
      });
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

  public static String fetchCommentFromList(int pos) {
    StringBuilder sb = new StringBuilder();
    ArrayList<CommentModel> cl = list.get(pos).getCommentList();
    for (CommentModel cm : cl) {
      sb.append(cm.getComment() + " • " + cm.getTimestamp() + "\n");
    }
    return sb.toString();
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

  public static void addToCommentMapList(CommentModel cm, int id, int pos) {
    if (isAlreadyExists(id)) {
      int index = getIndexOfAlreadyExists(id);
      if (index != -1) {
        HashMap<Integer, ArrayList<CommentModel>> map = commentsMapList.get(index);
        list.get(pos).addComment(cm);
        Toast.makeText(context,"size"+list.get(pos).getCommentList().size(),Toast.LENGTH_SHORT).show();
      }
    } else {
      HashMap<Integer, ArrayList<CommentModel>> map = new HashMap<>();
      list.get(pos).addComment(cm);
      Toast.makeText(context, "size" + list.get(pos).getCommentList().size(), Toast.LENGTH_SHORT)
          .show();
      map.put(id, list.get(pos).getCommentList());
      commentsMapList.add(map);
    }
  }

  public static boolean isAlreadyExists(int id) {
    for (int t = 0; t < commentsMapList.size(); t++) {
      for (Map.Entry<Integer, ArrayList<CommentModel>> entry : commentsMapList.get(t).entrySet()) {
        if (Objects.equals(Integer.parseInt(String.valueOf(entry.getKey())), id))
          return true;
      }
    }
    return false;
  }

  public static int getIndexOfAlreadyExists(int id) {
    for (int t = 0; t < commentsMapList.size(); t++) {
      for (Map.Entry<Integer, ArrayList<CommentModel>> entry : commentsMapList.get(t).entrySet()) {
        if (Objects.equals(Integer.parseInt(String.valueOf(entry.getKey())), id))
          return t;
      }
    }
    return -1;
  }

  public static void saveCommentListToStorage() {

    File file = new File(Environment.getExternalStorageDirectory() + "/Plan_Data/comment2.json");
    if (!file.exists()) {
      try {
        file.createNewFile();
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        gson.toJson(commentsMapList, writer);
        writer.flush();
        writer.close();
        Toast.makeText(context, "comment2 created", Toast.LENGTH_SHORT).show();
      } catch (IOException e) {
        Toast.makeText(context, e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
      }
    } else {
      try {
        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        gson.toJson(commentsMapList, writer);
        writer.flush();
        writer.close();
        Toast.makeText(context, "comment2 updated", Toast.LENGTH_SHORT).show();
      } catch (IOException e) {
        Toast.makeText(context, e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
      }
    }
  }

  public static String readLocalStorageJsonFile(File f) {
    if (f.exists()) {
      try {
        BufferedReader reader = new BufferedReader(new FileReader(f));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
          sb.append(line + "\n");
        }
        reader.close();
        String jsonString = sb.toString();
        return jsonString;
      } catch (Exception e) {
        Toast.makeText(context, e.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
      }
    }
    return null;
  }
}
