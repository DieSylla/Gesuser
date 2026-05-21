<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<jsp:include page="/WEB-INF/includes/header.jsp">
  <jsp:param name="pageTitle" value="Error" />
</jsp:include>

  <p class="content-eyebrow">// system.error</p>
  <h1 class="content-headline">SOME<span class="hl-accent">THING</span><br>WENT WRONG</h1>

  <div class="msg-banner --error">
    <c:choose>
      <c:when test="${pageContext.errorData.statusCode == 404}">
        // 404 — The page or resource you requested does not exist.
      </c:when>
      <c:otherwise>
        // An unexpected error occurred. Please try again.
      </c:otherwise>
    </c:choose>
  </div>

  <a href="${pageContext.request.contextPath}/list" class="btn-cancel">
    ← return to user list
  </a>

<jsp:include page="/WEB-INF/includes/footer.jsp" />
