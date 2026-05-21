<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<jsp:include page="/WEB-INF/includes/header.jsp">
  <jsp:param name="pageTitle"  value="Registry" />
  <jsp:param name="activePage" value="list"     />
</jsp:include>

  <p class="content-eyebrow">// user.registry</p>
  <h1 class="content-headline">ALL&nbsp;<span class="hl-accent">USERS</span></h1>

  <%-- Flash messages transferred from session by ListUser servlet --%>
  <c:if test="${not empty success}">
    <div class="msg-banner --success">
      <span class="banner-icon">✓</span>${success}
    </div>
  </c:if>
  <c:if test="${not empty error}">
    <div class="msg-banner --error">
      <span class="banner-icon">✕</span>${error}
    </div>
  </c:if>

  <div class="user-grid">

    <!-- column label bar -->
    <div class="grid-col-labels">
      <span class="gcl gcl-name">Name</span>
      <span class="gcl gcl-email">Email</span>
      <span class="gcl gcl-pass">Password</span>
      <span class="gcl gcl-act">Actions</span>
    </div>

    <c:choose>
      <c:when test="${not empty users}">
        <c:forEach var="user" items="${users}" varStatus="loop">
          <div class="user-row" data-index="${loop.index}">

            <!-- gutter: big ID + ghost number -->
            <div class="row-gutter" data-id="${user.id}">
              <span class="gutter-id">${user.id < 10 ? '0' : ''}${user.id}</span>
            </div>

            <!-- body: name + email + password -->
            <div class="row-body">
              <span class="body-name">${user.name}</span>
              <span class="body-email">${user.email}</span>
              <span class="body-pass">&#8226;&#8226;&#8226;&#8226;&#8226;&#8226;&#8226;&#8226;</span>
            </div>

            <!-- actions -->
            <div class="row-ctrl">
              <a href="${pageContext.request.contextPath}/update?id=${user.id}"
                 class="ctrl-btn --edit">edit</a>
              <a href="${pageContext.request.contextPath}/delete?id=${user.id}"
                 class="ctrl-btn --kill"
                 onclick="return confirm('DELETE ${user.name}? This cannot be undone.')">del</a>
            </div>

          </div>
        </c:forEach>
      </c:when>

      <c:otherwise>
        <div class="empty-state">
          <span class="empty-icon">◻</span>
          <span class="empty-label">
            Registry empty —
            <a href="${pageContext.request.contextPath}/add">create first user</a>
          </span>
        </div>
      </c:otherwise>
    </c:choose>

  </div><!-- /.user-grid -->

  <!-- staggered reveal + row index labels -->
  <script>
    document.querySelectorAll('.user-row').forEach(function(row, i) {
      row.style.animationDelay = (i * 0.06) + 's';
    });
  </script>

<jsp:include page="/WEB-INF/includes/footer.jsp" />
