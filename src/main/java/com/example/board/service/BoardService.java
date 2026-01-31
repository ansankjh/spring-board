package com.example.board.service;

import com.example.board.vo.Board;

import java.util.List;
import java.util.Map;

public interface BoardService {
    // 게시글 삭제하기
    void deleteBoard(int boardId);

    // 게시글 수정하기
    void updateBoard(int boardId, String title, String content, String writer);

    // 게시글 작성하기
    void writeBoard(String title, String content, String writer);

    // 게시글 상세보기
    Board selectBoardDetail(int boardId);

    // 게시판 목록 데이터 가져오기
    Map<String, Object> selectBoardList(int currentPage);
}
