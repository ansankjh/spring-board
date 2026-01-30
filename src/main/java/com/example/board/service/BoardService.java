package com.example.board.service;

import com.example.board.vo.Board;

import java.util.List;

public interface BoardService {
    // 게시판 목록 데이터 가져오기
    List<Board> selectBoardList();
}
