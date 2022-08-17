package cn.bbstone.pisces2.ui.views.bak;

import java.io.OutputStream;

import javax.inject.Inject;

import org.osgi.service.component.annotations.Component;

@Component
public class LogsPartView {

	private OutputStream oputs;
	
	// 注入到E4 Context
	@Inject
	public LogsPartView() {
		
	}

	public void setOputs(OutputStream oputs) {
		this.oputs = oputs;
	}

	public OutputStream getOputs() {
		return oputs;
	}
	
	
	
	
}
