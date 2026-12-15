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

<title>Gestione Utente e Prestiti | Biblioteca Digitale</title>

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

			<h1 class="masthead-heading text-uppercase mb-0">Gestione Utente
				e Prestiti</h1>

			<div class="divider-custom divider-light">

				<div class="divider-custom-line"></div>

				<div class="divider-custom-icon">
					<i class="fas fa-book"></i>
				</div>

				<div class="divider-custom-line"></div>

			</div>

			<p class="masthead-subheading font-weight-light mb-0">Gestisci i prestiti dell'utente cercato</p>

		</div>
	</header>

	<!-- Ricerca prestiti -->
	<section class="page-section" id="cercaPrestiti">
		<div class="container">

			<!-- Messaggi dell'action -->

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

			<!-- Dati dell'utente cercato -->
			<s:if test="utente_cercato != null">

				<div class="row justify-content-center">
					<div class="col-12 col-lg-10">
						<h2 class="mb-3">
							<i class="fas fa-user me-2 text-primary"></i> Utente
						</h2>
					</div>
				</div>
				<div class="row justify-content-center mb-4">
					<div class="col-12 col-lg-10">
						<div class="card shadow-sm border-0 rounded-4">
							<div class="card-body p-4">
								<div
									class="d-flex flex-wrap justify-content-between align-items-center mb-3">
									<h4 class="mb-0">

										<i class="text-primary"></i>
										<s:property value="utente_cercato.nome" />
										<s:property value="utente_cercato.cognome" />
									</h4>
									<span class="badge bg-primary rounded-pill"> Member ID:
										<s:property value="utente_cercato.memberId" />
									</span>
								</div>
								<div class="row g-3">
									<div class="col-md-4">
										<div class="p-3 bg-light rounded-3">
											<small class="text-muted d-block">Email</small> <strong><s:property
													value="utente_cercato.email" /></strong>
										</div>
									</div>
									<div class="col-md-4">
										<div class="p-3 bg-light rounded-3">
											<small class="text-muted d-block">Telefono</small> <strong>
												<s:if
													test="utente_cercato.telefono != null && !utente_cercato.telefono.isEmpty()">
													<s:property value="utente_cercato.telefono" />
												</s:if> <s:else>Non indicato</s:else>
											</strong>
										</div>
									</div>
									<div class="col-md-4">
										<div class="p-3 bg-light rounded-3">
											<small class="text-muted d-block">Data di nascita</small> <strong>
												<s:date name="utente_cercato.dataNascita"
													format="dd/MM/yyyy" />
											</strong>
										</div>
									</div>
								</div>
								<!-- Azioni sull'utente -->
								<div class="d-flex justify-content-end mt-4">
									<s:form action="EliminaUtente" namespace="/privato/segretario"
										method="post" theme="simple"
										onsubmit="return confirm('Eliminare definitivamente questo utente? L\\'operazione non è reversibile.');">

										<s:hidden name="memberId" value="%{utente_cercato.memberId}" />

										<button type="submit" class="btn btn-danger">
											<i class="fas fa-trash"></i> Elimina utente
										</button>

									</s:form>
								</div>
							</div>
						</div>
					</div>
				</div>
			</s:if>
			<s:elseif test="memberId != null && !memberId.trim().isEmpty()">
				<div class="alert alert-warning text-center mb-4" role="alert">
					Nessun utente trovato per il member ID inserito.</div>
			</s:elseif>


			<!-- Elenco prestiti -->
			<s:if test="prestiti != null && !prestiti.isEmpty()">

				<div class="row justify-content-center">
					<div class="col-12 col-lg-10">
						<h2 class="mb-3">
							<i class="fas fa-book me-2 text-primary"></i> Prestiti associati
						</h2>
					</div>
				</div>

				<div class="row justify-content-center">

					<s:iterator value="prestiti" var="prestito">

						<div class="col-12 col-lg-10 mb-4">

							<div class="card shadow-sm border-0 rounded-4">

								<div class="card-body p-4">

									<div
										class="d-flex flex-wrap justify-content-between align-items-start mb-3">

										<div>
											<h4 class="mb-1">
												<s:property value="#prestito.libro.titolo" />
											</h4>

											<p class="text-muted mb-0">
												<strong>Autore/i:</strong>
												<s:iterator value="#prestito.libro.autores" var="autore">
													<s:property value="#autore.nome" />
													<s:property value="#autore.cognome" />
												</s:iterator>
											</p>

											<p class="text-muted mb-0">
												<strong>Editore:</strong>
												<s:property value="#prestito.libro.editore.nome" />
											</p>

											<p class="text-muted mb-0">
												<strong>Categoria:</strong>
												<s:property value="#prestito.libro.categoria.nome" />
											</p>
										</div>

										<span
											class="badge rounded-pill 
											<s:if test="#prestito.stato == 0">bg-warning text-dark</s:if>
											<s:elseif test="#prestito.stato == 1">bg-success</s:elseif>
											<s:elseif test="#prestito.stato == 2">bg-secondary</s:elseif>
											<s:else>bg-danger</s:else>">

											<s:if test="#prestito.stato == 0">In elaborazione</s:if> <s:elseif
												test="#prestito.stato == 1">In corso</s:elseif> <s:elseif
												test="#prestito.stato == 2">Restituito</s:elseif> <s:else>Annullato</s:else>

										</span>

									</div>

									<div class="row g-3">

										<div class="col-md-4">
											<div class="p-3 bg-light rounded-3">
												<small class="text-muted d-block">Data inizio</small> <strong>
													<s:date name="#prestito.dataInizio" format="dd/MM/yyyy" />
												</strong>
											</div>
										</div>

										<div class="col-md-4">
											<div class="p-3 bg-light rounded-3">
												<small class="text-muted d-block">Data fine prestito</small>
												<strong> <s:date name="#prestito.dataFine"
														format="dd/MM/yyyy" />
												</strong>
											</div>
										</div>



										<s:if test="#prestito.stato == 2">

											<div class="col-md-4">
												<div class="p-3 bg-light rounded-3">
													<small class="text-muted d-block">Data restituzione</small>
													<strong> <s:date name="#prestito.dataRestituzione"
															format="dd/MM/yyyy" />
													</strong>
												</div>
											</div>

										</s:if>

									</div>

									<!-- Azioni del segretario -->
									<div class="d-flex flex-wrap gap-2 mt-3">

										<s:if test="#prestito.stato == 0">

											<s:form action="AccettaPrestito" method="post" theme="simple">


												<s:hidden name="prestitoId" value="%{#prestito.id}" />
												<s:hidden name="memberId" value="%{memberId}" />


												<button type="submit" class="btn btn-success">
													<i class="fas fa-check"></i> Accetta prestito
												</button>

											</s:form>

										</s:if>

										<s:if test="#prestito.stato == 1">

											<s:form action="Restituito" method="post" theme="simple">

												<s:hidden name="memberId" value="%{memberId}" />
												<s:hidden name="prestitoId" value="%{#prestito.id}" />
												<s:hidden name="libroId" value="%{#prestito.libro.id}" />


												<button type="submit" class="btn btn-primary">
													<i class="fas fa-undo"></i> Restituito
												</button>

											</s:form>

										</s:if>

									</div>

								</div>

							</div>

						</div>

					</s:iterator>

				</div>

			</s:if>

			<s:elseif test="memberId != null && !memberId.trim().isEmpty()">

				<div class="alert alert-info text-center" role="alert">Nessun
					prestito trovato per il member ID inserito.</div>

			</s:elseif>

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
