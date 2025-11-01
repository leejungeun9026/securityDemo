package com.jungeun.securitydemo.domain;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@ToString(exclude = "user")
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Board {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long bno;

  private String title;
  private String content;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name="uid")
  private User user;

  @ColumnDefault(value = "0")
  private int readCount;

  @CreationTimestamp
  @DateTimeFormat(pattern="yyyy-MM-dd'T'HH:mm:ss")
  private LocalDateTime regDate;

  public void change(String title, String content) {
    this.title = title;
    this.content = content;
  }

  public void updateReadCount(){
    this.readCount = this.readCount + 1;
  }
}
