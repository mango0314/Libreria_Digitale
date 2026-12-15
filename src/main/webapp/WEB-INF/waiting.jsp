<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="utf-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />
<meta http-equiv="refresh" content="1;url=<s:url includeParams='all' />" />
<title>Caricamento in corso... - Biblioteca Digitale</title>
<!-- Favicon-->
<link rel="icon" type="image/png" href="${pageContext.request.contextPath}/assets/ico/favicon-96x96.png"
	sizes="96x96" />
<link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/assets/ico/favicon.svg" />
<link rel="shortcut icon" href="${pageContext.request.contextPath}/assets/ico/favicon.ico" />
<link rel="apple-touch-icon" sizes="180x180"
	href="${pageContext.request.contextPath}/assets/ico/apple-touch-icon.png" />
<meta name="apple-mobile-web-app-title" content="tomo" />
<link rel="manifest" href="${pageContext.request.contextPath}/assets/ico/site.webmanifest" />
<meta name="description" content="" />
<meta name="author" content="" />
<!-- Core theme CSS (includes Bootstrap)-->
<link href="css/styles.css" rel="stylesheet" />
</head>
<body class="bg-light d-flex align-items-center justify-content-center"
	style="min-height: 100vh;">

	<div class="container">
		<div class="row justify-content-center">
			<div class="col-md-6 col-lg-5">
				<div class="card shadow-lg text-center">
					<div class="card-body p-5">
						<div class="spinner-border text-primary mb-4" role="status"
							style="width: 3.5rem; height: 3.5rem;">
							<span class="visually-hidden">Caricamento...</span>
						</div>
						<h2 class="h4 text-uppercase mb-3">Caricamento del catalogo</h2>
						<p class="text-muted mb-0">Stiamo recuperando i libri dal
							database. Attendere qualche istante...</p>
					</div>
				</div>
			</div>
		</div>
	</div>

	<!-- Bootstrap core JS-->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
