
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class writing {
		public static void main(String[] args) throws IOException {
			FileWriter write  = new FileWriter("C:\\Users\\HP\\OneDrive\\Desktop\\fh\\file.txt",false);
			write.write("hellloww\n");
			write.write("worlddd\n");
			write.close();
}
}
		
			


