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
            $("#writeBtn").click(function() {
                if(confirm("작성을 완료하시겠습니까?")) {
                    $("#writeForm").submit();
                }
            })
        })

    </script>
</head>
    <body>
        <h1>게시글 작성</h1>
        <form id="writeForm" action="/board/write" method="post">
            <table>
                <tr>
                    <td>제목</td>
                    <td>
                        <input type="text" id="title" name="title">
                    </td>
                </tr>
                <tr>
                    <td>내용</td>
                    <td>
                        <textarea cols="80" rows="3" id="content" name="content"></textarea>
                    </td>
                </tr>
                <tr>
                    <td>작성자</td>
                    <td>
                        <input type="text" id="writer" name="writer">
                    </td>
                </tr>
            </table>
            <div>
                <button type="button" id="writeBtn">작성</button>
                <a href="/board/list">취소</a>
            </div>
        </form>
    </body>
</html>