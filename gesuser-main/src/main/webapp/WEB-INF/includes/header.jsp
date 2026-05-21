<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
  <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
      <meta charset="UTF-8">
      <meta name="viewport" content="width=device-width, initial-scale=1.0">
      <title>${param.pageTitle} // UMS</title>
      <link rel="preconnect" href="https://fonts.googleapis.com">
      <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
      <link
        href="https://fonts.googleapis.com/css2?family=Nunito:wght@300;400;600;700;800&display=swap"
        rel="stylesheet">
      <link rel="stylesheet" href="${pageContext.request.contextPath}/css/feminine-style.css">
    </head>

    <body>
      <div class="app-shell">

        <!-- ═══ HEADER ════════════════════════════════════════════ -->
        <header class="site-header">
          <div class="site-header-inner">
            <span class="site-title" data-text="USER MANAGEMENT SYSTEM">USER&nbsp;<span
                class="w2">MGMT</span>&nbsp;<span class="w3">SYS</span><span class="title-cursor"
                aria-hidden="true">_</span></span>
            <div class="sys-status">
              <div class="status-live">
                <span class="live-dot"></span>
                SYSTEM LIVE
              </div>
              <div class="sys-build">BUILD//2025 · JAKARTA EE</div>
            </div>
          </div>
        </header>

        <!-- ═══ NAV ═══════════════════════════════════════════════ -->
        <nav class="site-nav">
          <a href="${pageContext.request.contextPath}/list"
            class="nav-item --read ${param.activePage == 'list' ? '--active' : ''}">
            <span class="nav-key">F1</span>
            <span class="nav-label">List</span>
          </a>
          <a href="${pageContext.request.contextPath}/add"
            class="nav-item --create ${param.activePage == 'add' ? '--active' : ''}">
            <span class="nav-key">F2</span>
            <span class="nav-label">Create</span>
          </a>
          <div class="nav-live">
            <span class="nav-live-dot"></span>
            CRUD // ONLINE
          </div>
          <c:if test="${not empty sessionScope.loggedInUser}">
            <div class="nav-user">
              <span class="nav-user-name">${sessionScope.loggedInUser.name}</span>
              <a href="${pageContext.request.contextPath}/logout" class="nav-logout">logout</a>
            </div>
          </c:if>
        </nav>

        <!-- ═══ CONTENT ═══════════════════════════════════════════ -->
        <main class="content-area">