package me.kotko.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.google.common.base.Strings;
import me.kotko.support.DirExplorer;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

import static me.kotko.examples.ListClassesExample.writeFile2;

public class SearchWebviewBug {

    public SearchWebviewBug(File projectDir, String id_app, ArrayList ActivityList){

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
            if(!path.matches(".*(/sources/android/support/).*") || !path.matches(".*(/sources/com/google/android/).*") || !path.matches(".*(\\/sources\\/com\\/facebook\\/).*")) {
//                System.out.println(path);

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

                                        if (nn.getName().toString().equals("getString") || nn.getName().toString().equals("getStringExtra") || nn.getName().toString().equals("getQueryParameter") || nn.getName().toString().equals("get")) {
                                            String field = nn.getArguments().get(0).toString();
                                            if (!field.matches(".*android\\.intent\\.extra\\.REFERRER.*") && field.matches(".*(?i)(data|host|server|window|redirect|site|suite|landing|html|page|content|adress|http|img|uri|webview|web|browser|link|deeplink|url|path|file|intent|next|image|src).*")) {
                                                String[] bits = path.split("/");
                                                String CurrentActivityss = bits[bits.length - 1];
                                                String CurrentActivitys = CurrentActivityss.replace(".java", "");

                                                String ActivityNames = path.replace(".java", "");
                                                ActivityNames = ActivityNames.replace("/sources/", "");
                                                String ActivityNamess = ActivityNames.replace("/", ".");

                                                for (int counter = 0; counter < ActivityList.size(); counter++) {
                                                    String curfile = (String) ActivityList.get(counter);
                                                    curfile = projectDir + curfile;

                                                    String[] bitssss = curfile.split("/");
                                                    String handleActivityName = bitssss[bitssss.length - 1];
                                                    String handleActivityNamef = handleActivityName.replace(".java", "");
                                                    final String currentacti = handleActivityNamef;

                                                    File curfileFile = new File(curfile);

                                                    try {
                                                        new VoidVisitorAdapter<Object>() {
                                                            @Override
                                                            public void visit(ImportDeclaration n, Object arg) {
                                                                super.visit(n, arg);

                                                                String act = n.toString();
                                                                act = act.replace("import ", "");
                                                                act = act.replace(";", "");
                                                                act = act.replace(" ", "");
                                                                act = act.replace("\n", "");

                                                                String paths = path;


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

                                                                if (!fileContents.contains(nn.getParentNode().toString())) {
                                                                    if (ActivityList.contains(paths) || act.equals(ActivityNamess)) {

                                                                        try {
                                                                            System.out.println("APP ID: " + id_app);
                                                                            System.out.println(path);
                                                                            System.out.println(Strings.repeat("=", path.length()));

                                                                            writeFile2("APP ID: " + id_app);
                                                                            writeFile2(path);
                                                                            writeFile2(Strings.repeat("=", path.length()));
                                                                        } catch (IOException e) {
                                                                            e.printStackTrace();
                                                                        }

                                                                        try {
                                                                            writeFile2(nn.getParentNode().toString());
                                                                            if (act.equals(ActivityNamess)) {
                                                                                writeFile2("Parent activity: " + currentacti);
                                                                            }
                                                                            writeFile2("Found potential vulnalabrity (Activity exported) >> " + ActivityNamess);
                                                                            writeFile2(Strings.repeat("#", path.length()));
                                                                            writeFile2(Strings.repeat("#", path.length()));
                                                                            System.out.println(nn);
                                                                            if (act.equals(ActivityNamess)) {
                                                                                System.out.println("Parent activity: " + currentacti);
                                                                            }
                                                                            System.out.println("Found potential vulnalabrity (Activity exported) >> " + ActivityNamess);
                                                                            System.out.println(Strings.repeat("#", path.length()));
                                                                            System.out.println(Strings.repeat("#", path.length()));

                                                                        } catch (IOException e) {
                                                                            e.printStackTrace();
                                                                        }

                                                                        try {
                                                                            writeFile2("");

                                                                            System.out.println();
                                                                        } catch (IOException e) {
                                                                            e.printStackTrace();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }.visit(StaticJavaParser.parse(curfileFile), null);
                                                    } catch (ParseProblemException | FileNotFoundException e) {
                                                        new RuntimeException(e);
                                                    }
                                                }
                                            }
//
                                        }
//                                        nn.getName().toString().equals("fromJsonObject") || nn.getName().toString().equals("fromJson") ||
                                        if (nn.getName().toString().equals("launchUrl") || nn.getName().toString().equals("openURL") || nn.getName().toString().equals("uploadFile") || nn.getName().toString().equals("getData") || nn.getName().toString().equals("getDataString") || nn.getName().toString().equals("loadUrl") || nn.getName().toString().equals("getParcelableExtra") || nn.getName().toString().equals("getParcelable")) {

                                            String field = nn.getArguments().get(0).toString();
                                            if (!field.matches(".*(android\\.intent\\.extra\\.REFERRER).*") && !field.matches(".*(android:support:fragments|FRAGMENTS_TAG|KEY_ON_READ).*")) {

                                                String[] bits = path.split("/");
                                                String CurrentActivityss = bits[bits.length - 1];
                                                String CurrentActivitys = CurrentActivityss.replace(".java", "");

                                                String ActivityNames = path.replace(".java", "");
                                                ActivityNames = ActivityNames.replace("/sources/", "");
                                                String ActivityNamess = ActivityNames.replace("/", ".");

                                                for (int counter = 0; counter < ActivityList.size(); counter++) {
                                                    String curfile = (String) ActivityList.get(counter);
                                                    curfile = projectDir + curfile;

                                                    String[] bitssss = curfile.split("/");
                                                    String handleActivityName = bitssss[bitssss.length - 1];
                                                    String handleActivityNamef = handleActivityName.replace(".java", "");
                                                    final String currentacti = handleActivityNamef;

                                                    File curfileFile = new File(curfile);

                                                    try {
                                                        new VoidVisitorAdapter<Object>() {
                                                            @Override
                                                            public void visit(ImportDeclaration n, Object arg) {
                                                                super.visit(n, arg);

                                                                String act = n.toString();
                                                                act = act.replace("import ", "");
                                                                act = act.replace(";", "");
                                                                act = act.replace(" ", "");
                                                                act = act.replace("\n", "");

                                                                String paths = path;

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

                                                                if (!fileContents.contains(nn.getParentNode().toString())) {

                                                                    if (ActivityList.contains(paths) || act.equals(ActivityNamess)) {

                                                                        try {
                                                                            System.out.println("APP ID: " + id_app);
                                                                            System.out.println(path);
                                                                            System.out.println(Strings.repeat("=", path.length()));

                                                                            writeFile2("APP ID: " + id_app);
                                                                            writeFile2(path);
                                                                            writeFile2(Strings.repeat("=", path.length()));
                                                                        } catch (IOException e) {
                                                                            e.printStackTrace();
                                                                        }

                                                                        try {
                                                                            writeFile2(nn.getParentNode().toString());
                                                                            if (act.equals(ActivityNamess)) {
                                                                                writeFile2("Parent activity: " + currentacti);
                                                                            }
//                                                                            writeFile2("Found potential vulnalabrity (Activity exported)");
                                                                            writeFile2("Found potential vulnalabrity (Activity exported) >> " + ActivityNamess);
                                                                            writeFile2(Strings.repeat("#", path.length()));
                                                                            writeFile2(Strings.repeat("#", path.length()));
                                                                            System.out.println(nn);
                                                                            if (act.equals(ActivityNamess)) {
                                                                                System.out.println("Parent activity: " + currentacti);
                                                                            }
                                                                            System.out.println("Found potential vulnalabrity (Activity exported) >> " + ActivityNamess);
                                                                            System.out.println(Strings.repeat("#", path.length()));
                                                                            System.out.println(Strings.repeat("#", path.length()));

                                                                        } catch (IOException e) {
                                                                            e.printStackTrace();
                                                                        }

                                                                        try {
                                                                            writeFile2("");

                                                                            System.out.println();
                                                                        } catch (IOException e) {
                                                                            e.printStackTrace();
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }.visit(StaticJavaParser.parse(curfileFile), null);
                                                    } catch (ParseProblemException | FileNotFoundException e) {
                                                        new RuntimeException(e);
                                                    }
                                                }
                                                //                                        }
                                            }
                                        } else {

                                        }
                                    }
                                }.visit(StaticJavaParser.parseMethodDeclaration(n.toString()), null);
                                //                System.out.println(); // empty line
                            } catch (ParseProblemException e) {
                                new RuntimeException(e);
                            }


                        }
                    }.visit(StaticJavaParser.parse(file), null);
//                System.out.println(); // empty line
                } catch (IndexOutOfBoundsException | ParseProblemException | IOException | StackOverflowError e) {
                    new RuntimeException(e);
                }
            }
//
//
        }).explore(projectDir);
    }
}
