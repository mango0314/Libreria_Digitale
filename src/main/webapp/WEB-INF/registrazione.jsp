<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="utf-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />
<meta name="description" content="Registrazione a Biblioteca Digitale" />
<meta name="author" content="" />
<title>Registrati - Biblioteca Digitale</title>
<!-- Favicon-->
<link rel="icon" type="image/x-icon" href="assets/favicon.ico" />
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
</head>

<body id="page-top">
	<!-- Navigation-->
	<%@ include file="/WEB-INF/frame_navigation.jsp"%>

	<!-- Masthead-->
	<header class="masthead bg-primary text-white text-center"
		style="margin-top: 80px; padding-top: 40px; padding-bottom: 40px;">
		<div class="container">
			<h1 class="masthead-heading text-uppercase mb-0">Registrati</h1>
			<div class="divider-custom divider-light">
				<div class="divider-custom-line"></div>
				<div class="divider-custom-icon">
					<i class="fas fa-user-plus"></i>
				</div>
				<div class="divider-custom-line"></div>
			</div>
			<p class="masthead-subheading font-weight-light mb-0">Crea il tuo
				account per accedere alla biblioteca</p>
		</div>
	</header>

	<!-- Registrazione Section-->
	<section class="page-section" id="registrazione">
		<div class="container">
			<div class="row justify-content-center">
				<div class="col-lg-6 col-md-8">
					<div class="card shadow-lg">
						<div class="card-body p-5">

							<!-- Messaggi di errore -->
							<s:if test="hasActionErrors()">
								<div class="alert alert-danger alert-dismissible fade show"
									role="alert">
									<s:actionerror />
									<button type="button" class="btn-close" data-bs-dismiss="alert"
										aria-label="Close"></button>
								</div>
							</s:if>

							<s:if test="hasFieldErrors()">
								<div class="alert alert-danger alert-dismissible fade show"
									role="alert">
									<s:fielderror />
									<button type="button" class="btn-close" data-bs-dismiss="alert"
										aria-label="Close"></button>
								</div>
							</s:if>

							<!-- Messaggio di successo -->
							<s:if test="hasActionMessages()">
								<div class="alert alert-success alert-dismissible fade show"
									role="alert">
									<s:actionmessage />
									<br /> <a href="RichiediLogin">Accedi ora</a>
									<button type="button" class="btn-close" data-bs-dismiss="alert"
										aria-label="Close"></button>
								</div>
							</s:if>

							<!-- Form di registrazione -->
							<s:form action="Registrazione" method="post" theme="simple">

								<div class="mb-3">
									<label for="utente.nome" class="form-label">Nome *</label>
									<s:textfield name="utente.nome" id="utente.nome"
										cssClass="form-control" maxlength="255" />
									<s:fielderror fieldName="utente.nome"
										cssClass="text-danger small" />
								</div>

								<div class="mb-3">
									<label for="utente.cognome" class="form-label">Cognome
										*</label>
									<s:textfield name="utente.cognome" id="utente.cognome"
										cssClass="form-control" maxlength="255" />
									<s:fielderror fieldName="utente.cognome"
										cssClass="text-danger small" />
								</div>

								<div class="mb-3">
									<label for="utente.dataNascita" class="form-label">Data
										di nascita *</label>
									<s:textfield name="utente.dataNascita" id="utente.dataNascita"
										cssClass="form-control" placeholder="gg/mm/aaaa"
										oninput="formatDate(this)" />
									<s:fielderror fieldName="utente.dataNascita"
										cssClass="text-danger small" />
								</div>

								<div class="mb-3">
									<label for="utente.telefono" class="form-label">Telefono
										*</label>
									<s:textfield name="utente.telefono" id="utente.telefono"
										cssClass="form-control" maxlength="30"
										placeholder="333 1234567" inputmode="tel" />
									<s:fielderror fieldName="utente.telefono"
										cssClass="text-danger small" />
								</div>

								<div class="mb-3">
									<label for="utente.email" class="form-label">Email *</label>
									<s:textfield name="utente.email" id="utente.email"
										cssClass="form-control" maxlength="255" />
									<s:fielderror fieldName="utente.email"
										cssClass="text-danger small" />
								</div>

								<div class="mb-3">
									<label for="utente.password" class="form-label">Password
										*</label>
									<s:password name="utente.password" id="utente.password"
										cssClass="form-control" maxlength="255" />
									<small class="text-muted">Minimo 6 caratteri, con
										maiuscola, minuscola e numero</small>
									<s:fielderror fieldName="utente.password"
										cssClass="text-danger small" />
								</div>

								<div class="mb-3">
									<label for="passwordConferma" class="form-label">Conferma
										Password *</label>
									<s:password name="passwordConferma" id="passwordConferma"
										cssClass="form-control" maxlength="255" />
									<s:fielderror fieldName="passwordConferma"
										cssClass="text-danger small" />
								</div>

								<div class="d-grid gap-2 mb-3">
									<s:submit value="Registrati" cssClass="btn btn-primary btn-lg" />
								</div>

								<p class="text-center text-muted">
									Hai già un account?
									<s:a action="ShowLogin" cssClass="text-decoration-none">
                                    Accedi qui
                                </s:a>
								</p>

							</s:form>

						</div>
					</div>
				</div>
			</div>
		</div>
	</section>

	<%@ include file="/WEB-INF/footer.html"%>

	<!-- Bootstrap core JS-->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>