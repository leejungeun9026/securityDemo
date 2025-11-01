package com.jungeun.securitydemo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BoardDTO {
  private Long bno;
  private String title;
  private String content;
  private String username;
  private int readCount;
  private LocalDateTime regDate;
}
