<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="UTF-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />
<meta name="description"
	content="Il tuo profilo nella Biblioteca Digitale." />
<title>Mio Profilo | Biblioteca Digitale</title>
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
<script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js"
	crossorigin="anonymous"></script>
<link href="https://fonts.googleapis.com/css?family=Montserrat:400,700"
	rel="stylesheet" type="text/css" />
<link
	href="https://fonts.googleapis.com/css?family=Lato:400,700,400italic,700italic"
	rel="stylesheet" type="text/css" />
<link href="${pageContext.request.contextPath}/css/styles.css"
	rel="stylesheet" />
<link href="${pageContext.request.contextPath}/css/carousel.css"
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

	<header class="masthead bg-primary text-white text-center"
		style="margin-top: 80px; padding-top: 40px; padding-bottom: 40px;">
		<div class="container">
			<h1 class="masthead-heading text-uppercase mb-0">Mio profilo</h1>
			<div class="divider-custom divider-light">
				<div class="divider-custom-line"></div>
				<div class="divider-custom-icon">
					<i class="fas fa-user"></i>
				</div>
				<div class="divider-custom-line"></div>
			</div>
			<p class="masthead-subheading font-weight-light mb-0">Gestisci le
				informazioni del tuo account</p>
		</div>
	</header>

	<section class="page-section" id="profilo">
		<div class="container">

			<s:if test="hasActionErrors()">
				<div class="alert alert-danger" role="alert">
					<s:actionerror />
				</div>
			</s:if>

			<s:if test="hasActionMessages()">
				<div class="alert alert-success" role="alert">
					<s:actionmessage />
				</div>
			</s:if>

			<s:fielderror />

			<div class="row justify-content-center">
				<div class="col-12 col-lg-8">

					<div class="card shadow-sm border-0 rounded-4 mb-4">
						<div class="card-body p-4">
							<h4 class="mb-3">
								<i class="fas fa-user me-2 text-primary"></i> Dati personali
							</h4>

							<div class="row g-3">
								<div class="col-md-6">
									<div class="p-3 bg-light rounded-3">
										<small class="text-muted d-block">Nome</small> <strong><s:property
												value="utente.nome" /></strong>
									</div>
								</div>

								<div class="col-md-6">
									<div class="p-3 bg-light rounded-3">
										<small class="text-muted d-block">Cognome</small> <strong><s:property
												value="utente.cognome" /></strong>
									</div>
								</div>

								<div class="col-md-6">
									<div class="p-3 bg-light rounded-3">
										<small class="text-muted d-block">Email</small> <strong><s:property
												value="utente.email" /></strong>
									</div>
								</div>

								<div class="col-md-6">
									<div class="p-3 bg-light rounded-3">
										<small class="text-muted d-block">Telefono</small> <strong><s:property
												value="utente.telefono" default="Non disponibile" /></strong>
									</div>
								</div>

								<div class="col-md-6">
									<div class="p-3 bg-light rounded-3">
										<small class="text-muted d-block">Data di nascita</small> <strong><s:date
												name="utente.dataNascita" format="dd/MM/yyyy" /></strong>
									</div>
								</div>

								<div class="col-md-6">
									<div class="p-3 bg-light rounded-3">
										<small class="text-muted d-block">Member ID</small> <strong><s:property
												value="utente.memberId" /></strong>
									</div>
								</div>

								<div class="col-12">
									<div class="p-3 bg-light rounded-3">
										<small class="text-muted d-block">Ruolo</small> <strong>
											<s:if test="utente.segretario == true">
												Segretario
											</s:if> <s:else>
												Utente
											</s:else>
										</strong>
									</div>
								</div>
							</div>
						</div>
					</div>

				</div>
			</div>
		</div>
	</section>

	<%@ include file="/WEB-INF/footer.html"%>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>
