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

<title>Catalogo | Biblioteca Digitale</title>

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

			<h1 class="masthead-heading text-uppercase mb-0">Catalogo</h1>

			<div class="divider-custom divider-light">

				<div class="divider-custom-line"></div>

				<div class="divider-custom-icon">
					<i class="fas fa-book"></i>
				</div>

				<div class="divider-custom-line"></div>

			</div>

			<p class="masthead-subheading font-weight-light mb-0">Scopri
				tutti i libri disponibili nella nostra biblioteca</p>

		</div>
	</header>

	<!-- Catalogo -->
	<section class="page-section" id="catalogo">
		<div class="container">

			<!-- Messaggi di errore dell'action -->
			<s:if test="hasActionErrors()">
				<div class="alert alert-danger" role="alert">
					<s:actionerror />
				</div>
			</s:if>

			<!-- Messaggi di successo -->
			<s:if test="hasActionMessages()">
				<div class="alert alert-success" role="alert">
					<s:actionmessage />
				</div>
			</s:if>

			<!-- Errori di conversione o validazione -->
			<s:fielderror />

			<!-- Ricerca per titolo -->
			<s:form action="Catalogo" namespace="/privato" method="get"
				theme="simple" cssClass="mb-4">

				<div class="input-group">

					<span class="input-group-text"> <i class="fas fa-search"
						aria-hidden="true"></i>
					</span> <label for="titoloRicerca" class="visually-hidden"> Cerca
						per titolo </label>

					<s:textfield name="titolo" id="titoloRicerca"
						cssClass="form-control form-control-lg"
						placeholder="Cerca per titolo..." />

					<button type="submit" class="btn btn-primary">Cerca</button>

					<s:if test="titolo != null && !titolo.trim().isEmpty()">
						<a
							href="<s:url action='Catalogo' namespace='/privato' includeParams='none'/>"
							class="btn btn-outline-secondary"> Reset </a>
					</s:if>

				</div>
			</s:form>

			<!-- Pulsante ricerca avanzata -->
			<div class="mb-4 text-center">

				<button type="button" class="btn btn-info" data-bs-toggle="modal"
					data-bs-target="#ricercaAvanzataModal">

					<i class="fas fa-search"></i> Ricerca avanzata

				</button>

			</div>

			<!-- Elenco libri: controllo con isEmpty -->
			<s:if test="libri != null && !libri.isEmpty()">

				<div class="row" id="catalogo-libri">

					<s:iterator value="libri" var="libro">

						<div class="col-lg-4 col-md-6 col-sm-12 mb-5">
							<div class="card h-100 shadow-sm">
								<div class="card-body d-flex flex-column">

									<!-- Titolo -->
									<h5 class="card-title">
										<s:property value="#libro.titolo" />
									</h5>

									<!-- Autori -->
									<div class="mb-2 pb-2 border-bottom">

										<s:if
											test="#libro.autores != null && !#libro.autores.isEmpty()">

											<s:iterator value="#libro.autores" var="autore" status="st">

												<s:if test="!#st.first">, </s:if>

												<a href="#" data-nome="<s:property value='#autore.nome'/>"
													data-cognome="<s:property value='#autore.cognome'/>"
													data-bio="<s:property value='#autore.biografia' default='Nessuna biografia disponibile'/>"
													onclick="mostraDettagliAutore(this); return false;"
													style="cursor: pointer; color: #0d6efd; text-decoration: none;">

													<strong> <s:property value="#autore.nome" /> <s:property
															value="#autore.cognome" />
												</strong>

												</a>

											</s:iterator>

											<br />

											<small class="text-muted"> <i class="fas fa-pen"></i>
												Autori
											</small>

										</s:if>

										<s:else>
											<small class="text-muted"> <i class="fas fa-pen"></i>
												Autore non disponibile
											</small>
										</s:else>

									</div>

									<!-- Categoria ed editore -->
									<div class="mb-2 pb-2 border-bottom">

										<small class="text-muted"> <i class="fas fa-tag"></i>

											<s:property value="#libro.categoria.nome"
												default="Categoria non disponibile" />
										</small>

										<s:if test="#libro.editore != null">

											<br />

											<small class="text-muted"> <i class="fas fa-building"></i>

												<s:property value="#libro.editore.nome" />
											</small>

										</s:if>

									</div>

									<!-- Descrizione -->
									<p class="card-text" style="overflow-wrap: anywhere;">

										<s:property value="#libro.descrizione"
											default="Nessuna descrizione disponibile" />

									</p>

									<!-- Numero pagine -->
									<s:if test="#libro.numeroPagine != null">

										<div>
											<small class="text-muted"> <i class="fas fa-book"></i>

												<s:property value="#libro.numeroPagine" /> pagine
											</small>
										</div>

									</s:if>

									<!-- Lingua -->
									<div>
										<small class="text-muted"> <i class="fas fa-globe"></i>

											<s:property value="#libro.lingua.nome"
												default="Lingua non disponibile" />
										</small>
									</div>

									<!-- Disponibilità e prestito -->
									<div
										class="mt-3 d-flex justify-content-between align-items-center gap-2">

										<s:if test="#libro.disponibilita == true">

											<span class="badge bg-success"> Disponibile </span>

											<s:url action="RichiediPrestito" namespace="/privato"
												includeParams="none" var="prestitoUrl">

												<s:param name="idLibro" value="#libro.id" />

											</s:url>

											<a href="<s:property value='#prestitoUrl'/>"
												class="btn btn-sm btn-primary"> <i
												class="fas fa-bookmark"></i> Prendi in prestito

											</a>

										</s:if>

										<s:else>
											<span class="badge bg-danger"> Non disponibile </span>
										</s:else>

										<!-- Pulsante per aprire la modal di inserimento recensione -->
										<button type="button" class="btn btn-sm btn-primary"
											data-bs-toggle="modal"
											data-bs-target="#recensioneModal-<s:property value='#libro.id'/>">
											<i class="fas fa-star"></i> Lascia una recensione
										</button>

									</div>

									<!-- Pulsante recensioni -->
									<div class="mt-auto">
										<div class="mt-3 pt-3 border-top">

											<s:if
												test="#libro.recensiones != null && !#libro.recensiones.isEmpty()">

												<button type="button" class="btn btn-outline-primary w-100"
													data-bs-toggle="modal"
													data-bs-target="#recensioniModal-<s:property value='#libro.id'/>">

													<i class="fas fa-star"></i> Visualizza recensioni

												</button>

											</s:if>

											<s:else>
												<p class="text-muted small mb-0">Non ci sono recensioni.
												</p>
											</s:else>

										</div>
									</div>

								</div>
							</div>
						</div>

					</s:iterator>

				</div>

			</s:if>

			<s:elseif test="!hasActionErrors()">

				<div class="alert alert-info text-center" role="alert">

					<s:if test="titolo != null && !titolo.trim().isEmpty()">

                        Nessun libro trovato per
                        &quot;<s:property value="titolo" />&quot;.

                    </s:if>

					<s:else>
                        Nessun libro disponibile al momento.
                    </s:else>

				</div>

			</s:elseif>

		</div>
	</section>

	<!-- Modal inserimento recensione: una per ogni libro -->
	<s:iterator value="libri" var="libro">

		<div class="modal fade"
			id="recensioneModal-<s:property value='#libro.id'/>" tabindex="-1"
			aria-labelledby="recensioneTitolo-<s:property value='#libro.id'/>"
			aria-hidden="true">

			<div class="modal-dialog modal-dialog-centered">
				<div class="modal-content">

					<!-- Intestazione -->
					<div class="modal-header">

						<h5 class="modal-title"
							id="recensioneTitolo-<s:property value='#libro.id'/>">

							Lascia una recensione</h5>

						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Chiudi"></button>

					</div>

					<!-- Form di inserimento recensione -->
					<s:form action="AggiungiRecensione" namespace="/privato"
						method="post" theme="simple">

						<div class="modal-body">

							<s:hidden name="idLibro" value="%{#libro.id}" />

							<p class="text-muted small mb-3">
								Libro: <strong> <s:property value="#libro.titolo" />
								</strong>
							</p>

							<!-- Stelle -->
							<div class="mb-3">
								<label class="form-label d-block"> <strong>Voto</strong>
								</label>

								<div class="d-flex gap-3">
									<div class="form-check">
										<input class="form-check-input" type="radio" name="stelle"
											id="stelle1-<s:property value='#libro.id'/>" value="1"
											required> <label class="form-check-label"
											for="stelle1-<s:property value='#libro.id'/>"> <i
											class="fas fa-star text-warning"></i> 1
										</label>
									</div>

									<div class="form-check">
										<input class="form-check-input" type="radio" name="stelle"
											id="stelle2-<s:property value='#libro.id'/>" value="2"
											required> <label class="form-check-label"
											for="stelle2-<s:property value='#libro.id'/>"> <i
											class="fas fa-star text-warning"></i> 2
										</label>
									</div>

									<div class="form-check">
										<input class="form-check-input" type="radio" name="stelle"
											id="stelle3-<s:property value='#libro.id'/>" value="3"
											required> <label class="form-check-label"
											for="stelle3-<s:property value='#libro.id'/>"> <i
											class="fas fa-star text-warning"></i> 3
										</label>
									</div>

									<div class="form-check">
										<input class="form-check-input" type="radio" name="stelle"
											id="stelle4-<s:property value='#libro.id'/>" value="4"
											required> <label class="form-check-label"
											for="stelle4-<s:property value='#libro.id'/>"> <i
											class="fas fa-star text-warning"></i> 4
										</label>
									</div>

									<div class="form-check">
										<input class="form-check-input" type="radio" name="stelle"
											id="stelle5-<s:property value='#libro.id'/>" value="5"
											required> <label class="form-check-label"
											for="stelle5-<s:property value='#libro.id'/>"> <i
											class="fas fa-star text-warning"></i> 5
										</label>
									</div>
								</div>
							</div>

							<!-- Testo -->
							<div class="mb-3">
								<label for="testoRecensione-<s:property value='#libro.id'/>"
									class="form-label"> <strong>Recensione</strong>
								</label>

								<s:textarea name="testo"
									id="testoRecensione-<s:property value='#libro.id'/>" rows="4"
									cssClass="form-control"
									placeholder="Scrivi la tua recensione..." />
							</div>

						</div>

						<!-- Footer -->
						<div class="modal-footer">
							<button type="button" class="btn btn-secondary"
								data-bs-dismiss="modal">Annulla</button>

							<s:submit cssClass="btn btn-primary">
								<i class="fas fa-paper-plane me-1"></i> Invia recensione
