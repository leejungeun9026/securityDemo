package com.jungeun.securitydemo.controller;

import com.jungeun.securitydemo.config.auth.PrincipalDetails;
import com.jungeun.securitydemo.dto.BoardDTO;
import com.jungeun.securitydemo.service.BoardService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Log4j2
@RequestMapping("/board")
public class BoardController {
  @Autowired
  private BoardService boardService;

  @GetMapping("/register")
  public void registerGet(){
  }

  @PostMapping("/register")
  public String registerPost(BoardDTO boardDTO, @AuthenticationPrincipal PrincipalDetails principalDetails){
    log.info(principalDetails);
    boardService.insert(boardDTO, principalDetails.getUser());
    return "redirect:/board/list";
  }

  @GetMapping("/list")
  public void list(Model model){
    model.addAttribute("boardList", boardService.getBoardList());
  }

  @GetMapping({"/read","/modify"})
  public void readBoard(@RequestParam("bno") Long bno, Model model){
    model.addAttribute("boardDTO", boardService.getBoardById(bno));
  }

  @GetMapping("/modify")
  public String updateBoard(BoardDTO boardDTO){
    boardService.updateBoard(boardDTO);
    return "redirect:/board/read?bno=" + boardDTO.getBno();
  }

  @GetMapping("/remove")
  public String deleteBoard(@RequestParam("bno") Long bno){
    boardService.deleteBoardById(bno);
    return "redirect:/board/list";
  }
}
