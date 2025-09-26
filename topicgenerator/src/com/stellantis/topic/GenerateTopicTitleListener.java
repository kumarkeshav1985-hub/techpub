package com.stellantis.topic;

import java.io.File;

import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GenerateTopicTitleListener implements ActionListener {

    private File topicFile;

    public GenerateTopicTitleListener(File topicFile) {
        this.topicFile = topicFile;
    }

    public void actionPerformed(ActionEvent event) {
        try {
            // Step 1: Define XML and XSLT file paths
            File xmlFile = topicFile;
            File xsltFile = new File("topic-stylesheet.xslt");
            File outputFile = new File("output.xml");

            // Step 2: Create Source objects
            Source xmlSource = new StreamSource(xmlFile);
            Source xsltSource = new StreamSource(xsltFile);

            // Step 3: Create a TransformerFactory

            TransformerFactory xslfactory = TransformerFactory.newInstance(
                    "net.sf.saxon.TransformerFactoryImpl",
                    GenerateTopicTitleListener.class.getClassLoader());

            // Step 4: Create a Transformer for the stylesheet
            Transformer xsltransformer = xslfactory.newTransformer(xsltSource);

            // Step 5: Perform the transformation
            Result result = new StreamResult(outputFile);
            xsltransformer.transform(xmlSource, result);

            // log_view_panel.append("\n"+"Topic titles generated successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
