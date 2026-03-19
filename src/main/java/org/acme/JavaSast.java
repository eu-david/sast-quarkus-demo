package org.acme;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.jboss.resteasy.reactive.RestResponse;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

public class JavaSast {

    public NodeList potentialXpathInjection(
        String nodePath,
        Document xmlDocument
    ) throws XPathExpressionException {
        XPath xpath = XPathFactory.newInstance().newXPath();
        return (NodeList) xpath.evaluate(
            nodePath,
            xmlDocument,
            XPathConstants.NODESET
        );
    }

    public Object uRLConnectionServerSideRequestForgery(URL url)
        throws IOException {
        return url.openConnection().getContent();
    }

    public Object unvalidatedRedirect(String redirectUrl)
        throws IOException, URISyntaxException {
        URI uri = new URI(redirectUrl);
        return RestResponse.seeOther(uri);
    }
}
