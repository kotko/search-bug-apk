package me.kotko.searchbugapk.support;


import com.sun.org.apache.xpath.internal.operations.Bool;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadManifest {

//    static ArrayList<String> arrlist;

    public static ArrayList ConvertToPath(ArrayList list) {
        for (int counter = 0; counter < list.size(); counter++) {
            String Path = list.get(counter).toString().replace(".", "/");
            String NewPath = "/sources/"+Path+".java";
            list.set(counter,NewPath);
        }
        return list;
    }
    public static String ConvertToPath(String item) {
        String Path = item.replace(".", "/");
        String NewPath = "/sources/"+Path+".java";
        return NewPath;
    }

    public static ArrayList main(String path, String id_app, Boolean getAll, String TagNe) {
        ArrayList<String> arrlist = new ArrayList<String>();
        ArrayList<String> arrlistExported = new ArrayList<String>();
        try {
            File fXmlFile = new File(path);
            if(fXmlFile.exists() && !fXmlFile.isDirectory()) {
                DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
                DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
                Document doc = dBuilder.parse(fXmlFile);
                doc.getDocumentElement().normalize();
                NodeList nList = doc.getElementsByTagName(TagNe);
                Boolean added = false;
                for (int temp = 0; temp < nList.getLength(); temp++) {
                    Node nNode = nList.item(temp);
                    if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                        Element eElement = (Element) nNode;
                        String TagName = eElement.getAttribute("android:name");
                        if(!eElement.getAttribute("android:exported").equalsIgnoreCase("false")){
                            if(eElement.getAttribute("android:permission").equalsIgnoreCase("")){
                                if(eElement.getAttribute("android:enabled").equalsIgnoreCase("") || eElement.getAttribute("android:enabled").equalsIgnoreCase("true")){
                                    NodeList children = eElement.getChildNodes();
                                    Boolean intent_filter = false;
                                    Node current_i = null;
                                    int count = children.getLength();
                                    for (int i = 0; i < count; i++) {
                                        current_i = children.item(i);
                                        if (current_i.getNodeType() == Node.ELEMENT_NODE) {
                                            Element element = (Element) current_i;
                                            if (element.getTagName().equals("intent-filter")) {
                                                intent_filter = true;
                                            }
                                        }
                                    }
                                    if(intent_filter == true){
                                        arrlistExported.add(ConvertToPath(TagName));
                                    }else if(eElement.getAttribute("android:exported").equalsIgnoreCase("true")){
                                        arrlistExported.add(ConvertToPath(TagName));
                                    }else{
                                        arrlist.add(ConvertToPath(TagName));
                                    }
                                }else{
                                    arrlist.add(ConvertToPath(TagName));
                                }
                            }else{
                                arrlist.add(ConvertToPath(TagName));
                            }
                        }else{
                            arrlist.add(ConvertToPath(TagName));
                        }
                    }
                }
            }else{
                return arrlistExported;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (SAXException e) {
            e.printStackTrace();
        }
        return arrlistExported;

    }

}

