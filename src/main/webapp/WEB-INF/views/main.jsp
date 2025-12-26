<%@ page language="java" contentType="text/html; charset=UTF-8"
 pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Title</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/css/bootstrap.min.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/3.4.1/js/bootstrap.min.js"></script>
</head>
<body>

<div class="container">
  <h2>회원의 목록입니다.</h2>
  <div class="panel panel-default">
    <div class="panel-heading">회원목록</div>
    <div class="panel-body">
            <table class="table table-bordered table-hover">
                <tr class="warning">
                    <td>번호</td>
                    <td>이름</td>
                    <td>나이</td>
                    <td>성별</td>
                    <td>전화번호</td>
                    <td>삭제</td>
                </tr>
                <!-- model안에 들어가 있는 회원의 정보 전체 출력 -->
                <c:forEach items="${list}" var="dto">
                    <tr>
                        <td>${dto.num}</td>
                        <td>${dto.name}</td>
                        <td>${dto.age}</td>
                        <td>${dto.gender}</td>
                        <td>${dto.phone}</td>
                        <td>
                            <a href="delete?num=${dto.num}">
                            <button class="btn btn-warning">삭제</button>
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
            <a href="insert">회원등록</a>
    </div>
    <div class="panel-footer">언어지능-박병관</div>
  </div>
</div>

<img src="/images/santa.png" width="300px">


</body>
</html>