<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="beans.Utilisateur"%>

<%String PAGE_TITLE= "Modifier un utilisateur"; %>
<%@include file="inc/header.jsp" %>


<section>
<h1>Modification d'un utilisateur</h1>

<%
    Utilisateur u = (Utilisateur) request.getAttribute("utilisateur");
%>

<form action="" method="post">
	<input type="hidden" name="id" value="<%= u.getId() %>">

    <label>Nom :</label>
    <input type="text" name="nom" value="<%= u.getNom() %>" required>

    <label>Prénom :</label>
    <input type="text" name="prenom" value="<%= u.getPrenom() %>" required>

    <label>Login :</label>
    <input type="text" name="login" value="<%= u.getLogin() %>" required>

    <label>Mot de passe :</label>
    <input type="password" name="password" value="<%= u.getPassword() %>" required>

    <input type="submit" value="Modifier">
</form>

<a class="back-link" href="users">Retour à la liste</a>

</section>

<%@include file="inc/footer.jsp" %>
