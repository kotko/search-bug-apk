package me.tomassetti.examples;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.AllFieldsConstructor;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.modules.ModuleDeclaration;
import com.github.javaparser.ast.stmt.CatchClause;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.metamodel.ClassExprMetaModel;
import com.github.javaparser.resolution.MethodUsage;
import com.github.javaparser.utils.ClassUtils;
import me.tomassetti.support.DirExplorer;
//import sun.tools.java.ClassDeclaration;

import java.io.*;
import com.google.common.base.Strings;
import java.util.*;


public class ListClassesExample {
    public static void listClasses(File projectDir, String id_app) {




        ArrayList<String> AndroidActions = new ArrayList<String>();
        AndroidActions.add("android.intent.action.INSTALL_PACKAGE");
        AndroidActions.add("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        AndroidActions.add("android.support.BIND_NOTIFICATION_SIDE_CHANNEL");
        AndroidActions.add("android.settings.AIRPLANE_MODE_SETTINGS");
        AndroidActions.add("android.intent.action.VIEW");
        AndroidActions.add("android.media.action.IMAGE_CAPTURE");
        AndroidActions.add("android.speech.action.WEB_SEARCH");
        AndroidActions.add("android.settings.APPLICATION_DETAILS_SETTINGS");
        AndroidActions.add("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        AndroidActions.add("android.intent.action.DIAL");
        AndroidActions.add("android.settings.LOCATION_SOURCE_SETTINGS");
        AndroidActions.add("android.intent.action.MEDIA_BUTTON");
        AndroidActions.add("com.google.firebase.MESSAGING_EVENT");
        AndroidActions.add("com.google.android.c2dm.intent.REGISTER");
        AndroidActions.add("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        AndroidActions.add("android.intent.action.SENDTO");
        AndroidActions.add("android.intent.action.GET_CONTENT");
        AndroidActions.add("android.settings.action.MANAGE_OVERLAY_PERMISSION");




        System.out.println("APP ID: "+ id_app);
        String ManifestApp = "/Users/kot0x1/Documents/hackerone/sources/"+id_app+"/resources/AndroidManifest.xml";
        System.out.println("Manifest: "+ ManifestApp);
        System.out.println();


        ArrayList ActivityList = ReadManifest.main(ManifestApp);


        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {

            try {
                new VoidVisitorAdapter<Object>() {
                    @Override
                    public void visit(ObjectCreationExpr n, Object arg) {
                        super.visit(n, arg);

                        String[] bits = path.split("/");
                        String ActivityNameString = bits[bits.length-1];
                        String ActivityName = ActivityNameString.replace(".java", "");

                        final String files = "out1.txt";
                        String line = null;
                        ArrayList<String> fileContents = new ArrayList<>();
                        try {
                            FileReader fReader = new FileReader(files);
                            BufferedReader fileBuff = new BufferedReader(fReader);
                            while ((line = fileBuff.readLine()) != null) {
                                fileContents.add(line);
                            }
                            fileBuff.close();
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }

                        if(!fileContents.contains(path)) {
//                            if(ActivityList.contains(ActivityName)) {
                                if(n.toString().matches(".*new Intent\\(\".*") || n.toString().matches(".*new android.content.Intent\\(\".*")){

                                    String Action = n.getArguments().get(0).toString();
                                    Action = Action.replace("\"", "");
                                    if(AndroidActions.contains(Action) || Action.matches("androidx.work.*") || Action.matches("android.intent.action.*") || Action.matches("com.google.*")){

                                    }else{
                                        System.out.println("APP ID: "+ id_app);
                                        System.out.println(path);
                                        System.out.println(Strings.repeat("=", path.length()));
                                        System.out.println(n);
                                        System.out.println(Strings.repeat("+", path.length()));
                                        System.out.println();
                                        System.out.println();
                                        try {
                                            writeFile2("APP ID: " + id_app);
                                            writeFile2(path);
                                            writeFile2(Strings.repeat("=", path.length()));
                                            writeFile2(n.toString());
                                            writeFile2(Strings.repeat("+", path.length()));
                                            writeFile2("");
                                            writeFile2("");
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                        }
                                    }
//                                        System.out.println(Action);




                                }
//                            }
                        }



//                                    if(nn.getName().toString().equals("getStringExtra") || nn.getName().toString().equals("getQueryParameter")){
////                                    if(nn.getName().toString().equals("getParcelableExtra") || nn.getName().toString().equals("getParcelable")){
//                                        String field = nn.getArguments().get(0).toString();
//                                        if(field.matches(".*url.*")){
//                                            System.out.println("APP ID: "+ id_app);
//                                            System.out.println(path);
//                                            System.out.println(Strings.repeat("=", path.length()));
////                                            try {
////                                                new VoidVisitorAdapter<Object>() {
////                                                    @Override
////                                                    public void visit(MethodCallExpr nnn, Object arg) {
////                                                        super.visit(nnn, arg);
//
//
//                                                        String[] bits = path.split("/");
//                                                        String ActivityNameString = bits[bits.length-1];
//                                                        String ActivityName = ActivityNameString.replace(".java", "");
//
//
//                                                        final String files = "out1.txt";
//                                                        String line = null;
//                                                        ArrayList<String> fileContents = new ArrayList<>();
//                                                        try {
//                                                            FileReader fReader = new FileReader(files);
//                                                            BufferedReader fileBuff = new BufferedReader(fReader);
//                                                            while ((line = fileBuff.readLine()) != null) {
//                                                                fileContents.add(line);
//                                                            }
//                                                            fileBuff.close();
//                                                        } catch (Exception e) {
//                                                            System.out.println(e.getMessage());
//                                                        }
//
//                                                        if(!fileContents.contains(path)) {
//                                                            try {
//                                                                writeFile2("APP ID: " + id_app);
//                                                                writeFile2(path);
//                                                                writeFile2(Strings.repeat("=", path.length()));
//                                                            } catch (IOException e) {
//                                                                e.printStackTrace();
//                                                            }
//
//
//                                                            try {
//                                                                writeFile2(nn.getParentNode().toString());
//                                                                if (ActivityList.contains(ActivityName)) {
//                                                                    System.out.println("Found potential vulnalabrity (Activity exported)");
//                                                                    writeFile2("Found potential vulnalabrity (Activity exported)");
//                                                                }
//                                                            } catch (IOException e) {
//                                                                e.printStackTrace();
//                                                            }
//
//
//                                                            try {
//                                                                writeFile2("");
//                                                            } catch (IOException e) {
//                                                                e.printStackTrace();
//                                                            }
//                                                        }
////                                                    }
////                                                }.visit(StaticJavaParser.parseMethodDeclaration(n.toString()), null);
////                                            } catch (ParseProblemException e) {
////                                                new RuntimeException(e);
////                                            }
//
//
//                                            System.out.println(nn);
//                                            System.out.println();
//
//
//                                        }
//
//
//
//
//                                    }else{
//
//                                    }










                    }
                }.visit(StaticJavaParser.parse(file), null);
//                System.out.println(); // empty line
            } catch (IndexOutOfBoundsException | ParseProblemException | IOException e) {
                new RuntimeException(e);
            }
//
//
        }).explore(projectDir);
    }

    public static void writeFile2(String text) throws IOException {


//        final String file = "out.txt";
//        String line = null;
//        ArrayList<String> fileContents = new ArrayList<>();
//
//        try {
//            FileReader fReader = new FileReader(file);
//            BufferedReader fileBuff = new BufferedReader(fReader);
//            while ((line = fileBuff.readLine()) != null) {
//                fileContents.add(line);
//            }
//            fileBuff.close();
//        } catch (Exception e) {
//            System.out.println(e.getMessage());
//        }

//        if(!fileContents.contains(path)){
        BufferedWriter writer = new BufferedWriter(new FileWriter("out1.txt", true));
        writer.append(text+"\n");
        writer.close();
//        }



    }

    public static void main(String[] args) {
//        File projectDir = new File("/Users/kot0x1/Documents/hackerone/sources/com.zhiliaoapp.musically");
//        File projectDir = new File("/Users/kot0x1/Documents/hackerone/sources/com.leo.appmaster/sources/com/leo/appmaster/sdk/push/p271ui/");
//        File projectDir = new File("/Users/kot0x1/Documents/hackerone/sources/com.cleanmaster.security/sources/com/smgame/");
        String AppsDir = "/Users/kot0x1/Documents/hackerone/sources/";
//        listClasses(projectDir);


//        ArrayList<String> arrlist = new ArrayList<String>();
//        arrlist.add("org.telegram.messenger");
//
//
//        for (int counter = 0; counter < arrlist.size(); counter++) {
//            String id_app = arrlist.get(counter);
//            String AppDir = AppsDir+id_app+"/";
//            File projectDir = new File(AppDir);
//            listClasses(projectDir, id_app);
//        }
        File file = new File(AppsDir);
        String[] directories = file.list(new FilenameFilter(){

            @Override
            public boolean accept(File current, String name) {
                return new File(current, name).isDirectory();
            }
        });
        ArrayList<String> arrlist =  new ArrayList<String>(Arrays.asList(directories));
//        System.out.println(arrlist);


        int totalLines = 0;
        int lineNumber = 1;
        double x = 0;
        for (int counter = 0; counter < arrlist.size(); counter++) {

            String id_app = arrlist.get(counter);
            String AppDir = AppsDir+id_app+"/";
            File projectDir = new File(AppDir);
            listClasses(projectDir, id_app);

            float percent = lineNumber * 100f / arrlist.size();
            if (Math.round(percent) != x) {
                System.out.println(x + "% read.");
                x = Math.round(percent);
//                System.out.println(x + "% read.");
            }
            lineNumber++;


        }

    }
}

