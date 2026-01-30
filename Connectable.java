/**
 * 
 */

import java.io.IOException;

/**
 * @author gildem4
 *
 */
public interface Connectable {
	System.out.println("Hello");
	public void connect() throws IOException;
	public void send(String message);	
	public String receive();
	public int getPort();
}

/*
Alfredo was here! hi

*/