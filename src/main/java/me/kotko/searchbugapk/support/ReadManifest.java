package me.kotko.searchbugapk.support;


import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;

public class ReadManifest {

//    static ArrayList<String> arrlist;



    public static ArrayList main(String path, File projectDir) {
        ArrayList<String> arrlist = new ArrayList<String>();

        try {

            File fXmlFile = new File(path);
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            Document doc = dBuilder.parse(fXmlFile);

            doc.getDocumentElement().normalize();

//            System.out.println("Root element :" + doc.getDocumentElement().getNodeName());

            NodeList nList = doc.getElementsByTagName("activity");
            NodeList nList2 = doc.getElementsByTagName("service");
            NodeList nList3 = doc.getElementsByTagName("receiver");
            NodeList nList4 = doc.getElementsByTagName("provider");


            for (int temp = 0; temp < nList.getLength(); temp++) {
                Node nNode = nList.item(temp);

                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;

                    NodeList children = eElement.getChildNodes();
                    Object exported = eElement.getAttribute("android:exported");
                    Object exported1 = eElement.getAttribute("exported");
                    Object enabled = eElement.getAttribute("android:enabled");
                    Object enabled1 = eElement.getAttribute("android:enabled");
                    Object permission = eElement.getAttribute("android:permission");
                    Object permission1 = eElement.getAttribute("android:permission");

                    String ActivityName = eElement.getAttribute("android:name");
//                    String[] bits = eElement.getAttribute("android:name").split("\\.");
//                    String ActivityName = bits[bits.length-1];

//                    String ActivityName = eElement.getAttribute("android:name");



                    try {

//                            NodeList children = eElement.getChildNodes();
                        Node current = null;
                        int count = children.getLength();
                        for (int i = 0; i < count; i++) {
                            current = children.item(i);
                            if (current.getNodeType() == Node.ELEMENT_NODE) {
                                Element element = (Element) current;
                                if (element.getTagName().equals("intent-filter")) {
//                                        System.out.println(exported.equals(""));
                                    if(!arrlist.contains(ActivityName)){ // && !exported.equals("false")

//                                        System.out.println(ActivityName);

                                        if((!exported.equals("") && exported.equals("true")) || (!exported1.equals("") && exported1.equals("true"))) {

                                            if(ActivityName.startsWith(".")){
                                                ActivityName = ActivityName.substring(1);
//                                                ActivityName = projectDir+ActivityName;
                                            }

                                            ActivityName = ActivityName.replace(".", "/");
                                            ActivityName = "/sources/"+ActivityName+".java";



                                            arrlist.add(ActivityName);
                                        }else if((!enabled.equals("") && enabled.equals("true")) || (!enabled1.equals("") && enabled1.equals("true"))){
                                            if(ActivityName.startsWith(".")){
                                                ActivityName = ActivityName.substring(1);
//                                                ActivityName = projectDir+ActivityName;
                                            }

                                            ActivityName = ActivityName.replace(".", "/");
                                            ActivityName = "/sources/"+ActivityName+".java";
                                            arrlist.add(ActivityName);
                                        }else if(!permission.equals("") || !permission1.equals("")) {
                                            if(ActivityName.startsWith(".")){
                                                ActivityName = ActivityName.substring(1);
//                                                ActivityName = projectDir+ActivityName;
                                            }

                                            ActivityName = ActivityName.replace(".", "/");
                                            ActivityName = "/sources/" + ActivityName + ".java";
                                            arrlist.add(ActivityName);
                                        }else if((!exported.equals("") && exported.equals("false")) || !exported1.equals("") && exported1.equals("false")){

                                        }else{
                                            if(ActivityName.startsWith(".")){
                                                ActivityName = ActivityName.substring(1);
//                                                ActivityName = projectDir+ActivityName;
                                            }

                                            ActivityName = ActivityName.replace(".", "/");
                                            ActivityName = "/sources/"+ActivityName+".java";
                                            arrlist.add(ActivityName);
                                        }

                                    }
                                }else{





                                }
                            }
                        }


//                              Node childrens = children.item(0);
//                            System.out.println(childrens.getAttributes());
//                            if (childrens.getNodeType() == Node.ELEMENT_NODE) {
//                                System.out.println(childrens);
//                                Element curfilterss = (Element) childrens;
//

//                                if(curfilterss.getTagName().equals("intent-filter") ){
//                                    arrlist.add(ActivityName.toString());
//                                }else{
//                                    System.out.println("1"+ActivityName);
//                                }


//                            }


                    }catch (Exception e) {

                    }
//                    if (children.item(0) != null) {

//                        System.out.println("1"+ActivityName);
//                    }
                    if(!arrlist.contains(ActivityName)) {

//                        System.out.println(exported1);
//                        System.out.println(ActivityName);

                        if((!exported.equals("") && exported.equals("true")) || (!exported1.equals("") && exported1.equals("true"))) {
//                            System.out.println(ActivityName + exported);
                            if(ActivityName.startsWith(".")){
                                ActivityName = ActivityName.substring(1);

//                                ActivityName = projectDir+ActivityName;
                            }

                            ActivityName = ActivityName.replace(".", "/");
                            ActivityName = "/sources/"+ActivityName+".java";
                            arrlist.add(ActivityName);


                        }else if((!enabled.equals("") && enabled.equals("true")) || (!enabled1.equals("") && enabled1.equals("true"))){
                            if(ActivityName.startsWith(".")){
                                ActivityName = ActivityName.substring(1);
//                                ActivityName = projectDir+ActivityName;
                            }

                            ActivityName = ActivityName.replace(".", "/");
                            ActivityName = "/sources/"+ActivityName+".java";
                            arrlist.add(ActivityName);
                        }else if(!permission.equals("") || !permission1.equals("")) {
                            if(ActivityName.startsWith(".")){
                                ActivityName = ActivityName.substring(1);
//                                ActivityName = projectDir+ActivityName;
                            }

                            ActivityName = ActivityName.replace(".", "/");
                            ActivityName = "/sources/" + ActivityName + ".java";
                            arrlist.add(ActivityName);
                        }else if((!exported.equals("") && exported.equals("false")) || !exported1.equals("") && exported1.equals("false")){

                        }else{
//                            ActivityName = ActivityName.replace(".", "/");
//                            ActivityName = "/sources/"+ActivityName+".java";
//                            arrlist.add(ActivityName);
                        }

                        //
                        //                                            if (!permission.toString().equals("") && !permission.toString().matches(".*permission.*")) {
                        //                                                ActivityName = ActivityName.replace(".", "/");
                        //                                                ActivityName = "/sources/" + ActivityName + ".java";
                        //                                                arrlist.add(ActivityName);
                        //                                            }
                    }
//                    if(exported.equals("true")){
//                        if(!permission.toString().matches(".*permission.*")){
//                            if(!enabled.equals("false")){
//                                if(!arrlist.contains(ActivityName)){
//                                    arrlist.add(ActivityName);
//                                }
//                            }
//                        }
//
//                    }else{
////                        System.out.println("3" +ActivityName);
//                    }
//                    if(!arrlist.contains(ActivityName)) {
//                        if (!permission.toString().equals("") && !permission.toString().matches(".*permission.*")) {
//                            ActivityName = ActivityName.replace(".", "/");
//                            ActivityName = "/sources/" + ActivityName + ".java";
//                            arrlist.add(ActivityName);
//                        }
//                    }
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
//        System.out.println(arrlist.size());
        return arrlist;

    }

}