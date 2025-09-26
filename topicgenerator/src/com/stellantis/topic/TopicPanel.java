package com.stellantis.topic;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileReader;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.opencsv.CSVReader;
import java.io.File;
import java.io.FileInputStream;

import javax.xml.parsers.DocumentBuilder;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class TopicPanel extends JPanel {
    private JTextField csv_text_field;
    private JTextArea log_view_panel;
    private String csvParentDir;
    private JComboBox<String> comboBox;

    public TopicPanel() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(4, 0, 5, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton loading_button = new JButton("Loading");
        loading_button.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(null);
            if (result == JFileChooser.APPROVE_OPTION) {
                csvParentDir = fileChooser.getSelectedFile().getParentFile().getAbsolutePath();
                csv_text_field.setText(fileChooser.getSelectedFile().getAbsolutePath());
            }
        });

        add(loading_button, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(4, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        csv_text_field = new JTextField(60);
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        csv_text_field.setBorder(border);
        add(csv_text_field, gbc);

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(0, 8, 0, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] lang = { "en-US", "pt-BR", "fr-FR", "es-AR" };

        comboBox = new JComboBox<>(lang);
        add(comboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.insets = new Insets(0, 0, 0, 4);
        gbc.anchor = GridBagConstraints.NORTH;
        ButtonPanel buttonPanel = new ButtonPanel();
        add(buttonPanel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        log_view_panel = new JTextArea(30, 60);
        log_view_panel.setLineWrap(true);
        log_view_panel.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(log_view_panel);
        add(scrollPane, gbc);

    }

    public class ButtonPanel extends JPanel {
        public ButtonPanel() {
            setLayout(new GridLayout(2, 1));
            JButton load_structureButton = new JButton("Load Structure");
            load_structureButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(java.awt.event.ActionEvent e) {
                    String excelFilePath = csv_text_field.getText();
                    try {
                        if (excelFilePath.endsWith(".csv")) {
                            CSVReader reader = new CSVReader(new FileReader(excelFilePath));
                            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                            DocumentBuilder builder = factory.newDocumentBuilder();
                            Document doc = builder.newDocument();

                            Element root = doc.createElement("entries");
                            doc.appendChild(root);
                            String[] nextLine;
                            while ((nextLine = reader.readNext()) != null) {
                                Element entry = doc.createElement("entry");
                                root.appendChild(entry);
                                for (int i = 0; i < nextLine.length; i++) {
                                    Element field = doc.createElement("column" + i);
                                    field.setTextContent(nextLine[i]);
                                    entry.appendChild(field);
                                }
                            }

                            // Write to XML file
                            TransformerFactory transformerFactory = TransformerFactory.newInstance();

                            Transformer transformer = transformerFactory.newTransformer();

                            // Optional: for pretty print
                            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

                            DOMSource source = new DOMSource(doc);
                            StreamResult result = new StreamResult(
                                    new File(csvParentDir + File.separator + "topic.xml"));
                            transformer.transform(source, result);
                            reader.close();

                        } else {
                            FileInputStream file = new FileInputStream(new File(excelFilePath));
                            Workbook workbook = new XSSFWorkbook(file);
                            Sheet sheet = workbook.getSheetAt(0);

                            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                            DocumentBuilder builder = factory.newDocumentBuilder();
                            Document doc = builder.newDocument();

                            Element root = doc.createElement("entries");
                            doc.appendChild(root);
                            for (int i = 0; i <= sheet.getLastRowNum(); i++) {
                                Row row = sheet.getRow(i);
                                Element entry = doc.createElement("entry");
                                root.appendChild(entry);
                                for (int j = 0; j <= row.getLastCellNum(); j++) {
                                    Element field = doc.createElement("column" + j);
                                    Cell cell = row.getCell(j);

                                    if (cell != null) {
                                        switch (cell.getCellType()) {
                                            case Cell.CELL_TYPE_STRING:
                                                field.setTextContent(cell.getStringCellValue());
                                                break;
                                            case Cell.CELL_TYPE_NUMERIC:
                                                field.setTextContent(Double.toString(cell.getNumericCellValue()));
                                                break;
                                            case Cell.CELL_TYPE_BOOLEAN:
                                                field.setTextContent(Boolean.toString(cell.getBooleanCellValue()));
                                                break;
                                            case Cell.CELL_TYPE_FORMULA:
                                                // To get the value of formula cell
                                                switch (cell.getCachedFormulaResultType()) {
                                                    case Cell.CELL_TYPE_STRING:
                                                        field.setTextContent(cell.getStringCellValue());
                                                        break;
                                                    case Cell.CELL_TYPE_NUMERIC:
                                                        field.setTextContent(
                                                                Double.toString(cell.getNumericCellValue()));
                                                        break;
                                                }
                                                break;
                                            case Cell.CELL_TYPE_BLANK:
                                                field.setTextContent("");
                                                break;
                                            default:
                                                field.setTextContent("Type not supported");

                                        }
                                    } else {
                                        field.setTextContent("");

                                    }
                                    entry.appendChild(field);
                                }
                            }

                            // Write to XML file
                            TransformerFactory transformerFactory = TransformerFactory.newInstance();

                            Transformer transformer = transformerFactory.newTransformer();

                            // Optional: for pretty print
                            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

                            DOMSource source = new DOMSource(doc);
                            StreamResult result = new StreamResult(
                                    new File(csvParentDir + File.separator + "topic.xml"));
                            transformer.transform(source, result);

                        }
                        log_view_panel.append("Structure loaded successfully.");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            add(load_structureButton);

            JButton generate_topic_titleButton = new JButton("Generate Topic Title");

            // generate_topic_titleButton.addActionListener(new
            // GenerateTopicTitleListener(topicFile));

            generate_topic_titleButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent event) {
                    try {
                        // Step 1: Define XML and XSLT file paths
                        File xmlFile = new File(
                                csv_text_field.getText().substring(0, csv_text_field.getText().lastIndexOf("\\") + 1)
                                        + "topic.xml");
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

                        xsltransformer.setParameter("lang", (String) comboBox.getSelectedItem());

                        xsltransformer.transform(xmlSource, result);

                        log_view_panel.append("\n" + "Topic titles generated successfully.");

                        DocumentBuilderFactory xmlfactory = DocumentBuilderFactory.newInstance();
                        DocumentBuilder xmlbuilder = xmlfactory.newDocumentBuilder();

                        Document doc = xmlbuilder.parse(outputFile);

                        doc.getDocumentElement().normalize();

                        NodeList list = doc.getElementsByTagName("error");

                        log_view_panel.append("\n\nBelow GUID are duplicate one. We have replace it with new GUID:");

                        for (int i = 0; i < list.getLength(); i++) {

                            Node elem = list.item(i);
                            NodeList l = elem.getChildNodes();
                            log_view_panel.append("\n");
                            log_view_panel.append(l.item(0).getTextContent());
                            log_view_panel.append("\t");
                            log_view_panel.append(l.item(1).getTextContent());
                        }

                        outputFile.delete();

                        File topicFile = new File(csvParentDir + File.separator + "topic.xml");
                        topicFile.delete();
                    } catch (Exception e) {
                        log_view_panel.append("\n\n");
                        log_view_panel.setForeground(Color.red);
                        log_view_panel.append(e.getMessage());
                    }

                }
            });

            add(generate_topic_titleButton);

        }

    }

}