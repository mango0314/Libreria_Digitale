<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="UTF-8" />

<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />

<meta name="description"
	content="Cerca i prestiti di un utente della Biblioteca Digitale tramite il suo member ID." />

<title>Cerca Utente | Biblioteca Digitale</title>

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

<!-- Font Awesome -->
<script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js"
	crossorigin="anonymous"></script>

<!-- Google Fonts -->
<link href="https://fonts.googleapis.com/css?family=Montserrat:400,700"
	rel="stylesheet" type="text/css" />

<link
	href="https://fonts.googleapis.com/css?family=Lato:400,700,400italic,700italic"
	rel="stylesheet" type="text/css" />

<!-- CSS del tema, comprensivo di Bootstrap -->
<link href="${pageContext.request.contextPath}/css/styles.css"
	rel="stylesheet" />

<!-- CSS carousel -->
<link href="${pageContext.request.contextPath}/css/carousel.css"
	rel="stylesheet" />
</head>

<body id="page-top">

	<!-- Navigation -->
	<%@ include
		file="/WEB-INF/privato/segretario/frame_navigation_segretario.jsp"%>

	<!-- Masthead -->
	<header class="masthead bg-primary text-white text-center"
		style="margin-top: 80px; padding-top: 40px; padding-bottom: 40px;">

		<div class="container">

			<h1 class="masthead-heading text-uppercase mb-0">Cerca Utente</h1>

			<div class="divider-custom divider-light">

				<div class="divider-custom-line"></div>

				<div class="divider-custom-icon">
					<i class="fas fa-book"></i>
				</div>

				<div class="divider-custom-line"></div>

			</div>

			<p class="masthead-subheading font-weight-light mb-0">Cerca un
				utente e i suoi prestiti inserendo il member ID</p>

		</div>
	</header>

	<!-- Ricerca prestiti -->
	<section class="page-section" id="cercaUtente">
		<div class="container">

			<s:if test="hasActionErrors()">
				<div class="alert alert-danger" role="alert">
					<s:actionerror />
				</div>
			</s:if>

			<!-- Messaggi dell'action -->
			<s:if test="hasActionMessages()">
				<div class="alert alert-success" role="alert">
					<s:actionmessage />
				</div>
			</s:if>

			<!-- Errori di conversione o validazione -->
			<s:fielderror />

			<!-- Form di ricerca -->
			<div class="row justify-content-center mb-4">
				<div class="col-12 col-lg-8">

					<div class="card shadow-sm border-0 rounded-4">
						<div class="card-body p-4">

							<h4 class="mb-3">Ricerca Utente</h4>

							<s:form action="GestioneUtente" method="post" theme="simple">

								<div class="input-group">
									<s:textfield name="memberId" id="memberId"
										placeholder="Inserisci il member ID" cssClass="form-control" />

									<button type="submit" class="btn btn-primary">
										<i class="fas fa-search"></i> Cerca
									</button>
								</div>

							</s:form>

						</div>
					</div>

				</div>
			</div>


		</div>
	</section>

	<!-- Footer -->
	<%@ include file="/WEB-INF/footer.html"%>

	<!-- Bootstrap -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>

	<!-- JavaScript del tema -->
	<script src="${pageContext.request.contextPath}/js/scripts.js"></script>

</body>
</html>