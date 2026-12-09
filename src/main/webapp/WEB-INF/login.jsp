<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="it">
    <head>
        <meta charset="utf-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Biblioteca Digitale</title>

        <!-- Favicon -->
        <link rel="icon" type="image/x-icon" href="assets/favicon.ico" />

        <!-- Font Awesome icons (free version) -->
        <script src="https://use.fontawesome.com/releases/v6.3.0/js/all.js" crossorigin="anonymous"></script>

        <!-- Google fonts -->
        <link href="https://fonts.googleapis.com/css?family=Montserrat:400,700" rel="stylesheet" type="text/css" />
        <link href="https://fonts.googleapis.com/css?family=Lato:400,700,400italic,700italic" rel="stylesheet" type="text/css" />

        <!-- Core theme CSS (includes Bootstrap) -->
        <link href="css/styles.css" rel="stylesheet" />
    </head>

    <body id="page-top">

        <!-- Navigation -->
        <%@ include file="frame_navigation.jsp" %>

        <!-- Accesso -->
        <section class="page-section" id="accedi" style="margin-top: 120px;">
            <div class="container">

                <!-- Accesso: intestazione -->
                <h2 class="page-section-heading text-center text-uppercase text-secondary mb-0">
                    Accedi
                </h2>

                <!-- Icon Divider -->
                <div class="divider-custom">
                    <div class="divider-custom-line"></div>
                    <div class="divider-custom-icon">
                        <i class="fas fa-star"></i>
                    </div>
                    <div class="divider-custom-line"></div>
                </div>

                <!-- Messaggi di errore Struts -->
                <div class="row justify-content-center">
                    <div class="col-lg-8 col-xl-7">
                        <s:actionerror cssClass="alert alert-danger" />
                    </div>
                </div>

                <!-- Accesso: form -->
                <div class="row justify-content-center">
                    <div class="col-lg-8 col-xl-7">

                        <s:form action="Login" method="post" theme="simple">

                            <!-- Email -->
                            <div class="form-floating mb-3">
                                <s:textfield
                                    name="email"
                                    id="email"
                                    cssClass="form-control"
                                    placeholder="name@example.com"
                                    type="email"
                                    required="required" />
                                <label for="email">Email</label>
                            </div>

                            <!-- Password -->
                            <div class="form-floating mb-3">
                                <s:password
                                    name="password"
                                    id="password"
                                    cssClass="form-control"
                                    placeholder="Password"
                                    required="required" />
                                <label for="password">Password</label>
                            </div>

                            <!-- Pulsante di invio -->
                            <div class="text-center">
                                <s:submit
                                    value="Accedi"
                                    cssClass="btn btn-primary btn-xl" />
                            </div>

                        </s:form>

                        <!-- Link alla registrazione -->
                        <div class="text-center mt-3">
                            <p class="mb-0">
                                Non hai ancora un account?
                                <s:a action="ShowRegistrazione" cssClass="text-decoration-none">
                                    Registrati
                                </s:a>
                            </p>
                        </div>

                    </div>
                </div>

            </div>
        </section>

        <%@ include file="footer.html" %>

        <!-- Bootstrap core JS -->
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/js/bootstrap.bundle.min.js"></script>

        <!-- Core theme JS -->
        <script src="js/scripts.js"></script>
    </body>
</html>