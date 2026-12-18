package com.example.instantinfo;

public class CommentModel {
  private String timestamp;
  private String comment;

  public CommentModel(String comment, String timestamp) {
    this.comment = comment;
    this.timestamp = timestamp;
  }

  public String getComment() {
    return this.comment;
  }

  public String getTimestamp() {
    return this.timestamp;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public void setTimestamp(String timestamp) {
    this.timestamp = timestamp;
  }
}
