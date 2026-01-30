<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>게시판</title>

    <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
</head>
    <body>
        <h1>게시판</h1>
        <table border>
            <tr>
                <th>번호</th>
                <th>제목</th>
                <th>작성자</th>
                <th>조회수</th>
                <th>작성일자</th>
            </tr>
            <c:forEach var="board" items="${boardList}">
                <tr>
                    <td>${board.boardId}</td>
                    <td>${board.title}</td>
                    <td>${board.writer}</td>
                    <td>${board.viewCnt}</td>
                    <td>${board.createdAt}</td>
                </tr>
            </c:forEach>
        </table>
        <div>
            <%-- 이전버튼(현재페이지가 1보다 클때만 노출) --%>
            <c:if test="${currentPage > 1}">
                <a href="/board/list">[이전]</a>
            </c:if>

            <%-- 다음버튼(현재페이지가 마지막 페이지보다 클때만 노출)
            <c:if test="${currentPage < totalPages}">
                <a href="/board/list">[다음]</a>
            </c:if>
             --%>
        </div>
    </body>
</html>