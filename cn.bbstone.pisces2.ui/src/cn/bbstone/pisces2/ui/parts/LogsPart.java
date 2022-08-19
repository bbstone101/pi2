//package cn.bbstone.pisces2.ui.parts;
//
//import javax.annotation.PostConstruct;
//import javax.annotation.PreDestroy;
//import javax.inject.Inject;
//
//import org.eclipse.e4.core.contexts.IEclipseContext;
//import org.eclipse.e4.ui.di.Focus;
//import org.eclipse.e4.ui.di.UISynchronize;
//import org.eclipse.e4.ui.model.application.MApplication;
//import org.eclipse.swt.widgets.Composite;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import cn.bbstone.e4.ui.logview.LogsIOConsole;
//import cn.bbstone.e4.ui.logview.LogsIOConsoleViewer;
//import cn.bbstone.e4.ui.service.LogsService;
//
//public class LogsPart {
//	private static Logger log = LoggerFactory.getLogger(LogsPart.class);
//
//	@Inject
//	UISynchronize sync;
//
//	@Inject
//	private LogsService logsService;
//	
//	private LogsIOConsole ioConsole;
//
//	@Inject // Display display, WorkbenchAdvisor advisor,
//	public LogsPart(MApplication app, IEclipseContext appContext) {
//		log.info((this.getClass().getSimpleName() + " constructed"));
//	}
//
//	@PostConstruct
//	public void createControls(Composite parent) {
//		log.info(this.getClass().getSimpleName() + " @PostConstruct method called.");
//		
//		ioConsole = new LogsIOConsole(sync, "cn.bbstone.pisces2.logconsole", null);
//		LogsIOConsoleViewer consoleViewer = new LogsIOConsoleViewer(parent, ioConsole);
//		consoleViewer.setWordWrap(true);
//		consoleViewer.setAutoScroll(true);
//		logsService.setIOConsole(ioConsole);
//
////		oputs = ioConsole.newOutputStream();
////		logsPartView.setOputs(oputs);
//		// Case: 1
////		text = new Text(parent, SWT.READ_ONLY | SWT.MULTI);
////		OutputStream oputs = new OutputStream() {
////			@Override
////			public void write(int b) throws IOException {
////				if (text.isDisposed())
////					return;
////				text.append(String.valueOf((char) b));
////			}
////		};
////		final PrintStream oldOut = System.out;
////		System.setOut(new PrintStream(oputs));
////		text.addDisposeListener(new DisposeListener() {
////			public void widgetDisposed(DisposeEvent e) {
////				System.setOut(oldOut);
////			}
////		});
//		// Case: 2
////		part.getToolbar().
////		IActionBars actionBars = trimBar.get.getActionBars();
////		// 隐藏视图菜单
////		IMenuManager menuManager = actionBars.getMenuManager();
////		menuManager.setVisible(false);
////		// 隐藏工具条按钮
////		IToolBarManager toolBarManager = actionBars.getToolBarManager();
////		IContributionItem[] items = toolBarManager.getItems();
////		for(IContributionItem item: items) {
////			item.setVisible(false);
////		}
////		// 更新视图菜单
////		actionBars.updateActionBars();
//
//	}
//
//	@Focus
//	public void setFocus() {
////		text.setFocus();
//	}
//
//	@PreDestroy
//	public void dispose() {
//		if (ioConsole != null) {
//			ioConsole.dispose();
//		}
//	}
//
//}
