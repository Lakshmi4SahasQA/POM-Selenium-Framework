package practice.practice1;


import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.rtf.RTFEditorKit;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class FileHandling
{
    public static void main(String[] args) throws IOException, BadLocationException {
        //FileReader f = new FileReader("/Users/vijayshankar/Desktop/Read.rtf");
        FileReader f2 = new FileReader("/Users/vijayshankar/Desktop/MyFirst/Myself/src/practice/Read");
        FileReader f1 = new FileReader("/Users/vijayshankar/Desktop/MyFirst/Myself/src/practice/Data.property");

        int data;
        while ((data = f2.read()) != -1) {  // read() returns int, -1 means end of file
            System.out.print((char) data);   // cast int to char before printing
        }

        f2.close();// close FileReader
        Properties p = new Properties();
        p.load(f1);
        System.out.println(p.get("browser"));
        System.out.println(p.get("url"));
        System.out.println(p.get("username"));
        System.out.println(p.get("password"));




    }





}
