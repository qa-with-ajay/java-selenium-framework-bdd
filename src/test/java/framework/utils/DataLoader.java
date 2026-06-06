package framework.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.opencsv.CSVReader;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import framework.constants.ConstantValues;
import org.apache.poi.ss.usermodel.*;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.*;
import java.lang.reflect.Field;
import java.util.*;

public class DataLoader {

    public static <T> List<T> loadData(String filename, String tagName, Class<T> clazz) {
        if (filename.endsWith(".xml")) {
            return readDataFromXML(filename, tagName, clazz);
        } else if (filename.endsWith(".json")) {
            return readDataFromJSON(filename, tagName, clazz);
        } else if (filename.endsWith(".csv")) {
            return readDataFromCSV(filename, clazz);
        } else if (filename.endsWith(".xlsx") || filename.endsWith(".xls")) {
            return readDataFromExcel(filename, clazz);
        } else {
            throw new IllegalArgumentException("Unsupported file format: " + filename);
        }
    }

    // 🔹 XML Loader (Hybrid: attributes + child elements)
    private static <T> List<T> readDataFromXML(String filename, String tagName, Class<T> clazz) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        List<T> dataList = new ArrayList<>();
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File(filepath));
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName(tagName);

            for (int i = 0; i < nodeList.getLength(); i++) {
                Element element = (Element) nodeList.item(i);
                T object = clazz.getDeclaredConstructor().newInstance();

                for (Field field : clazz.getDeclaredFields()) {
                    field.setAccessible(true);
                    String fieldName = field.getName();

                    if (element.hasAttribute(fieldName)) {
                        field.set(object, element.getAttribute(fieldName));
                    } else {
                        NodeList childNodes = element.getElementsByTagName(fieldName);
                        if (childNodes.getLength() > 0) {
                            field.set(object, childNodes.item(0).getTextContent());
                        }
                    }
                }
                dataList.add(object);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading XML file: " + filepath, e);
        }
        return dataList;
    }

    // 🔹 JSON Loader
    private static <T> List<T> readDataFromJSON(String filename, String arrayName, Class<T> clazz) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        List<T> dataList = new ArrayList<>();
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(new File(filepath));
            JsonNode array = root.get(arrayName);

            for (JsonNode obj : array) {
                T object = clazz.getDeclaredConstructor().newInstance();
                for (Field field : clazz.getDeclaredFields()) {
                    field.setAccessible(true);
                    String fieldName = field.getName();
                    if (obj.has(fieldName)) {
                        field.set(object, obj.get(fieldName).asText());
                    }
                }
                dataList.add(object);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading JSON file: " + filepath, e);
        }
        return dataList;
    }

    // 🔹 CSV Loader
    private static <T> List<T> readDataFromCSV(String filename, Class<T> clazz) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        List<T> dataList = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filepath))) {
            String[] headers = reader.readNext();
            String[] line;

            while ((line = reader.readNext()) != null) {
                T object = clazz.getDeclaredConstructor().newInstance();
                for (int i = 0; i < headers.length; i++) {
                    for (Field field : clazz.getDeclaredFields()) {
                        field.setAccessible(true);
                        if (field.getName().equalsIgnoreCase(headers[i])) {
                            field.set(object, line[i]);
                        }
                    }
                }
                dataList.add(object);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading CSV file: " + filepath, e);
        }
        return dataList;
    }

    // 🔹 Excel Loader
    private static <T> List<T> readDataFromExcel(String filename, Class<T> clazz) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        List<T> dataList = new ArrayList<>();
        try (FileInputStream fis = new FileInputStream(filepath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Iterator<Row> rows = sheet.iterator();

            Row headerRow = rows.next();
            List<String> headers = new ArrayList<>();
            for (Cell cell : headerRow) {
                headers.add(cell.getStringCellValue());
            }

            while (rows.hasNext()) {
                Row row = rows.next();
                T object = clazz.getDeclaredConstructor().newInstance();

                for (int i = 0; i < headers.size(); i++) {
                    Cell cell = row.getCell(i);
                    if (cell != null) {
                        cell.setCellType(CellType.STRING);
                        String value = cell.getStringCellValue();

                        for (Field field : clazz.getDeclaredFields()) {
                            field.setAccessible(true);
                            if (field.getName().equalsIgnoreCase(headers.get(i))) {
                                field.set(object, value);
                            }
                        }
                    }
                }
                dataList.add(object);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel file: " + filepath, e);
        }
        return dataList;
    }

    private static List<Map<String, String>> readDataFromXMLAsListOfMap(String filename, String tagName) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        List<Map<String, String>> dataList = new ArrayList<>();

        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            Document doc = builder.parse(new File(filepath));
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName(tagName);

            for (int i = 0; i < nodeList.getLength(); i++) {
                Element element = (Element) nodeList.item(i);
                Map<String, String> dataMap = new HashMap<>();

                // Loop through all child nodes of the element
                NodeList childNodes = element.getChildNodes();
                for (int j = 0; j < childNodes.getLength(); j++) {
                    Node node = childNodes.item(j);
                    if (node.getNodeType() == Node.ELEMENT_NODE) {
                        Element childElement = (Element) node;
                        dataMap.put(childElement.getTagName(), childElement.getTextContent().trim());
                    }
                }

                // Also include attributes if needed
                NamedNodeMap attributes = element.getAttributes();
                for (int k = 0; k < attributes.getLength(); k++) {
                    Node attr = attributes.item(k);
                    dataMap.put(attr.getNodeName(), attr.getNodeValue());
                }

                dataList.add(dataMap);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading XML file: " + filepath, e);
        }

        return dataList;
    }

    private static List<Map<String, String>> readDataFromJSONAsListOfMap(String filename) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        ObjectMapper mapper = new ObjectMapper();
        List<Map<String, String>> dataList;

        try {
            // Read JSON array directly into List<Map>
            dataList = mapper.readValue(new File(filepath), new TypeReference<>() {
            });
        } catch (Exception e) {
            throw new RuntimeException("Error reading JSON file: " + filepath, e);
        }
        return dataList;
    }

    private static List<Map<String, String>> readDataFromExcelAsListOfMap(String filename, String sheetName) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        List<Map<String, String>> dataList = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filepath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            Row headerRow = sheet.getRow(0);

            List<String> headers = new ArrayList<>();
            for (Cell cell : headerRow) {
                headers.add(cell.getStringCellValue());
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                Map<String, String> dataMap = new HashMap<>();

                for (int j = 0; j < headers.size(); j++) {
                    Cell cell = row.getCell(j);
                    String value = (cell == null) ? "" : cell.toString();
                    dataMap.put(headers.get(j), value);
                }
                dataList.add(dataMap);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading Excel file: " + filepath, e);
        }
        return dataList;
    }

    private static List<Map<String, String>> readDataFromCSVAsListOfMap(String filename) {
        String filepath = ConstantValues.DATA_FILE_DIR + filename;
        List<Map<String, String>> dataList = new ArrayList<>();

        try (CSVReader reader = new CSVReader(new FileReader(filepath))) {
            List<String[]> rows = reader.readAll();
            String[] headers = rows.get(0);

            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);
                Map<String, String> dataMap = new HashMap<>();

                for (int j = 0; j < headers.length; j++) {
                    dataMap.put(headers[j], row[j]);
                }
                dataList.add(dataMap);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error reading CSV file: " + filepath, e);
        }
        return dataList;
    }

}

