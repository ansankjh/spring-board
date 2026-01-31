package com.example.board.mapper;

import com.example.board.vo.Board;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BoardMapper {
    // 게시글 삭제하기
    void deleteBoard(@Param("boardId") int boardId);

    // 게시글 수정하기
    void updateBoard(@Param("boardId") int boardId, @Param("title") String title, @Param("content") String content, @Param("writer") String writer);

    // 게시글 작성하기
    void writeBoard(@Param("title") String title, @Param("content") String content, @Param("writer") String writer);

    // 게시글 상세보기
    Board selectBoardDetail(@Param("boardId") int boardId);

    // 게시판 목록 불러오기
    List<Board> selectBoardList(@Param("startRow") int startRow, @Param("endRow") int endRow);

    // 게시글 총 개수
    int selectBoardCount();
}