package com.example.board.service;

import com.example.board.mapper.BoardMapper;
import com.example.board.vo.Board;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@Transactional
public class BoardServiceImpl implements BoardService {
    private final BoardMapper boardMapper;

    public BoardServiceImpl(BoardMapper boardMapper) {
        this.boardMapper = boardMapper;
    }

    // 게시판 목록 데이터 가져오기
    @Override
    public List<Board> selectBoardList() {
        // 1. 한 페이지에 보여줄 게시글 수
        //int pageSize = 10;

        // startRow 계산 : (현재페이지 - 1) * 페이지당 개수 + 1
        // 예 : 1페이지 -> (1-1) * 10 + 1 = 1
        // 예 : 2페이지 -> (2-1) * 10 + 1 = 11
        //int startRow = (currentPage - 1) * pageSize + 1;

        // endRow 계산 : 현재페이지 * 페이지당 개수
        // 예 : 1페이지 -> 1 * 10 = 10
        // 예 : 2페이지 -> 2 * 10 = 20
        //int endRow = currentPage * pageSize;

        List<Board> list = boardMapper.selectBoardList();
        // 조회 성공 디버깅
        if(!list.isEmpty()) {
            log.info("조회 성공해list" + list);
        }
        return list;
    }
}
