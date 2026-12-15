<%@ taglib prefix="s" uri="/struts-tags"%>

<nav
	class="navbar navbar-expand-lg bg-secondary text-uppercase fixed-top"
	id="mainNav">
	<div class="container">
		<a class="navbar-brand p-0"
			href="<s:url action='HomePrivato' namespace='/privato' includeParams='none'/>">
			<img src="${pageContext.request.contextPath}/assets/img/favicon-96x96.png"
			alt="Logo" style="height: 60px; width: auto;">
		</a>
		<button
			class="navbar-toggler text-uppercase font-weight-bold bg-primary text-white rounded"
			type="button" data-bs-toggle="collapse"
			data-bs-target="#navbarResponsive" aria-controls="navbarResponsive"
			aria-expanded="false" aria-label="Toggle navigation">
			Menu <i class="fas fa-bars"></i>
		</button>

		<div class="collapse navbar-collapse" id="navbarResponsive">
			<ul class="navbar-nav ms-auto">
				<li class="nav-item mx-0 mx-lg-1"><a
					class="nav-link py-3 px-0 px-lg-3 rounded"
					href="<s:url action='HomePrivato' namespace='/privato' includeParams='none'/>">
						Home </a></li>

				<li class="nav-item mx-0 mx-lg-1"><a
					class="nav-link py-3 px-0 px-lg-3 rounded"
					href="<s:url action='Catalogo' namespace='/privato' includeParams='none'/>">
						Catalogo </a></li>

				<li class="nav-item mx-0 mx-lg-1"><a
					class="nav-link py-3 px-0 px-lg-3 rounded"
					href="<s:url action='MioProfilo' namespace='/privato' includeParams='none'/>">
						Profilo </a></li>

				<li class="nav-item mx-0 mx-lg-1"><a
					class="nav-link py-3 px-0 px-lg-3 rounded"
					href="<s:url action='Logout' namespace='/privato' includeParams='none'/>">
						Logout </a></li>
			</ul>
		</div>
	</div>
</nav>