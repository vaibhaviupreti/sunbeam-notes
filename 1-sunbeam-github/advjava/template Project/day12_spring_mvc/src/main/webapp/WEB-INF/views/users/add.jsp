<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<h2>Add User</h2>

<form:form method="post" action="save" modelAttribute="user">

    First Name:
    <form:input path="firstName"/>
    <br/>

    Last Name:
    <form:input path="lastName"/>
    <br/>

    Email:
    <form:input path="email"/>
    <br/>

    Password:
    <form:password path="password"/>
    <br/>

    Date of Birth:
    <form:input path="dob" type="date"/>
    <br/>

    Registration Amount:
    <form:input path="regAmount"/>
    <br/>

    Phone:
    <form:input path="phone"/>
    <br/>

    <input type="submit" value="Save User"/>

</form:form>
