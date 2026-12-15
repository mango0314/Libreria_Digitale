<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>

<!DOCTYPE html>
<html lang="it">
<head>
<meta charset="UTF-8" />
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no" />
<meta name="description"
	content="Le tue recensioni nella Biblioteca Digitale." />

<title>Mie Recensioni | Biblioteca Digitale</title>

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

	<%@ include file="/WEB-INF/privato/frame_navigation_privato.jsp"%>

	<header class="masthead bg-primary text-white text-center"
		style="margin-top: 80px; padding-top: 40px; padding-bottom: 40px;">
		<div class="container">
			<h1 class="masthead-heading text-uppercase mb-0">Mie recensioni</h1>
			<div class="divider-custom divider-light">
				<div class="divider-custom-line"></div>
				<div class="divider-custom-icon">
					<i class="fas fa-star"></i>
				</div>
				<div class="divider-custom-line"></div>
			</div>
			<p class="masthead-subheading font-weight-light mb-0">Rileggi le
				tue recensioni</p>
		</div>
	</header>

	<section class="page-section" id="recensioni">
		<div class="container">

			<s:if test="hasActionErrors()">
				<div class="alert alert-danger" role="alert">
					<s:actionerror />
				</div>
			</s:if>
			<s:fielderror />

			<s:if test="recensioni != null && !recensioni.isEmpty()">
				<div class="row justify-content-center">
					<s:iterator value="recensioni" var="recensione">
						<div class="col-12 col-lg-10 mb-4">
							<div class="card shadow-sm border-0 rounded-4">
								<div class="card-body p-4">



									<div
										class="d-flex flex-wrap justify-content-between align-items-start mb-3">
										<div>
											<h4 class="mb-1">
												<i class="fas fa-book me-2 text-primary"></i>
												<s:property value="#recensione.libro.titolo" />
											</h4>
										</div>

										<div class="fs-5" style="color: #f5b301;"
											title="<s:property value='#recensione.stelle'/> / 5">
											<s:iterator value="{1,2,3,4,5}" var="i">
												<s:if test="#recensione.stelle >= #i">
													<i class="fas fa-star"></i>
												</s:if>
												<s:else>
													<i class="far fa-star"></i>
												</s:else>
											</s:iterator>
										</div>
									</div>

									<div class="p-3 bg-light rounded-3 mb-3">
										<small class="text-muted d-block">Recensione</small>
										<p class="mb-0"
											style="white-space: pre-wrap; overflow-wrap: anywhere;">
											<s:property value="#recensione.testo" />
										</p>
									</div>

									<small class="text-muted"> <i
										class="far fa-calendar me-1"></i> <s:date
											name="#recensione.dataRecensione" format="dd/MM/yyyy" />
									</small>

									<div class="d-flex justify-content-end mt-3">
										<s:form action="EliminaRecensione" method="post"
											cssClass="mb-0">
											<s:hidden name="idRecensione" value="%{#recensione.id}" />

											<s:submit cssClass="btn btn-sm btn-danger rounded-pill px-3"
												onclick="return confirm('Vuoi davvero eliminare questa recensione?');">
												<i class="fas fa-trash me-1"></i> Elimina
        </s:submit>
										</s:form>
									</div>

								</div>
							</div>
						</div>
					</s:iterator>
				</div>
			</s:if>

			<s:elseif test="!hasActionErrors()">
				<div class="alert alert-info text-center" role="alert">Non hai
					ancora scritto recensioni.</div>
			</s:elseif>

		</div>
	</section>

	<%@ include file="/WEB-INF/footer.html"%>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>
	<script src="${pageContext.request.contextPath}/js/scripts.js"></script>
</body>
</html>