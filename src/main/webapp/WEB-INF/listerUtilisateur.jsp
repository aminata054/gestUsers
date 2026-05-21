<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="beans.Utilisateur" %>

<%String PAGE_TITLE= "Liste des utilisateurs"; %>
<%@include file="inc/header.jsp" %>

<section>
	<h2 style="text-align:center; margin-top:20px;">Liste des utilisateurs</h2>
	
	<table border="1" cellpadding="8">
	    <tr>
	        <th>ID</th>
	        <th>Nom</th>
	        <th>Prénom</th>
	        <th>Login</th>
	        <th>Action</th>
	    </tr>
	
	<%
	    List<Utilisateur> liste = (List<Utilisateur>) request.getAttribute("utilisateurs");
	    if (liste != null) {
	        for (Utilisateur u : liste) {
	%>
	        <tr>
	            <td><%= u.getId() %></td>
	            <td><%= u.getNom() %></td>
	            <td><%= u.getPrenom() %></td>
	            <td><%= u.getLogin() %></td>
	             <td>
	             <a href="update?id=<%= u.getId() %>" >Modifier</a>
	             
	    			<a href="del?id=<%= u.getId() %>"
	       				onclick="return confirm('Confirmer la suppression ?');">
	       				Supprimer
	    			</a>
				</td>
	        </tr>
	<%
	        }
	    }
	%>
	
	</table>
</section>
<%@include file="inc/footer.jsp" %>

