package cn.bbstone.pisces2.ui.handlers;

import org.eclipse.e4.core.di.annotations.CanExecute;
import org.eclipse.e4.core.di.annotations.Execute;
import org.eclipse.e4.ui.workbench.IWorkbench;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExitHandler {
	private static Logger log = LoggerFactory.getLogger(ExitHandler.class);
	
	@CanExecute
	public boolean canExecute() {
		return true;
	}
	
	@Execute
	public void execute(IWorkbench workbench) {
//		System.out.println((this.getClass().getSimpleName() + " called"));
		log.info((this.getClass().getSimpleName() + " called"));
		workbench.close();
	}
	
}
