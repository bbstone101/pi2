package cn.bbstone.pisces2.ui.test;

import ch.qos.logback.core.OutputStreamAppender;

//@Component
public class TestAppender<E> extends OutputStreamAppender<E> {
	private String testString;
//	@Inject
//	private LogsService logsService;

	public TestAppender() {
		System.out.println("constructed, TestAppender,");
	}

	@Override
	protected void append(E eventObject) {
		this.testString = "world";

		super.append(eventObject);
		System.out.println("method, TestAppender,appdend");
	}

	@Override
	public void start() {

//		OutputStream outputStream = logsService.getLogOutputStream();
//		this.setOutputStream(outputStream);
		super.start();
		System.out.println("method, TestAppender,startx");

	}

}
