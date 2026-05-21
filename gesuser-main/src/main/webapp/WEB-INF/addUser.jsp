<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<jsp:include page="/WEB-INF/includes/header.jsp">
  <jsp:param name="pageTitle"  value="Create User" />
  <jsp:param name="activePage" value="add"         />
</jsp:include>

  <p class="content-eyebrow">// user.create</p>
  <h1 class="content-headline">NEW&nbsp;<span class="hl-accent">RECORD</span></h1>

  <div class="form-layout">

    <!-- ── QUESTIONNAIRE FORM ── -->
    <div class="form-main">

      <%-- Inline validation / duplicate-email error from AddUser servlet --%>
      <c:if test="${not empty error}">
        <div class="msg-banner --error">
          <span class="banner-icon">✕</span>${error}
        </div>
      </c:if>

      <form class="form-quest"
            action="${pageContext.request.contextPath}/add"
            method="post"
            autocomplete="off">

        <div class="quest-field">
          <div class="qf-num">01</div>
          <div class="qf-body">
            <label class="qf-label" for="name">
              Full Name <span class="qf-req">*</span>
            </label>
            <%-- formName re-populates the field after a validation error --%>
            <input class="qf-input" type="text" id="name" name="name"
                   value="${formName}" placeholder="e.g. Fatima Diallo" required autofocus>
          </div>
        </div>

        <div class="quest-field">
          <div class="qf-num">02</div>
          <div class="qf-body">
            <label class="qf-label" for="email">
              Email Address <span class="qf-req">*</span>
            </label>
            <input class="qf-input" type="email" id="email" name="email"
                   value="${formEmail}" placeholder="user@example.com" required>
          </div>
        </div>

        <div class="quest-field">
          <div class="qf-num">03</div>
          <div class="qf-body">
            <label class="qf-label" for="password">
              Password <span class="qf-req">*</span>
            </label>
            <input class="qf-input" type="password" id="password" name="password"
                   placeholder="min. 8 chars" required>
          </div>
        </div>

        <div class="form-actions">
          <button type="submit" class="btn-submit">
            <span>⊕ &nbsp;Register User</span>
            <span class="btn-arrow">→</span>
          </button>
          <a href="${pageContext.request.contextPath}/list" class="btn-cancel">
            ← cancel &amp; return to list
          </a>
        </div>

      </form>
    </div>

    <!-- ── DECORATIVE ASIDE ── -->
    <aside class="form-aside" aria-hidden="true">
      <span class="aside-op">CREATE</span>
      <div class="aside-meta">
        FIELD_COUNT // 03<br>
        OPERATION   // INSERT<br>
        TARGET      // REGISTRY<br>
        STATUS      // AWAITING
      </div>
    </aside>

  </div><!-- /.form-layout -->

<jsp:include page="/WEB-INF/includes/footer.jsp" />
