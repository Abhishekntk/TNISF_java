package org.tnsif.cg.c2tc.user_define_input;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class BuffeerReaderDemo {

	public static void main(String[] args) throws IOException
	{
		BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\sktec\\OneDrive\\Pictures\\Documents\\switch.txt"));
		String data=" ";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
			
		}
           br.close();
           
	}

}
