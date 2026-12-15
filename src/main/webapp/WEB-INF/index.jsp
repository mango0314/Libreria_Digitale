<!DOCTYPE html>
<%@ page import="java.util.Vector"%>

<html lang="en">
<head>
<meta charset="utf-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />


<title>Biblioteca Digitale</title>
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
<!-- Font Awesome icons (free version)-->
<script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js"
	crossorigin="anonymous"></script>
<!-- Google fonts-->
<link href="https://fonts.googleapis.com/css?family=Montserrat:400,700"
	rel="stylesheet" type="text/css" />
<link
	href="https://fonts.googleapis.com/css?family=Lato:400,700,400italic,700italic"
	rel="stylesheet" type="text/css" />
<!-- Core theme CSS (includes Bootstrap)-->
<link href="css/styles.css" rel="stylesheet" />
<!-- Carousel CSS -->
<link href="css/carousel.css" rel="stylesheet" />
</head>

<body id="page-top">
	<!-- Navigation-->
	<%@ include file="frame_navigation.jsp"%>
	<!-- Masthead-->
	<header class="masthead bg-primary text-white text-center">
		<div class="container d-flex align-items-center flex-column">
			<!-- Masthead logo Image-->
			<img class="masthead-logo mb-5" width=30% src="assets/img/Logo.png"
				alt="..." />
			<!-- Masthead Heading-->
			<h1 class="masthead-heading text-uppercase mb-0">Biblioteca
				Digitale</h1>
			<!-- Icon Divider-->
			<div class="divider-custom divider-light">
				<div class="divider-custom-line"></div>
				<div class="divider-custom-icon">
					<i class="fas fa-star"></i>
				</div>
				<div class="divider-custom-line"></div>
			</div>
			<!-- Masthead Subheading-->
			<p class="masthead-subheading font-weight-light mb-0">Accedi per
				esplorare, prendere in prestito e recensire i libri della tua
				biblioteca digitale!</p>
		</div>
	</header>


	<section id="reviews">
		<div class="container text-center">

			<h2 class="mb-5">Recensioni degli utenti</h2>

			<div class="review-slider">

				<div class="review active">
					<p>"La biblioteca digitale è fantastica! Ho trovato tutti i
						libri che cercavo."</p>
					<span>- Mario Rossi</span>
				</div>

				<div class="review">
					<p>"Le recensioni sui libri sono molto utili e dettagliate."</p>
					<span>- Lucia Ferrari</span>
				</div>

				<div class="review">
					<p>"Interfaccia semplice e veloce, perfetta per gli studenti."</p>
					<span>- Giovanni Bianchi</span>
				</div>

				<div class="review">
					<p>"Una risorsa indispensabile per chi ama leggere."</p>
					<span>- Sara Testa</span>
				</div>

			</div>

		</div>
	</section>

	<%@ include file="footer.html"%>

	<!-- Bootstrap core JS-->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
	<!-- Core theme JS-->
	<script src="js/scripts.js"></script>
	<!-- Carousel JS -->
	<script src="js/carousel.js"></script>
	<!-- * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *-->
	<!-- * *                               SB Forms JS                               * *-->
	<!-- * * Activate your form at https://startbootstrap.com/solution/accedi-forms * *-->
	<!-- * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *-->
	<script src="https://cdn.startbootstrap.com/sb-forms-latest.js"></script>
</body>
</html>
