<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="utf-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />
<meta name="description" content="" />
<meta name="author" content="" />
<s:if test="utente.segretario == true">
	<title>Biblioteca Digitale - Area Segretario</title>
</s:if>
<s:else>

	<title>Biblioteca Digitale - Area Utente</title>

</s:else>

<!-- Favicon-->
<link rel="icon" type="image/png"
	href="${pageContext.request.contextPath}/assets/ico/favicon-96x96.png"
	sizes="96x96" />
<link rel="icon" type="image/svg+xml"
	href="${pageContext.request.contextPath}/assets/ico/favicon.svg" />
<link rel="shortcut icon"
	href="${pageContext.request.contextPath}/assets/ico/favicon.ico" />
<link rel="apple-touch-icon" sizes="180x180"
	href="${pageContext.request.contextPath}/assets/ico/apple-touch-icon.png" />
<meta name="apple-mobile-web-app-title" content="tomo" />
<link rel="manifest"
	href="${pageContext.request.contextPath}/assets/ico/site.webmanifest" />
<meta name="description" content="" />
<meta name="author" content="" />
<!-- Font Awesome icons (free version) -->
<script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js"
	crossorigin="anonymous"></script>

<!-- Google fonts -->
<link href="https://fonts.googleapis.com/css?family=Montserrat:400,700"
	rel="stylesheet" type="text/css" />
<link
	href="https://fonts.googleapis.com/css?family=Lato:400,700,400italic,700italic"
	rel="stylesheet" type="text/css" />

<!-- Core theme CSS (includes Bootstrap) -->
<link href="${pageContext.request.contextPath}/css/styles.css"
	rel="stylesheet" />
</head>

<body id="page-top">

	<!-- Navigation -->
	<s:if test="utente.segretario == true">
		<%@ include
			file="/WEB-INF/privato/segretario/frame_navigation_segretario.jsp"%>
	</s:if>
	<s:else>
		<%@ include file="/WEB-INF/privato/frame_navigation_privato.jsp"%>
	</s:else>

	<!-- Masthead Area Utente -->
	<header class="masthead bg-primary text-white text-center"
		style="margin-top: 100px;">
		<div class="container">
			<h1
				class="page-section-heading text-center text-uppercase text-white mb-0">
				Area Personale</h1>

			<p class="mt-3">
				Benvenuto, <strong> <s:property value="utente.nome" /> <s:property
						value="utente.cognome" />
				</strong>
			</p>


		</div>
	</header>

	<!-- Menu Utente -->
	<s:if test="utente.segretario">

		<section class="page-section">
			<div class="container">


				<div class="row justify-content-center mb-4">
					<div class="col-md-4 mb-3">
						<s:a action="ShowCercaUtente" namespace='/privato/segretario'
							cssClass="btn btn-secondary btn-lg w-100">
							<i class="fas fa-star"></i> Gestione Utente e prestiti
        </s:a>
					</div>
					<div class="col-md-4 mb-3">
						<s:a action="GestioneLibri" namespace='/privato/segretario'
							cssClass="btn btn-secondary btn-lg w-100">
							<i class="fas fa-book"></i> Gestione Libri
        </s:a>
					</div>
				</div>




			</div>

		</section>



	</s:if>
	<s:else>
		<section class="page-section">
			<div class="container">
				<div class="row justify-content-center mb-4">
					<div class="col-md-4 mb-3">
						<s:a action="PrestitoAction" namespace='/privato'
							cssClass="btn btn-secondary btn-lg w-100">
							<i class="fas fa-book"></i> I Miei Prestiti
        </s:a>
					</div>
					<div class="col-md-4 mb-3">
						<s:a action="Recesnioni" namespace='/privato'
							cssClass="btn btn-secondary btn-lg w-100">
							<i class="fas fa-star"></i> Le Mie Recensioni
        </s:a>
					</div>
				</div>
			</div>
		</section>

	</s:else>

	<%@ include file="/WEB-INF/footer.html"%>

	<!-- Bootstrap core JS -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>

	<!-- Core theme JS -->
	<script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>