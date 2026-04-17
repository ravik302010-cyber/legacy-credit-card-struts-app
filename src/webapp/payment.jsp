<%@ taglib uri="http://struts.apache.org/tags-html" prefix="html" %>

<html>
<body>
<h2>Make Payment</h2>

<html:form action="/payment">
    Amount: <html:text property="amount"/><br/>
    <html:submit value="Pay Now"/>
</html:form>

</body>
</html>