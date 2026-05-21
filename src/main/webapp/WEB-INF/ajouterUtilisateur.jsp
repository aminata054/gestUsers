<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%String PAGE_TITLE= "Ajouter un utilisateur"; %>
<%@include file="inc/header.jsp" %>

<section>


<h2>Ajouter un utilisateur</h2>

<form action="add" method="post">

    <label>Nom :</label>
    <input type="text" name="nom" required>

    <label>Prénom :</label>
    <input type="text" name="prenom" required>

    <label>Login :</label>
    <input type="text" name="login" required>

    <label>Mot de passe :</label>
    <input type="password" name="password" required>

    <button type="submit">Ajouter</button>

</form>

<a class="back-link" href="users">Voir la liste des utilisateurs</a>

</section>

<%@include file="inc/footer.jsp" %>


