package com.example.instantinfo;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Instant {
  private String fileImagePath;
  private String fileImageName;
  private String category;
  private int id;
  private ArrayList<CommentModel> commentList = new ArrayList<>();

  public Instant(int id, String imagePath, String imageName, String category) {
    this.id = id;
    this.fileImagePath = imagePath;
    this.fileImageName = imageName;
    this.category = category;
  }

  public void setImagePath(String fileImagePath) {
    this.fileImagePath = fileImagePath;
  }

  public void setCategory(String category) {
    this.category = category;
  }

  public void setImageName(String fileImageName) {
    this.fileImageName = fileImageName;
  }

  public String getImagePath() {
    return this.fileImagePath;

  }

  public String getImageName() {
    return this.fileImageName;
  }

  public String getCategory() {
    return this.category;
  }

  public int getId() {
    return this.id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public void addComment(CommentModel comment) {
   
    if (commentList != null)
      commentList.add(comment);
    else {
      commentList = new ArrayList<>();
      commentList.add(comment);
    }
  }

  public ArrayList<CommentModel> getCommentList() {
    return this.commentList;
  }

  public void setCommentNewList(ArrayList<CommentModel> newList) {
    this.commentList = newList;
  }
}
