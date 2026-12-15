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

<title>Gestione Libri | Biblioteca Digitale</title>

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

			<h1 class="masthead-heading text-uppercase mb-0">Gestione Libri</h1>

			<div class="divider-custom divider-light">

				<div class="divider-custom-line"></div>

				<div class="divider-custom-icon">
					<i class="fas fa-book"></i>
				</div>

				<div class="divider-custom-line"></div>

			</div>

			<p class="masthead-subheading font-weight-light mb-0">Da qui potrai gestire l'intero catalogo</p>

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

			<div class="mb-4 text-end">
				<button type="button" class="btn btn-success" data-bs-toggle="modal"
					data-bs-target="#aggiungiLibroModal">
					<i class="fas fa-plus me-1"></i> Aggiungi libro
				</button>
			</div>

			<!-- Ricerca per titolo -->
			<s:form action="GestioneLibri" namespace="/privato/segretario"
				method="get" theme="simple" cssClass="mb-4">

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
							href="<s:url action='GestioneLibri' namespace='/privato/segretario' includeParams='none'/>"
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

										</s:if>

										<s:else>
											<span class="badge bg-danger"> Non disponibile </span>
										</s:else>


										<s:if test="!libriConPrestitoInCorso.contains(#libro.id)">

											<s:form action="EliminaLibro" namespace="/privato/segretario"
												method="post" cssClass="mb-0" theme="simple">

												<s:hidden name="idLibro" value="%{#libro.id}" />

												<button type="submit"
													class="btn btn-sm btn-danger rounded-pill px-3"
													onclick="return confirm('Vuoi davvero eliminare questo libro?');">
													<i class="fas fa-trash me-1"></i> Elimina
												</button>

											</s:form>

										</s:if>

										<button type="button" class="btn btn-sm btn-primary"
											data-bs-toggle="modal"
											data-bs-target="#modificaLibroModal-<s:property value='#libro.id'/>">
											<i class="fas fa-pen me-1"></i> Modifica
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

	<s:iterator value="libri" var="libro">
		<div class="modal fade"
			id="modificaLibroModal-<s:property value='#libro.id'/>" tabindex="-1"
			aria-hidden="true">
			<div class="modal-dialog modal-dialog-centered modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h5 class="modal-title">Modifica libro</h5>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Chiudi"></button>
					</div>

					<s:form action="ModificaLibro" namespace="/privato/segretario"
						method="post" theme="simple">
						<div class="modal-body">
							<s:hidden name="idLibro" value="%{#libro.id}" />

							<!-- EDITABILI -->
							<div class="mb-3">
								<label class="form-label fw-bold">Titolo</label>
								<s:textfield name="titolo" value="%{#libro.titolo}"
									cssClass="form-control" maxlength="255" required="true" />
							</div>

							<div class="mb-3">
								<label class="form-label fw-bold">Descrizione</label>
								<s:textarea name="descrizione" value="%{#libro.descrizione}"
									rows="5" cssClass="form-control" />
							</div>

							<div class="row">
								<div class="col-md-6 mb-3">
									<label class="form-label fw-bold">Categoria</label>
									<s:select name="idCategoria" list="categorie" listKey="id"
										listValue="nome" value="%{#libro.categoria.id}"
										cssClass="form-select" />
								</div>
								<div class="col-md-6 mb-3">
									<label class="form-label fw-bold">Disponibilità</label>

									<s:select name="disponibilita"
										list="#{'true':'Disponibile','false':'Non disponibile'}"
										value="%{#libro.disponibilita}" cssClass="form-select"
										disabled="%{libriConPrestitoInCorso.contains(#libro.id)}" />

									<s:if test="libriConPrestitoInCorso.contains(#libro.id)">
										<div class="alert alert-warning mt-2 mb-0 small">
											<i class="fas fa-lock me-1"></i> La disponibilità non è
											modificabile: il libro è attualmente in prestito o ha una
											richiesta in elaborazione.
										</div>
									</s:if>
								</div>
							</div>

							<hr />
							<!-- FISSI (solo lettura, non inviati) -->
							<div class="row small text-muted">
								<div class="col-md-6 mb-2">
									<i class="fas fa-barcode"></i> ISBN:
									<s:property value="#libro.isbn" />
								</div>
								<div class="col-md-6 mb-2">
									<i class="fas fa-building"></i> Editore:
									<s:property value="#libro.editore.nome" />
								</div>
								<div class="col-md-6 mb-2">
									<i class="fas fa-globe"></i> Lingua:
									<s:property value="#libro.lingua.nome" />
								</div>
								<div class="col-md-6 mb-2">
									<i class="fas fa-book"></i> Pagine:
									<s:property value="#libro.numeroPagine" />
								</div>
								<div class="col-md-6 mb-2">
									<i class="fas fa-calendar"></i> Pubblicazione:
									<s:date name="#libro.dataPubblicazione" format="dd/MM/yyyy" />
								</div>
								<div class="col-md-6 mb-2">
									<i class="fas fa-pen"></i> Autori:
									<s:iterator value="#libro.autores" status="st">
										<s:property value="nome" />
										<s:property value="cognome" />
										<s:if test="!#st.last">, </s:if>
									</s:iterator>
								</div>
							</div>
						</div>

						<div class="modal-footer">
							<button type="button" class="btn btn-secondary"
								data-bs-dismiss="modal">Annulla</button>
							<button type="submit" class="btn btn-primary">
								<i class="fas fa-save me-1"></i> Salva
							</button>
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

										<!-- Destra: commento e pulsante elimina -->
										<div class="col-sm-8 text-start">

											<div
												class="d-flex justify-content-between align-items-start gap-2">

												<div class="flex-grow-1">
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

												<s:form action="EliminaRecensione"
													namespace="/privato/segretario" method="post"
													theme="simple" cssClass="mb-0">

													<s:hidden name="idRecensione" value="%{#rec.id}" />

													<button type="submit"
														class="btn btn-sm btn-outline-danger rounded-circle"
														title="Elimina recensione"
														onclick="return confirm('Vuoi davvero eliminare questa recensione?');">
														<i class="fas fa-trash"></i>
													</button>

												</s:form>

											</div>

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

				<s:form action="GestioneLibri" namespace="/privato/segretario"
					method="get" theme="simple" id="ricercaAvanzataForm">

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
							href="<s:url action='GestioneLibri' namespace='/privato/segretario' includeParams='none'/>"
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

	<div class="modal fade" id="aggiungiLibroModal" tabindex="-1"
		aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered modal-lg">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title">Aggiungi libro</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Chiudi"></button>
				</div>

				<s:form action="AggiungiLibro" namespace="/privato/segretario"
					method="post" theme="simple">
					<div class="modal-body">

						<div class="mb-3">
							<label class="form-label fw-bold">Titolo</label>
							<s:textfield name="libro.titolo" cssClass="form-control"
								maxlength="255" required="true" />
							<s:fielderror fieldName="libro.titolo"
								cssClass="text-danger small" />
						</div>

						<div class="row">
							<div class="col-md-6 mb-3">
								<label class="form-label fw-bold">ISBN</label>
								<s:textfield name="libro.isbn" cssClass="form-control"
									maxlength="13" required="true" />
								<s:fielderror fieldName="libro.isbn"
									cssClass="text-danger small" />
							</div>

							<div class="col-md-6 mb-3">
								<label class="form-label fw-bold">Data pubblicazione</label>
								<s:textfield name="dataPubblicazione" type="date"
									cssClass="form-control" required="true" />
								<s:fielderror fieldName="dataPubblicazione"
									cssClass="text-danger small" />
							</div>
						</div>

						<div class="mb-3">
							<label class="form-label fw-bold">Descrizione</label>
							<s:textarea name="libro.descrizione" rows="4"
								cssClass="form-control" />
						</div>

						<div class="row">
							<div class="col-md-4 mb-3">
								<label class="form-label fw-bold">Categoria</label>
								<s:select name="idCategoria" list="categorie" listKey="id"
									listValue="nome" headerKey="" headerValue="Seleziona..."
									cssClass="form-select" />
								<s:fielderror fieldName="idCategoria"
									cssClass="text-danger small" />
							</div>

							<div class="col-md-4 mb-3">
								<label class="form-label fw-bold">Lingua</label>
								<s:select name="idLingua" list="lingue" listKey="id"
									listValue="nome" headerKey="" headerValue="Seleziona..."
									cssClass="form-select" />
								<s:fielderror fieldName="idLingua" cssClass="text-danger small" />
							</div>

							<div class="col-md-4 mb-3">
								<label class="form-label fw-bold">Editore</label>
								<s:select name="idEditore" list="editori" listKey="id"
									listValue="nome" headerKey="" headerValue="Seleziona..."
									cssClass="form-select" />
								<s:fielderror fieldName="idEditore" cssClass="text-danger small" />
							</div>
						</div>

						<div class="row">
							<div class="col-md-4 mb-3">
								<label class="form-label fw-bold">Pagine</label>
								<s:textfield name="libro.numeroPagine" type="number" min="1"
									cssClass="form-control" />
							</div>

							<div class="col-md-8 mb-3">
								<label class="form-label fw-bold">Autori</label>

								<s:select name="idAutori" list="autori" listKey="id"
									listValue="nome + ' ' + cognome" multiple="true" size="5"
									cssClass="form-select" />

								<div class="form-text">Ctrl/Cmd + clic per selezionarne
									più di uno.</div>
							</div>
						</div>

						<hr />

						<div class="form-check form-switch mb-3">
							<input class="form-check-input" type="checkbox"
								id="mostraNuovoAutore" /> <label
								class="form-check-label fw-bold" for="mostraNuovoAutore">
								Aggiungi un nuovo autore </label>
						</div>

						<div id="nuovoAutoreSection"
							class="d-none border rounded p-3 bg-light">

							<p class="text-muted small mb-3">Compila questi campi solo se
								l’autore non è presente nell’elenco.</p>

							<div class="row">
								<div class="col-md-6 mb-2">
									<label class="form-label small">Nome</label>
									<s:textfield name="nuovoAutoreNome" id="nuovoAutoreNome"
										cssClass="form-control" maxlength="50" />
								</div>

								<div class="col-md-6 mb-2">
									<label class="form-label small">Cognome</label>
									<s:textfield name="nuovoAutoreCognome" id="nuovoAutoreCognome"
										cssClass="form-control" maxlength="50" />
								</div>

								<div class="col-md-4 mb-2">
									<label class="form-label small">Data di nascita</label>
									<s:textfield name="nuovoAutoreDataNascita"
										id="nuovoAutoreDataNascita" type="date"
										cssClass="form-control" />
								</div>
							</div>

							<div class="mb-2">
								<label class="form-label small">Biografia</label>
								<s:textarea name="nuovoAutoreBiografia"
									id="nuovoAutoreBiografia" rows="3" cssClass="form-control" />
							</div>

						</div>

					</div>

					<div class="modal-footer">
						<button type="button" class="btn btn-secondary"
							data-bs-dismiss="modal">Annulla</button>
						<button type="submit" class="btn btn-success">
							<i class="fas fa-save me-1"></i> Salva
						</button>
					</div>
				</s:form>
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

	<!-- Toggle campi nuovo autore -->
	<script>
		document
				.addEventListener(
						'DOMContentLoaded',
						function() {

							const toggleNuovoAutore = document
									.getElementById('mostraNuovoAutore');
							const sezioneNuovoAutore = document
									.getElementById('nuovoAutoreSection');

							if (toggleNuovoAutore && sezioneNuovoAutore) {

								toggleNuovoAutore
										.addEventListener(
												'change',
												function() {

													if (this.checked) {
														sezioneNuovoAutore.classList
																.remove('d-none');
													} else {
														sezioneNuovoAutore.classList
																.add('d-none');

														document
																.getElementById('nuovoAutoreNome').value = '';
														document
																.getElementById('nuovoAutoreCognome').value = '';
														document
																.getElementById('nuovoAutoreDataNascita').value = '';
														document
																.getElementById('nuovoAutoreBiografia').value = '';
													}
												});
							}
						});
	</script>

</body>
</html>