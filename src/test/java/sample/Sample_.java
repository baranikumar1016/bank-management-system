package sample;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Sample_ {
	public static void main(String[] args) throws FileNotFoundException, IOException {
		String path="C:\\Users\\Barani Kumar\\Desktop\\bank project\\bank_007\\Database_properties";
		Properties pro = new Properties();
		pro.load(new FileInputStream(path));
		System.out.println(pro.getProperty("url"));
	}

}
