package com.example.springboot3_1_5.entity;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class History {
  
  private int seq;
  private int yourAnswer;
  private String result;

}
