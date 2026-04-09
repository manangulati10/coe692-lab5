<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="javax.xml.parsers.*"%>
<%@page import="org.w3c.dom.*"%>
<%@page import="java.io.*"%>
<%@page import="org.xml.sax.InputSource"%>

<!DOCTYPE html>
<html>
<head>
    <title>Max Apartments | Parcel Status</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #ffffff;
            color: #000000;
        }
        .container {
            width: 700px;
            margin: 80px auto;
            border: 1px solid #000;
            padding: 20px;
        }
        h2 { text-align: center; }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }
        th, td {
            border: 1px solid #000;
            padding: 8px;
            text-align: center;
        }
        th { background-color: #f0f0f0; }
        .logout {
            text-align: right;
            margin-bottom: 10px;
        }
        .logout input[type="submit"] {
            background-color: #000000;
            color: #ffffff;
            border: 1px solid #000000;
            padding: 6px 14px;
            cursor: pointer;
            font-size: 13px;
        }
    </style>
</head>
<body>
<div class="container">

    <div class="logout">
        <form action="LogoutServlet" method="get">
            <input type="submit" value="Logout">
        </form>
    </div>

    <h2>Parcel Status</h2>
    <p style="text-align:center;">Welcome, <%= request.getAttribute("userId") %></p>

    <table>
        <tr>
            <th>Company Name</th>
            <th>Date Received</th>
            <th>Time Received</th>
        </tr>

        <%
            String xml = (String) request.getAttribute("parcelsXML");
            if (xml != null && !xml.isEmpty()) {
                try {
                    DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                    DocumentBuilder builder = factory.newDocumentBuilder();
                    Document doc = builder.parse(new InputSource(new StringReader(xml)));
                    NodeList parcels = doc.getElementsByTagName("parcel");

                    if (parcels.getLength() == 0) {
        %>
                        <tr><td colspan="3">No parcels found.</td></tr>
        <%
                    } else {
                        for (int i = 0; i < parcels.getLength(); i++) {
                            Element parcel = (Element) parcels.item(i);
                            String company = parcel.getElementsByTagName("companyName").item(0).getTextContent();
                            String date = parcel.getElementsByTagName("dateReceived").item(0).getTextContent();
                            String time = parcel.getElementsByTagName("timeReceived").item(0).getTextContent();
        %>
                        <tr>
                            <td><%= company %></td>
                            <td><%= date %></td>
                            <td><%= time %></td>
                        </tr>
        <%
                        }
                    }
                } catch (Exception e) {
        %>
                    <tr><td colspan="3">Error loading parcels.</td></tr>
        <%
                }
            } else {
        %>
                <tr><td colspan="3">No parcels found.</td></tr>
        <%
            }
        %>
    </table>
</div>
</body>
</html>