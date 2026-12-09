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
<title>Biblioteca Digitale - Area Utente</title>

<!-- Favicon -->
<link rel="icon" type="image/x-icon"
	href="${pageContext.request.contextPath}/assets/favicon.ico" />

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
	<%@ include file="/WEB-INF/privato/frame_navigation_privato.jsp"%>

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

				<div class="col-md-3 mb-3">
					<s:a action="ShowCercaPrestiti" namespace='/privato/segretario' cssClass="btn btn-primary btn-lg btn-block">
						<i class="fas fa-book"></i> Gestione Prestiti
                        </s:a>
				</div>

			
				<div class="col-md-3 mb-3">
					<s:a action="GestioneLibri" namespace='/privato/segretario' cssClass="btn btn-info btn-lg btn-block">
						<i class="fas fa-star"></i> Gestione Libri
                        </s:a>
				</div>
				
				<div class="col-md-3 mb-3">
					<s:a action="GestioneUtenti" namespace='/privato' cssClass="btn btn-info btn-lg btn-block">
						<i class="fas fa-star"></i> Gestione Utenti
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

				<div class="col-md-3 mb-3">
					<s:a action="PrestitoAction" namespace='/privato' cssClass="btn btn-primary btn-lg btn-block">
						<i class="fas fa-book"></i> Miei Prestiti
                        </s:a>
				</div>

			
				<div class="col-md-3 mb-3">
					<s:a action="Recensioni" namespace='/privato' cssClass="btn btn-info btn-lg btn-block">
						<i class="fas fa-star"></i> Mie Recensioni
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