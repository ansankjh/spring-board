package com.example.board.controller;

import com.example.board.service.BoardService;
import com.example.board.vo.Board;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping("/board")
public class BoardController {
    @Autowired
    BoardService boardService;

    // 게시글 삭제 액션
    @PostMapping("/delete")
    public String deleteBoard(@RequestParam(value="boardId") int boardId) {
        boardService.deleteBoard(boardId);
        return "redirect:/board/list";
    }

    // 게시글 수정 액션
    @PostMapping("/update")
    public String updateAction(@RequestParam(value="boardId") int boardId,
                               @RequestParam(value="title") String title,
                               @RequestParam(value="content") String content,
                               @RequestParam(value="writer") String writer) {

        log.info("게시글 수정 액션 boardId : " + boardId);
        log.info("게시글 수정 액션 title : " + title);
        log.info("게시글 수정 액션 content : " + content);
        log.info("게시글 수정 액션 writer : " + writer);

        boardService.updateBoard(boardId, title, content, writer);

        return "redirect:/board/detail?boardId=" + boardId;
    }

    // 게시글 수정 폼
    @GetMapping("/update")
    public String updateForm(@RequestParam(value="boardId") int boardId, Model model) {
        log.info("boardId : " + boardId);

        Board board = boardService.selectBoardDetail(boardId);

        model.addAttribute("board", board);

        return "boardUpdate";
    }

    // 게시글 작성 액션
    @PostMapping("/write")
    public String writeAction(@RequestParam(value="title") String title,
                              @RequestParam(value="content") String content,
                              @RequestParam(value="writer") String writer) {

        log.info("title : " + title);
        log.info("content : " + content);
        log.info("writer : " + writer);

        boardService.writeBoard(title, content, writer);

        return "redirect:/board/list";
    }

    // 게시글 작성 폼
    @GetMapping("/write")
    public String writeForm() {
        return "write";
    }

    // 게시글 상세보기
    @GetMapping("/detail")
    public String boardDetail(@RequestParam(value="boardId") int boardId, Model model) {
        Board board = boardService.selectBoardDetail(boardId);

        model.addAttribute("board", board);

        return "boardDetail";
    }

    // 메인화면
    @GetMapping("/list")
    public String board(@RequestParam(value="currentPage", defaultValue="1") int currentPage, Model model) {
        Map<String, Object> result = boardService.selectBoardList(currentPage);

        model.addAttribute("boardList", result.get("list"));
        model.addAttribute("totalPages", result.get("totalPages"));
        model.addAttribute("currentPage", currentPage);

        return "board";
    }
}
