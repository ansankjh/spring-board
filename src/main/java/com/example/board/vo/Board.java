package com.example.board.vo;

import lombok.Data;

import java.util.Date;

@Data
public class Board {
    private Long boardId;      // BOARD_ID (NUMBER)
    private String title;      // TITLE (VARCHAR2)
    private String content;    // CONTENT (CLOB)
    private String writer;     // WRITER (VARCHAR2)
    private Integer viewCnt;   // VIEW_CNT (NUMBER)
    private Date createdAt;    // CREATED_AT (DATE)
    private Date updatedAt;    // UPDATED_AT (DATE)
}
