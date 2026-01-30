package com.example.board.mapper;

import com.example.board.vo.Board;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BoardMapper {
    // 게시판 목록 불러오기
    List<Board> selectBoardList();
}