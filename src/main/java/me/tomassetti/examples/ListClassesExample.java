package me.tomassetti.examples;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseException;
import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.comments.BlockComment;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.stmt.DoStmt;
import com.github.javaparser.ast.stmt.ReturnStmt;
import com.github.javaparser.ast.visitor.TreeVisitor;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.metamodel.ClassOrInterfaceDeclarationMetaModel;
import com.github.javaparser.printer.XmlPrinter;
import com.google.common.base.Strings;
import me.tomassetti.support.DirExplorer;
//import sun.tools.java.ClassDeclaration;

import java.io.*;
import java.util.*;
import java.util.concurrent.ExecutionException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;


public class ListClassesExample {
    public static void listClasses(File projectDir, String id_app) {




        System.out.println("APP ID: "+ id_app);
        String ManifestApp = "/Users/kot0x1/Documents/hackerone/sources/"+id_app+"/resources/AndroidManifest.xml";
        System.out.println("Manifest: "+ ManifestApp);
        System.out.println();


        ArrayList ActivityList = ReadManifest.main(ManifestApp);

//        System.out.println(test);

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {

            try {
                new VoidVisitorAdapter<Object>() {
                    @Override
                    public void visit(MethodDeclaration n, Object arg) {
                        super.visit(n, arg);

                        try {
                            new VoidVisitorAdapter<Object>() {
                                @Override
                                public void visit(MethodCallExpr nn, Object arg) {
                                    super.visit(nn, arg);
//                                    if(nn.getName().toString().equals("getStringExtra") || nn.getName().toString().equals("getQueryParameter")){


                                    if(nn.getName().toString().equals("getStringExtra") || nn.getName().toString().equals("getQueryParameter")){
                                        String field = nn.getArguments().get(0).toString();
                                        if(field.matches(".*url.*")){




                                            //временно
//                                            try {
//                                                writeFile2("APP ID: "+ id_app);
//                                                writeFile2(path);
//                                                writeFile2(Strings.repeat("=", path.length()));
//                                            } catch (IOException e) {
//                                                e.printStackTrace();
//                                            }

                                            System.out.println("APP ID: "+ id_app);
                                            System.out.println(path);
                                            System.out.println(Strings.repeat("=", path.length()));
                                                try {
                                                    new VoidVisitorAdapter<Object>() {
                                                        @Override
                                                        public void visit(MethodCallExpr nnn, Object arg) {
                                                            super.visit(nnn, arg);

                                                            String[] bits = path.split("/");
                                                            String CurrentFileName = bits[bits.length-1];
                                                            CurrentFileName = CurrentFileName.replace(".java", "");
//                                                            ActivityList

                                                            final String files = "out.txt";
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
                                                                if (nnn.getName().toString().equals("loadUrl") || ActivityList.contains(CurrentFileName)) {
                                                                    try {
                                                                        writeFile2("APP ID: " + id_app);
                                                                        writeFile2(path);
                                                                        writeFile2(Strings.repeat("=", path.length()));
                                                                    } catch (IOException e) {
                                                                        e.printStackTrace();
                                                                    }
                                                                }

                                                                if (nnn.getName().toString().equals("loadUrl")) {
//                                                                    try {
//                                                                        writeFile2("APP ID: " + id_app);
//                                                                        writeFile2(path);
//                                                                        writeFile2(Strings.repeat("=", path.length()));
//                                                                    } catch (IOException e) {
//                                                                        e.printStackTrace();
//                                                                    }
                                                                    System.out.println("Found potential vulnalabrity (loadUrl)");
                                                                    try {
                                                                        if (ActivityList.contains(CurrentFileName)) {
                                                                            writeFile2(nn.toString());
                                                                            writeFile2("Found potential vulnalabrity (loadUrl and Activity exported)");
                                                                        }else{
                                                                            writeFile2("Found potential vulnalabrity (loadUrl)");
                                                                        }
                                                                    } catch (IOException e) {
                                                                        e.printStackTrace();
                                                                    }
                                                                }
                                                                if (ActivityList.contains(CurrentFileName)) {
//                                                                    try {
//                                                                        writeFile2("APP ID: " + id_app);
//                                                                        writeFile2(path);
//                                                                        writeFile2(Strings.repeat("=", path.length()));
//                                                                    } catch (IOException e) {
//                                                                        e.printStackTrace();
//                                                                    }
                                                                    System.out.println("Found potential vulnalabrity (Activity exported)");
                                                                    try {
                                                                        writeFile2(nn.toString());
                                                                        writeFile2("Found potential vulnalabrity (Activity exported)");
                                                                    } catch (IOException e) {
                                                                        e.printStackTrace();
                                                                    }
                                                                }
                                                                if (nnn.getName().toString().equals("loadUrl") || ActivityList.contains(CurrentFileName)) {
                                                                    try {
                                                                        writeFile2("");
                                                                    } catch (IOException e) {
                                                                        e.printStackTrace();
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }.visit(StaticJavaParser.parseMethodDeclaration(n.toString()), null);
                                                } catch (ParseProblemException e) {
                                                    new RuntimeException(e);
                                                }


                                                //временно
//                                            try {
////                                                writeFile2(nn.toString());
//                                                writeFile2("");
//                                            } catch (IOException e) {
//                                                e.printStackTrace();
//                                            }


                                            System.out.println(nn);
                                            System.out.println();
                                        }
                                    }else if(nn.getName().toString().equals("getDataString")){


                                        String[] bits = path.split("/");
                                        String CurrentFileName = bits[bits.length-1];
                                        CurrentFileName = CurrentFileName.replace(".java", "");
//                                                            ActivityList

                                        final String files = "out.txt";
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
                                            if (ActivityList.contains(CurrentFileName)) {
                                                try {
                                                    writeFile2("APP ID: " + id_app);
                                                    writeFile2(path);
                                                    writeFile2(Strings.repeat("=", path.length()));
                                                    writeFile2(nn.toString());
                                                    writeFile2("Found potential vulnalabrity (Activity exported)");
                                                    writeFile2("");
                                                } catch (IOException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
//                                        try {
//                                            writeFile2(path);
//                                            writeFile2(Strings.repeat("=", path.length()));
//                                        } catch (IOException e) {
//                                            e.printStackTrace();
//                                        }
//
//                                        System.out.println(path);
//                                        System.out.println(Strings.repeat("=", path.length()));
//                                        try {
//                                            new VoidVisitorAdapter<Object>() {
//                                                @Override
//                                                public void visit(MethodCallExpr nnn, Object arg) {
//                                                    super.visit(nnn, arg);
//                                                    if(nnn.getName().toString().equals("loadUrl")) {
//                                                        System.out.println("Found 100%");
//
//                                                        try {
//                                                            writeFile2("Found 100%");
//                                                        } catch (IOException e) {
//                                                            e.printStackTrace();
//                                                        }
//
//
//                                                    }
//                                                }
//                                            }.visit(StaticJavaParser.parseMethodDeclaration(n.toString()), null);
//                                        } catch (ParseProblemException e) {
//                                            new RuntimeException(e);
//                                        }
//
//                                        try {
//                                            writeFile2(nn.toString());
//                                            writeFile2("");
//                                        } catch (IOException e) {
//                                            e.printStackTrace();
//                                        }
//                                        System.out.println(nn);
//                                        System.out.println();
                                    }else{

                                    }
                                }
                                }.visit(StaticJavaParser.parseMethodDeclaration(n.toString()), null);
    //                System.out.println(); // empty line
                            } catch (ParseProblemException e) {
                                new RuntimeException(e);
                            }

//                        CompilationUnit compilationUnit = StaticJavaParser.parse(path);
//                        Optional<ClassOrInterfaceDeclaration> classA = compilationUnit.;



//                        if(n.getName().toString().equals("getStringExtra")){
////                            System.out.println(" * " + n.getName());
////                            System.out.println(n.getArguments());
//
//                            String field = n.getArguments().get(0).toString();
////                            System.out.println(field);
//                            if(field.matches(".*url.*")){
//                                System.out.println(path);
//                                System.out.println(Strings.repeat("=", path.length()));
////                                System.out.println(" * " + n.getName());
//                                System.out.println(n.getParentNode());
////                                if(n.getName().toString().equals("loadUrl")){
////                                    System.out.println("Found 100%");
////                                }
//                                System.out.println(n);
//                                System.out.println();
//                            }
//                        }



                    }
                }.visit(StaticJavaParser.parse(file), null);
//                System.out.println(); // empty line
            } catch (IndexOutOfBoundsException | ParseProblemException | IOException e) {
                new RuntimeException(e);
            }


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
            BufferedWriter writer = new BufferedWriter(new FileWriter("out.txt", true));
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


        ArrayList<String> arrlist = new ArrayList<String>();
//        arrlist.add("cn.xender");
//        arrlist.add("com.apps.go.clean.boost.master");
//        arrlist.add("com.apusapps.launcher");
//        arrlist.add("com.azarlive.android");
//        arrlist.add("com.campmobile.snow");
//        arrlist.add("com.cmcm.lite");
//        arrlist.add("com.cmcm.locker");
//        arrlist.add("com.commsource.beautyplus");


//        arrlist.add("com.contextlogic.wish");
//        arrlist.add("com.cricbuzz.android");
//        arrlist.add("com.cyberlink.youcammakeup");
//        arrlist.add("com.cyberlink.youperfect");

//        arrlist.add("com.domobile.applock");
//        arrlist.add("com.dotc.ime.latin.flash");
//        arrlist.add("com.fundevs.app.mediaconverter");
//        arrlist.add("com.ijinshan.kbatterydoctor_en");
//        arrlist.add("com.imdb.mobile");
//        arrlist.add("com.ismaker.android.simsimi");
//        arrlist.add("com.jb.emoji.gokeyboard");
//        arrlist.add("com.jb.gokeyboard");
//        arrlist.add("com.jb.gosms");
//        arrlist.add("com.jio.jioplay.tv");
//        arrlist.add("com.jio.myjio");
//        arrlist.add("com.joeware.android.gpulumera");
//        arrlist.add("com.joom");
//        arrlist.add("com.lazada.android");

        arrlist.add("com.intsig.camscanner");
//
//        for (int counter = 0; counter < arrlist.size(); counter++) {
//            String id_app = arrlist.get(counter);
//            String AppDir = AppsDir+id_app+"/";
//            File projectDir = new File(AppDir);
//            listClasses(projectDir, id_app);
//        }
//        File file = new File(AppsDir);
//        String[] directories = file.list(new FilenameFilter(){
//
//            @Override
//            public boolean accept(File current, String name) {
//                return new File(current, name).isDirectory();
//            }
//        });
//        ArrayList<String> arrlist =  new ArrayList<String>(Arrays.asList(directories));
//        System.out.println(arrlist);




        for (int counter = 0; counter < arrlist.size(); counter++) {
            String id_app = arrlist.get(counter);
            String AppDir = AppsDir+id_app+"/";
            File projectDir = new File(AppDir);
            listClasses(projectDir, id_app);
        }

    }
}

