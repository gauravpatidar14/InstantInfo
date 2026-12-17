package com.example.instantinfo;

public class Instant {
  private String fileImagePath;
  private String fileImageName;


public Instant(String imagePath,String imageName){
  this.fileImagePath=imagePath;
  this.fileImageName=imageName;
}

  public void setImagePath(String fileImagePath) {
    this.fileImagePath = fileImagePath;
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
}
