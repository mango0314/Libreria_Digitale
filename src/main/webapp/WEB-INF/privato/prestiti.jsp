<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="UTF-8" />

<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />

<meta name="description"
	content="Esplora il catalogo della Biblioteca Digitale e cerca i libri per titolo." />

<title>Miei Prestiti | Biblioteca Digitale</title>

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
	<%@ include file="/WEB-INF/privato/frame_navigation_privato.jsp"%>

	<!-- Masthead -->
	<header class="masthead bg-primary text-white text-center"
		style="margin-top: 80px; padding-top: 40px; padding-bottom: 40px;">

		<div class="container">

			<h1 class="masthead-heading text-uppercase mb-0">Miei prestiti</h1>

			<div class="divider-custom divider-light">

				<div class="divider-custom-line"></div>

				<div class="divider-custom-icon">
					<i class="fas fa-book"></i>
				</div>

				<div class="divider-custom-line"></div>

			</div>

			<p class="masthead-subheading font-weight-light mb-0">Sfoglia i
				tuoi prestiti</p>

		</div>
	</header>

	<!-- Catalogo -->
	<section class="page-section" id="prestiti">
		<div class="container">

			<!-- Messaggi di errore dell'action -->
			<s:if test="hasActionErrors()">
				<div class="alert alert-danger" role="alert">
					<s:actionerror />
				</div>
			</s:if>

			<!-- Errori di conversione o validazione -->
			<s:fielderror />



			<!-- Elenco libri: controllo con isEmpty -->
			<s:if test="prestiti != null && !prestiti.isEmpty()">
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
													<s:if test="!#prestito.libro.autores.iterator().hasNext()">, </s:if>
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
                    <s:if test="#prestito.stato == 1">bg-success</s:if>
                    <s:elseif test="#prestito.stato == 0">bg-warning text-dark</s:elseif>
                    <s:else>bg-danger</s:else>">
											<s:if test="#prestito.stato == 0">In elaborazione</s:if> <s:elseif
												test="#prestito.stato == 1">In corso</s:elseif> <s:else>Restituito</s:else>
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

								</div>
							</div>
						</div>
					</s:iterator>
				</div>
			</s:if>

			<s:elseif test="!hasActionErrors()">

				<div class="alert alert-info text-center" role="alert">Nessun
					prestito effettuato.</div>

			</s:elseif>

		</div>
	</section>





	<!-- Modal biografia autore -->
	<div class="modal fade" id="bioAutoreModal" tabindex="-1"
		aria-labelledby="bioAutoreLabel" aria-hidden="true">

		<div class="modal-dialog modal-lg modal-dialog-scrollable">
			<div class="modal-content">

				<div class="modal-header">

					<h5 class="modal-title" id="bioAutoreLabel">Biografia autore</h5>

					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Chiudi"></button>

				</div>

				<div class="modal-body">

					<h5 id="autoreNomeLabel"></h5>

					<p id="autoreBioLabel"
						style="white-space: pre-wrap; overflow-wrap: anywhere;"></p>

				</div>

				<div class="modal-footer">

					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">Chiudi</button>

				</div>

			</div>
		</div>

	</div>

	<!-- Footer -->
	<%@ include file="/WEB-INF/footer.html"%>

	<!-- Bootstrap -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>

	<!-- JavaScript del tema -->
	<script src="${pageContext.request.contextPath}/js/scripts.js"></script>

	<!-- Apertura modal biografia autore -->
	<script>
		function mostraDettagliAutore(el) {
			const nome = el.getAttribute('data-nome') || '';
			const cognome = el.getAttribute('data-cognome') || '';
			const bio = el.getAttribute('data-bio')
					|| 'Nessuna biografia disponibile';

			document.getElementById('autoreNomeLabel').textContent = (nome
					+ ' ' + cognome).trim();

			document.getElementById('autoreBioLabel').textContent = bio;

			const modal = bootstrap.Modal.getOrCreateInstance(document
					.getElementById('bioAutoreModal'));

			modal.show();
		}
	</script>

</body>
</html>