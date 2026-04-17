<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>

<html>
<body>
<h2>Credit Card Login</h2>

<html:form action="/login">
    Customer ID: <html:text property="customerId"/><br/>
    Password: <html:password property="password"/><br/>
    <html:submit value="Login"/>
</html:form>

</body>
</html>