package com.jungeun.securitydemo.service;

import com.jungeun.securitydemo.domain.Board;
import com.jungeun.securitydemo.domain.User;
import com.jungeun.securitydemo.dto.BoardDTO;

import java.util.List;

public interface BoardService {
  void insert(BoardDTO boardDTO, User user);
  List<BoardDTO> getBoardList();
  BoardDTO getBoardById(Long bno);
  void deleteBoardById(Long bno);
  void updateBoard(BoardDTO boardDTO);

  default Board dtoToEntity(BoardDTO boardDTO) {
    return Board.builder()
        .bno(boardDTO.getBno())
        .title(boardDTO.getTitle())
        .content(boardDTO.getContent())
        .build();
  }
  default BoardDTO entityToDto(Board board){
    return BoardDTO.builder()
        .bno(board.getBno())
        .title(board.getTitle())
        .content(board.getContent())
        .readCount(board.getReadCount())
        .regDate(board.getRegDate())
        .username(board.getUser().getUsername())
        .build();
  }
}