</s:submit>
						</div>

					</s:form>

				</div>
			</div>
		</div>

	</s:iterator>

	<!-- Modal recensioni: uno per ogni libro con recensioni -->
	<s:iterator value="libri" var="libro">

		<s:if
			test="#libro.recensiones != null && !#libro.recensiones.isEmpty()">

			<div class="modal fade"
				id="recensioniModal-<s:property value='#libro.id'/>" tabindex="-1"
				aria-labelledby="recensioniTitolo-<s:property value='#libro.id'/>"
				aria-hidden="true">

				<div class="modal-dialog modal-lg modal-dialog-scrollable">
					<div class="modal-content">

						<!-- Intestazione -->
						<div class="modal-header">

							<h5 class="modal-title"
								id="recensioniTitolo-<s:property value='#libro.id'/>">

								Recensioni —
								<s:property value="#libro.titolo" />

							</h5>

							<button type="button" class="btn-close" data-bs-dismiss="modal"
								aria-label="Chiudi"></button>

						</div>

						<!-- Corpo scorrevole -->
						<div class="modal-body">

							<s:iterator value="#libro.recensiones" var="rec">

								<article class="border rounded p-2 mb-2 bg-light">
									<div class="row g-2 align-items-start">

										<!-- Sinistra: nome, voto e data -->
										<div class="col-sm-4 text-start">

											<h6 class="mb-1">
												<s:property value="#rec.utente.nome" />
												<s:property value="#rec.utente.cognome" />
											</h6>

											<div class="small mb-1">
												<span class="text-warning"> <s:if
														test="#rec.stelle != null && #rec.stelle > 0">
														<s:iterator begin="1" end="#rec.stelle">
															<i class="fas fa-star"></i>
														</s:iterator>
													</s:if>
												</span> <span class="text-muted"> <s:property
														value="#rec.stelle" />/5
												</span>
											</div>

											<small class="text-muted"> <s:date
													name="#rec.dataRecensione" format="dd/MM/yyyy" />
											</small>

										</div>

										<!-- Destra: commento -->
										<div class="col-sm-8 text-start">

											<s:if test="#rec.testo != null && !#rec.testo.isEmpty()">
												<p class="m-0 p-0 small"
													style="white-space: normal; text-align: left; text-indent: 0; overflow-wrap: anywhere;">
													<s:property value="#rec.testo" />
												</p>
											</s:if>

											<s:else>
												<p class="m-0 p-0 small text-muted fst-italic">Nessun
													commento scritto.</p>
											</s:else>

										</div>

									</div>
								</article>

							</s:iterator>

						</div>

						<!-- Chiusura -->
						<div class="modal-footer">

							<button type="button" class="btn btn-secondary"
								data-bs-dismiss="modal">Chiudi</button>

						</div>

					</div>
				</div>

			</div>

		</s:if>

	</s:iterator>

	<!-- Modal ricerca avanzata -->
	<div class="modal fade" id="ricercaAvanzataModal" tabindex="-1"
		aria-labelledby="ricercaAvanzataLabel" aria-hidden="true">

		<div class="modal-dialog">
			<div class="modal-content">

				<div class="modal-header">

					<h5 class="modal-title" id="ricercaAvanzataLabel">Ricerca
						avanzata</h5>

					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Chiudi"></button>

				</div>

				<s:form action="Catalogo" namespace="/privato" method="get"
					theme="simple" id="ricercaAvanzataForm">

					<div class="modal-body">

						<div class="mb-3">
							<label for="modalTitolo" class="form-label">Titolo</label>
							<s:textfield name="titolo" id="modalTitolo"
								cssClass="form-control" placeholder="Titolo del libro" />
						</div>

						<div class="mb-3">
							<label for="modalAutore" class="form-label">Autore</label>
							<s:textfield name="nomeAutore" id="modalAutore"
								cssClass="form-control" placeholder="Nome o cognome" />
						</div>

						<div class="mb-3">
							<label for="modalCategoria" class="form-label">Categoria</label>
							<s:select name="idCategoria" id="modalCategoria" list="categorie"
								listKey="id" listValue="nome" headerKey=""
								headerValue="Tutte le categorie" cssClass="form-select" />
						</div>

						<div class="mb-3">
							<label for="modalLingua" class="form-label">Lingua</label>
							<s:select name="idLingua" id="modalLingua" list="lingue"
								listKey="id" listValue="code" headerKey=""
								headerValue="Tutte le lingue" cssClass="form-select" />
						</div>

						<p class="text-muted small mb-0">Tutti i campi sono
							facoltativi: compila solo quelli che ti servono.</p>
					</div>

					<div class="modal-footer">
						<a
							href="<s:url action='Catalogo' namespace='/' includeParams='none'/>"
							class="btn btn-outline-secondary">Reset</a>
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Chiudi</button>
						<button type="submit" class="btn btn-primary">Cerca</button>
					</div>

				</s:form>

			</div>
		</div>

	</div>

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