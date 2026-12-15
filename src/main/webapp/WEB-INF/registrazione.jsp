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

	<s:i18n name="it.unirc.pwm.biblioteca.action.Registrazione">
		<!-- Masthead-->
		<header class="masthead bg-primary text-white text-center"
			style="margin-top: 80px; padding-top: 40px; padding-bottom: 40px;">
			<div class="container">
				<h1 class="masthead-heading text-uppercase mb-0">
					<s:text name="title.registration" />
				</h1>
				<div class="divider-custom divider-light">
					<div class="divider-custom-line"></div>
					<div class="divider-custom-icon">
						<i class="fas fa-user-plus"></i>
					</div>
					<div class="divider-custom-line"></div>
				</div>
				<p class="masthead-subheading font-weight-light mb-0">
					<s:text name="title.descrizione" />
				</p>
			</div>
		</header>

		<!-- Registrazione Section-->
		<section class="page-section" id="registrazione">
			<div class="container">
				<div class="row justify-content-center">
					<div class="col-lg-6 col-md-8">
						<div class="card shadow-lg">
							<div class="card-body p-5">

								<!-- Selettore lingua IT / EN -->
								<div class="d-flex justify-content-end gap-2 mb-3">
									<s:url var="urlIt" action="ShowRegistrazione">
										<s:param name="request_locale">it</s:param>
									</s:url>
									<s:url var="urlEn" action="ShowRegistrazione">
										<s:param name="request_locale">en</s:param>
									</s:url>
									<a href="${urlIt}" class="btn btn-sm btn-outline-secondary">IT</a>
									<a href="${urlEn}" class="btn btn-sm btn-outline-secondary">EN</a>
								</div>

								<!-- Messaggi di errore -->
								<s:if test="hasActionErrors()">
									<div class="alert alert-danger alert-dismissible fade show"
										role="alert">
										<s:actionerror />
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</s:if>

								<s:if test="hasFieldErrors()">
									<div class="alert alert-danger alert-dismissible fade show"
										role="alert">
										<s:fielderror />
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</s:if>

								<!-- Messaggio di successo -->
								<s:if test="hasActionMessages()">
									<div class="alert alert-success alert-dismissible fade show"
										role="alert">
										<s:actionmessage />
										<br /> <a href="RichiediLogin">Accedi ora</a>
										<button type="button" class="btn-close"
											data-bs-dismiss="alert" aria-label="Close"></button>
									</div>
								</s:if>

								<!-- Form di registrazione -->
								<s:form action="Registrazione" method="post" theme="simple">
									<div class="mb-3">
										<label for="nome" class="form-label"> <s:text
												name="label.nome" /> *
										</label>
										<s:textfield name="nome" id="nome" cssClass="form-control"
											maxlength="255" />
										<s:fielderror fieldName="nome" cssClass="text-danger small" />
									</div>

									<div class="mb-3">
										<label for="cognome" class="form-label"> <s:text
												name="label.cognome" /> *
										</label>
										<s:textfield name="cognome" id="cognome"
											cssClass="form-control" maxlength="255" />
										<s:fielderror fieldName="cognome" cssClass="text-danger small" />
									</div>

									<div class="mb-3">
										<label for="dataNascita" class="form-label"> <s:text
												name="label.dataNascita" /> *
										</label>
										<s:textfield name="dataNascita" id="dataNascita"
											cssClass="form-control" placeholder="gg/mm/aaaa"
											oninput="formatDate(this)" />
										<s:fielderror fieldName="dataNascita"
											cssClass="text-danger small" />
									</div>

									<div class="mb-3">
										<label for="telefono" class="form-label"> <s:text
												name="label.telefono" /> 
										</label>
										<s:textfield name="telefono" id="telefono"
											cssClass="form-control" maxlength="30"
											placeholder="333 1234567" inputmode="tel" />
										<s:fielderror fieldName="telefono"
											cssClass="text-danger small" />
									</div>

									<div class="mb-3">
										<label for="email" class="form-label"> <s:text
												name="label.email" /> *
										</label>
										<s:textfield name="email" id="email" cssClass="form-control"
											maxlength="255" />
										<s:fielderror fieldName="email" cssClass="text-danger small" />
									</div>

									<div class="mb-3">
										<label for="password" class="form-label"> <s:text
												name="label.password" /> *
										</label>
										<s:password name="password" id="password"
											cssClass="form-control" maxlength="255" />
										<small class="text-muted"><s:text name="password.hint" /></small>
										<s:fielderror fieldName="password"
											cssClass="text-danger small" />
									</div>

									<div class="mb-3">
										<label for="passwordConferma" class="form-label"> <s:text
												name="label.passwordConferma" /> *
										</label>
										<s:password name="passwordConferma" id="passwordConferma"
											cssClass="form-control" maxlength="255" />
										<s:fielderror fieldName="passwordConferma"
											cssClass="text-danger small" />
									</div>

									<div class="d-grid gap-2 mb-3">
										<button type="submit" class="btn btn-primary btn-lg">
											<s:text name="label.registration" />
										</button>
									</div>

									<p class="text-center text-muted">
										<s:text name="label.haiGiaAccount" />
										<s:a action="ShowLogin" cssClass="text-decoration-none">
											<s:text name="label.accediQui" />
										</s:a>
									</p>
								</s:form>

							</div>
						</div>
					</div>
				</div>
			</div>
		</section>
	</s:i18n>

	<%@ include file="/WEB-INF/footer.html"%>
	<!-- Bootstrap core JS-->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
