<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>게시판</title>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
    <script>
        $(document).ready(function(){
            $("#delBtn").click(function() {
                if(confirm("정말 삭제하시겠습니까?")) {
                    $("#deleteForm").submit();
                } else {
                    return false;
                }
            });
        });
    </script>
</head>
    <body>
        <h1>${board.title}</h1>
        <div>작성자 : ${board.writer}</div>
        <div>작성일 : <fmt:formatDate value="${board.createdAt}" pattern="yyyy-MM-dd HH:mm:ss E요일" /></div>
        <div>수정일 : <fmt:formatDate value="${board.updatedAt}" pattern="yyyy-MM-dd HH:mm:ss E요일" /></div>
        <div>조회수 : ${board.viewCnt}</div>
        <textarea readonly>${board.content}</textarea>
        <div>
            <a href="/board/list">뒤로</a>
            <a href="/board/update?boardId=${board.boardId}">글수정</a>
            <form id="deleteForm" action="/board/delete" method="post">
                <input type="hidden" name="boardId" value="${board.boardId}">
                <button type="button" id="delBtn">글삭제</button>
            </form>
        </div>
    </body>
</html>