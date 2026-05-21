<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

        <jsp:include page="/WEB-INF/includes/header.jsp">
            <jsp:param name="pageTitle" value="Login" />
            <jsp:param name="activePage" value="login" />
        </jsp:include>

        <p class="content-eyebrow">// auth.login</p>
        <h1 class="content-headline">ACCESS&nbsp;<span class="hl-accent">CONTROL</span></h1>

        <div class="form-layout">

            <div class="form-main">

                <c:if test="${not empty error}">
                    <div class="msg-banner --error">
                        <span class="banner-icon">✕</span>${error}
                    </div>
                </c:if>

                <form class="form-quest" action="${pageContext.request.contextPath}/login" method="post"
                    autocomplete="off">

                    <div class="quest-field">
                        <div class="qf-num">01</div>
                        <div class="qf-body">
                            <label class="qf-label" for="email">
                                Email Address <span class="qf-req">*</span>
                            </label>
                            <input class="qf-input" type="email" id="email" name="email" value="${formEmail}"
                                placeholder="user@example.com" required autofocus>
                        </div>
                    </div>

                    <div class="quest-field">
                        <div class="qf-num">02</div>
                        <div class="qf-body">
                            <label class="qf-label" for="password">
                                Password <span class="qf-req">*</span>
                            </label>
                            <input class="qf-input" type="password" id="password" name="password"
                                placeholder="your password" required>
                        </div>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn-submit">
                            <span>⊕ &nbsp;Sign In</span>
                            <span class="btn-arrow">→</span>
                        </button>
                    </div>

                </form>
            </div>

            <aside class="form-aside" aria-hidden="true">
                <span class="aside-op">AUTH</span>
                <div class="aside-meta">
                    FIELD_COUNT // 02<br>
                    OPERATION // VERIFY<br>
                    TARGET // SESSION<br>
                    STATUS // AWAITING
                </div>
            </aside>

        </div>

        <jsp:include page="/WEB-INF/includes/footer.jsp" />