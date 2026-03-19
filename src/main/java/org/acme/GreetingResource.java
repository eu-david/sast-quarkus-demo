package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPathExpressionException;
import org.jboss.resteasy.reactive.RestQuery;
import org.jboss.resteasy.reactive.RestResponse;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

@Path("/hello")
public class GreetingResource {

    JavaSast test = new JavaSast();

    @GET
    public NodeList hello(@RestQuery("value") String value)
        throws IOException, XPathExpressionException, ParserConfigurationException {
        DocumentBuilderFactory docFactory =
            DocumentBuilderFactory.newInstance();
        DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
        Document doc = docBuilder.newDocument();

        String expression = "/users/user[@name='" + value;

        return test.potentialXpathInjection(expression, doc);
    }

    @GET
    @Path("/1")
    public Object hello1(@RestQuery("value") String value)
        throws IOException, XPathExpressionException, ParserConfigurationException {
        URL url = new URL(value);

        return test.uRLConnectionServerSideRequestForgery(url);
    }

    @GET
    @Path("/2")
    public Object hello2(@RestQuery("value") String value)
        throws IOException, URISyntaxException {
        URI uri = new URI(value);
        return RestResponse.seeOther(uri);
    }

    @GET
    @Path("/3")
    public Object hello3(@RestQuery("value") String value)
        throws IOException, URISyntaxException {
        return test.unvalidatedRedirect(value);
    }
}
