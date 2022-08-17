 
package cn.bbstone.pisces2.ui.handlers;

import org.eclipse.e4.core.di.annotations.Execute;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AboutHandler {
	private static Logger log = LoggerFactory.getLogger(AboutHandler.class);
	
	@Execute
	public void execute() {
//		System.out.println((this.getClass().getSimpleName() + " called"));
		log.info((this.getClass().getSimpleName() + " called"));
	}
		
}