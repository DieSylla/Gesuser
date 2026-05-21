<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<jsp:include page="/WEB-INF/includes/header.jsp">
  <jsp:param name="pageTitle"  value="Edit User" />
  <jsp:param name="activePage" value="update"    />
</jsp:include>

  <p class="content-eyebrow">// user.update</p>
  <h1 class="content-headline">EDIT&nbsp;<span class="hl-electric">RECORD</span></h1>

  <c:choose>
    <c:when test="${not empty user}">

      <div class="form-layout">

        <!-- ── QUESTIONNAIRE FORM ── -->
        <div class="form-main">

          <%-- Inline validation / duplicate-email error from UpdateUser servlet --%>
          <c:if test="${not empty error}">
            <div class="msg-banner --error">
              <span class="banner-icon">✕</span>${error}
            </div>
          </c:if>

          <form class="form-quest"
                action="${pageContext.request.contextPath}/update"
                method="post"
                autocomplete="off">

            <input type="hidden" name="id" value="${user.id}">

            <div class="quest-field">
              <div class="qf-num">01</div>
              <div class="qf-body">
                <label class="qf-label" for="name">
                  Full Name <span class="qf-req">*</span>
                </label>
                <input class="qf-input" type="text" id="name" name="name"
                       value="${user.name}" required autofocus>
              </div>
            </div>

            <div class="quest-field">
              <div class="qf-num">02</div>
              <div class="qf-body">
                <label class="qf-label" for="email">
                  Email Address <span class="qf-req">*</span>
                </label>
                <input class="qf-input" type="email" id="email" name="email"
                       value="${user.email}" required>
              </div>
            </div>

            <div class="quest-field">
              <div class="qf-num">03</div>
              <div class="qf-body">
                <label class="qf-label" for="password">
                  Password <span class="qf-req">*</span>
                </label>
                <input class="qf-input" type="password" id="password" name="password"
                       value="${user.password}" required>
              </div>
            </div>

            <div class="form-actions">
              <button type="submit" class="btn-submit">
                <span>⊘ &nbsp;Save Changes</span>
                <span class="btn-arrow">→</span>
              </button>
              <a href="${pageContext.request.contextPath}/list" class="btn-cancel">
                ← discard &amp; return to list
              </a>
            </div>

          </form>
        </div>

        <!-- ── DECORATIVE ASIDE ── -->
        <aside class="form-aside" aria-hidden="true">
          <span class="aside-op">UPDATE</span>
          <div class="aside-meta">
            RECORD_ID   // ${user.id}<br>
            OPERATION   // PATCH<br>
            TARGET      // REGISTRY<br>
            STATUS      // PENDING
          </div>
        </aside>

      </div><!-- /.form-layout -->

    </c:when>
    <c:otherwise>
      <div class="msg-banner --error"><span class="banner-icon">✕</span>Record not found — the ID is invalid or was already deleted.</div>
      <a href="${pageContext.request.contextPath}/list" class="btn-cancel">← back to list</a>
    </c:otherwise>
  </c:choose>

<jsp:include page="/WEB-INF/includes/footer.jsp" />
