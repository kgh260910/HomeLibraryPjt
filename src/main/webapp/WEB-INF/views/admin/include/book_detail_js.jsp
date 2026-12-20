<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<script>

	function deleteBook(b_no) {
		console.log('deleteBook()');
		
		// confirm() : 사용자에게 확인 및 취소 버튼이 있는 팝업창을 보여주는 함수입니다.
		let result = confirm('도서를 정말 삭제 하시겠습니까?');
		
		// 사용자가 확인을 눌렀을 때만 아래 if문 조건을 충족합니다.
		if (result) {
		
		// location.href : 현재 브라우저의 URL 주소를 변경하는 속성입니다.
			location.href = '<c:url value="/book/admin/deleteBookConfirm?b_no="/>' + b_no;
		}
	}

</script>