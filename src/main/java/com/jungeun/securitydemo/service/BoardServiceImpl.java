package com.jungeun.securitydemo.service;

import com.jungeun.securitydemo.domain.Board;
import com.jungeun.securitydemo.domain.User;
import com.jungeun.securitydemo.dto.BoardDTO;
import com.jungeun.securitydemo.repository.BoardRepository;
import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@Log4j2
public class BoardServiceImpl implements BoardService {
  @Autowired
  private BoardRepository boardRepository;

  @Override
  public void insert(BoardDTO boardDTO, User user) {
    Board board = dtoToEntity(boardDTO);
    board.setUser(user);
    boardRepository.save(board);
  }

  @Override
  public List<BoardDTO> getBoardList() {
    List<Board> boards = boardRepository.findAll();
    List<BoardDTO> boardList = new ArrayList<>();
    for (Board board : boards) {
      boardList.add(entityToDto(board));
    }
    return boardList;
  }

  @Override
  public BoardDTO getBoardById(Long bno) {
    Board board = boardRepository.findById(bno).orElse(null);
    board.updateReadCount();
    boardRepository.save(board);
    return entityToDto(board);
  }

  @Override
  public void deleteBoardById(Long bno) {
    boardRepository.deleteById(bno);
  }

  @Override
  public void updateBoard(BoardDTO boardDTO) {
    Board board = dtoToEntity(boardDTO);
    board.change(boardDTO.getTitle(), boardDTO.getContent());
    boardRepository.save(board);
  }
}
