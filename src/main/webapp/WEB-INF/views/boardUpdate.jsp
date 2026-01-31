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
        $(document).ready(function() {
            $("#updateBtn").click(function() {
                if(confirm("수정하시겠습니까?")) {
                    $("#updateForm").submit();
                } else {
                    return false;
                }
            })
        })

    </script>
</head>
    <body>
        <h1>게시글 수정</h1>
        <form id="updateForm" action="/board/update" method="post">
            <input type="hidden" name="boardId" value="${board.boardId}">
            <table>
                <tr>
                    <td>제목</td>
                    <td>
                        <input type="text" id="title" name="title" value="${board.title}">
                    </td>
                </tr>
                <tr>
                    <td>내용</td>
                    <td>
                        <textarea cols="80" rows="3" id="content" name="content">${board.content}</textarea>
                    </td>
                </tr>
                <tr>
                    <td>작성자</td>
                    <td>
                        <input type="text" id="writer" name="writer" value="${board.writer}">
                    </td>
                </tr>
            </table>
            <button type="button" id="updateBtn">수정</button>
            <a href="/board/detail?boardId=${board.boardId}">취소</a>
        </form>
    </body>
</html>