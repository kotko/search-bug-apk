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

//                                    System.out.println(n.getName().toString());
//                                    System.out.println(n);
//                        InputStreamReader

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
                            if(ActivityList.contains(ActivityName)) {


//                                CompilationUnit compilationUnit = StaticJavaParser.parse("class A { }");
//                                Optional<ClassExpr> classA = n;

                                if(n.toString().matches(".*new Intent\\(\".*")){
                                    System.out.println("APP ID: "+ id_app);
                                    System.out.println(path);
                                    System.out.println(Strings.repeat("=", path.length()));
                                    System.out.println(n);
                                    System.out.println();
                                }
//                                System.out.println(n.getArguments());

//                                CompilationUnit compilationUnit = StaticJavaParser.parse(file.toString());
//                                Optional<ClassOrInterfaceDeclaration> classA = compilationUnit.getClassByName("InputStreamReader");
//                                System.out.println(classA);
//                                n.findAll(FieldDeclaration.class).stream()
//                                        .filter(f -> f.isPublic() && !f.isStatic())
//                                        .forEach(f -> System.out.println("Check field at line " +
//                                                f.getRange().map(r -> r.begin.line).orElse(-1)));
                            }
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


        ArrayList<String> arrlist = new ArrayList<String>();
        arrlist.add("org.telegram.messenger");


        for (int counter = 0; counter < arrlist.size(); counter++) {
            String id_app = arrlist.get(counter);
            String AppDir = AppsDir+id_app+"/";
            File projectDir = new File(AppDir);
            listClasses(projectDir, id_app);
        }
//        File file = new File(AppsDir);
//        String[] directories = file.list(new FilenameFilter(){
//
//            @Override
//            public boolean accept(File current, String name) {
//                return new File(current, name).isDirectory();
//            }
//        });
//        ArrayList<String> arrlist =  new ArrayList<String>(Arrays.asList(directories));
////        System.out.println(arrlist);
//
//
//
//
//        for (int counter = 0; counter < arrlist.size(); counter++) {
//            String id_app = arrlist.get(counter);
//            String AppDir = AppsDir+id_app+"/";
//            File projectDir = new File(AppDir);
//            listClasses(projectDir, id_app);
//        }

    }
}

