package com.example.board.service;

import com.example.board.mapper.BoardMapper;
import com.example.board.vo.Board;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@Transactional
public class BoardServiceImpl implements BoardService {
    private final BoardMapper boardMapper;

    public BoardServiceImpl(BoardMapper boardMapper) {
        this.boardMapper = boardMapper;
    }

    // 게시글 삭제하기
    @Override
    public void deleteBoard(int boardId) {
        boardMapper.deleteBoard(boardId);
    }

    // 게시글 수정하기
    @Override
    public void updateBoard(int boardId, String title, String content, String writer) {
        boardMapper.updateBoard(boardId, title, content, writer);
    }

    // 게시글 작성하기
    @Override
    public void writeBoard(String title, String content, String writer) {
        boardMapper.writeBoard(title, content, writer);
    }

    // 게시글 상세보기
    @Override
    public Board selectBoardDetail(int boardId) {
        return boardMapper.selectBoardDetail(boardId);
    }

    // 게시판 목록 데이터 가져오기
    @Override
    public Map<String, Object> selectBoardList(int currentPage) {
        // 1. 한 페이지에 보여줄 게시글 수
        int pageSize = 5;

        // startRow 계산 : (현재페이지 - 1) * 페이지당 개수 + 1
        // 예 : 1페이지 -> (1-1) * 10 + 1 = 1
        // 예 : 2페이지 -> (2-1) * 10 + 1 = 11
        int startRow = (currentPage - 1) * pageSize + 1;

        // endRow 계산 : 현재페이지 * 페이지당 개수
        // 예 : 1페이지 -> 1 * 10 = 10
        // 예 : 2페이지 -> 2 * 10 = 20
        int endRow = currentPage * pageSize;

        List<Board> list = boardMapper.selectBoardList(startRow, endRow);
        int count = boardMapper.selectBoardCount();
        int totalPages = (int) Math.ceil((double) count / pageSize);

        Map<String, Object> map = new HashMap<>();
        map.put("list", list);
        map.put("totalPages", totalPages);

        return map;
    }
}
