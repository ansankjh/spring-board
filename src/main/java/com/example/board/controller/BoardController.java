package com.example.board.controller;

import com.example.board.service.BoardService;
import com.example.board.vo.Board;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/board")
public class BoardController {
    @Autowired
    BoardService boardService;

    // 메인화면
    @GetMapping("/list")
    public String board(@RequestParam(value="page", defaultValue="1") int page, Model model) {
        List<Board> list = boardService.selectBoardList();

        model.addAttribute("boardList", list);
        model.addAttribute("currentPage", page);

        return "board";
    }
}
