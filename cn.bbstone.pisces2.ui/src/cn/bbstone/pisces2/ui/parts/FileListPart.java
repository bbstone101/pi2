package cn.bbstone.pisces2.ui.parts;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.inject.Inject;
import javax.inject.Named;

import org.eclipse.core.resources.ResourcesPlugin;
import org.eclipse.core.runtime.ICoreRunnable;
import org.eclipse.core.runtime.jobs.Job;
import org.eclipse.e4.core.contexts.IEclipseContext;
import org.eclipse.e4.core.di.annotations.Optional;
import org.eclipse.e4.core.services.events.IEventBroker;
import org.eclipse.e4.ui.di.Focus;
import org.eclipse.e4.ui.di.UIEventTopic;
import org.eclipse.e4.ui.di.UISynchronize;
import org.eclipse.e4.ui.model.application.MApplication;
import org.eclipse.e4.ui.services.IServiceConstants;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Shell;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import cn.bbstone.pisces2.listener.OpEnum;
import cn.bbstone.pisces2.model.FileListItem;
import cn.bbstone.pisces2.service.FileListService;
import cn.bbstone.pisces2.ui.base.CmdEnum;
import cn.bbstone.pisces2.ui.base.Pi2Events;
import cn.bbstone.pisces2.ui.job.JobService;
import cn.bbstone.pisces2.ui.views.FileListView;

public class FileListPart {
	private static Logger log = LoggerFactory.getLogger(FileListPart.class);

	@Inject
	private FileListService fileListService;

	@Inject
	IEventBroker eventBroker;
	
	@Inject
	UISynchronize sync;
	
	@Inject
	JobService jobService;

	FileListView viewer = null;

//	private TableViewer viewer;
////	private PersonFilter filter = new PersonFilter();
//	private FileListItemFilter filter = new FileListItemFilter();
//
//	// We use icons
//	private static Image CHECKED = null;// Activator.getImageDescriptor("icons/checked.gif").createImage();
//	private static Image UNCHECKED = null;// Activator.getImageDescriptor("icons/unchecked.gif").createImage();

	@Inject
	public FileListPart(@Named(IServiceConstants.ACTIVE_SHELL) Shell shell, MApplication app,
			IEclipseContext appContext) {
//		System.out.println(this.getClass().getSimpleName() + " constructed");
		log.info((this.getClass().getSimpleName() + " constructed"));

		viewer = new FileListView(shell);
//		// @Named(IServiceConstants.ACTIVE_SHELL) Shell shell, MApplication app,
//		// IEclipseContext appContext
//		CHECKED = new Image(shell.getDisplay(), getClass().getResourceAsStream(UIConst.ICON_CHECKED));
//		UNCHECKED = new Image(shell.getDisplay(), getClass().getResourceAsStream(UIConst.ICON_UNCHECKED));
	}

	@PostConstruct
	public void createControls(Composite parent) {
//		System.out.println(this.getClass().getSimpleName() + " @PostConstruct method called.");
		log.info(this.getClass().getSimpleName() + " @PostConstruct method called.");

		viewer.renderUI(parent);
//		GridLayout layout = new GridLayout(2, false);
//		parent.setLayout(layout);
//		Label searchLabel = new Label(parent, SWT.NONE);
//		searchLabel.setText("Search: ");
//		final Text searchText = new Text(parent, SWT.BORDER | SWT.SEARCH);
//		searchText.setLayoutData(new GridData(GridData.GRAB_HORIZONTAL | GridData.HORIZONTAL_ALIGN_FILL));
//		createViewer(parent);
//
//		// Set the sorter for the table
////        comparator = new MyViewerComparator();
////        viewer.setComparator(comparator);
//
//		// New to support the search
//		searchText.addKeyListener(new KeyAdapter() {
//			public void keyReleased(KeyEvent ke) {
//				filter.setSearchText(searchText.getText());
//				viewer.refresh();
//			}
//		});
//		// demo test
////        filter = new PersonFilter();
////        viewer.addFilter(filter);
//		//
//		filter = new FileListItemFilter();
//		viewer.addFilter(filter);

	}

	@Focus
	public void setFocus() {
//		viewer.getControl().setFocus();
		viewer.setFocus();
	}

	@PreDestroy
	public void dispose() {
//		if (CHECKED != null)
//			CHECKED.dispose();
//		if (UNCHECKED != null)
//			UNCHECKED.dispose();
	}

	@Inject
	@Optional
	void onStartUpdateFileList(final @UIEventTopic(Pi2Events.STARTUP_FILELIST) CmdEnum cmdEnum) {
		if (CmdEnum.startup.equals(cmdEnum)) {
			// only new/rerun need load/fresh file list
//			if (RunMode.NEW.equals(Pi2ContextUtil.getRunMode()) || RunMode.RERUN.equals(Pi2ContextUtil.getRunMode())) {
				// clear table viewer
				viewer.setInput(new ArrayList<FileListItem>());
				viewer.refresh();
				
				// TODO add new item to OpEnum, like: OpEnum.s3_update_ui_after_startup.getDisplayText()
				eventBroker.post(Pi2Events.OPERATION, OpEnum.loading_file_list.getDisplayText());
				
				// startup job for load file list data
				Job job = Job.create("Update table", (ICoreRunnable) monitor -> {
					monitor.beginTask("Load File List", 100);
//					SubMonitor subMonitor = SubMonitor.convert(monitor, 100);
					// convert to SubMonitor and set total number of work units
					// do something long running
//					List<FileListItem> dataList = fileListService.findAll(); //new ArrayList<FileListItem>(); // fileListService.findAll();
					monitor.worked(30);
//					subMonitor.split(30);

//					subMonitor.setWorkRemaining(70);
					// ...
					// If you want to update the UI
					sync.asyncExec(() -> {
						// do something in the user interface
						// e.g. set a text field
						List<FileListItem> dataList = fileListService.findAll();
						viewer.setInput(dataList);
						viewer.refresh();
						eventBroker.post(Pi2Events.OPERATION, "done loading all file list data.");
					});
				});
				// if set rule, will used progress bar exclusive
				job.setRule(ResourcesPlugin.getWorkspace().getRoot());
//				job.setUser(true);
				// Start the Job
				job.schedule();
//			}
		}
	}

//	// -------------------------------------------------- render UI ---
//	private void createViewer(Composite parent) {
//		viewer = new TableViewer(parent, SWT.MULTI | SWT.H_SCROLL | SWT.V_SCROLL | SWT.FULL_SELECTION | SWT.BORDER);
//		createColumns(parent, viewer);
//		final Table table = viewer.getTable();
//		table.setHeaderVisible(true);
//		table.setLinesVisible(true);
//
//		viewer.setContentProvider(new ArrayContentProvider());
//		// Get the content for the viewer, setInput will call getElements in the
//		// contentProvider
////		viewer.setInput(ModelProvider.INSTANCE.getPersons());
//
//		// TODO load data in another job
////		viewer.setInput(fileListService.findAll());
//
//		// make the selection available to other views
////		getSite().setSelectionProvider(viewer);
//
//		// Set the sorter for the table
//
//		// Layout the viewer
//		GridData gridData = new GridData();
//		gridData.verticalAlignment = GridData.FILL;
//		gridData.horizontalSpan = 2;
//		gridData.grabExcessHorizontalSpace = true;
//		gridData.grabExcessVerticalSpace = true;
//		gridData.horizontalAlignment = GridData.FILL;
//		viewer.getControl().setLayoutData(gridData);
//	}
//
//	// This will create the columns for the table
//	private void createColumns(final Composite parent, final TableViewer viewer) {
//		String[] titles = { "文件序号", "文件类别", "文件相对路径", "已传输否？" };
//		int[] bounds = { 50, 50, 700, 50 };
//
//		// First column is for the File NO.
//		TableViewerColumn col = createTableViewerFixedColumn(titles[0], bounds[0], 0);
//		col.setLabelProvider(new ColumnLabelProvider() {
//			@Override
//			public String getText(Object element) {
//				FileListItem item = (FileListItem) element;
//				return String.valueOf(item.getFileNo());
//			}
//		});
//
//		// Second column is for the File Category
//		col = createTableViewerFixedColumn(titles[1], bounds[1], 1);
//		col.setLabelProvider(new ColumnLabelProvider() {
//			@Override
//			public String getText(Object element) {
//				FileListItem item = (FileListItem) element;
//				return item.getFileCat();
//			}
//		});
//
//		// now the File Relative Path
//		col = createTableViewerColumn(titles[2], bounds[2], 2);
//		col.setLabelProvider(new ColumnLabelProvider() {
//			@Override
//			public String getText(Object element) {
//				FileListItem item = (FileListItem) element;
//				return item.getRpath();
//			}
//		});
//
//		// now the status delivered
//		col = createTableViewerFixedColumn(titles[3], bounds[3], 3);
//		col.setLabelProvider(new ColumnLabelProvider() {
//			@Override
//			public String getText(Object element) {
//				return null;
//			}
//
//			@Override
//			public Image getImage(Object element) {
//				if (((FileListItem) element).isDelivered()) {
//					return CHECKED;
//				} else {
//					return UNCHECKED;
//				}
//			}
//		});
//
//	}
//
//	private TableViewerColumn createTableViewerFixedColumn(String title, int bound, final int colNumber) {
//		final TableViewerColumn viewerColumn = new TableViewerColumn(viewer, SWT.NONE);
//		final TableColumn column = viewerColumn.getColumn();
//		column.setText(title);
//		column.setWidth(bound);
//		column.setResizable(true);
//		column.setMoveable(true);
//		column.setAlignment(SWT.CENTER);
//		return viewerColumn;
//	}
//
//	private TableViewerColumn createTableViewerColumn(String title, int bound, final int colNumber) {
//		final TableViewerColumn viewerColumn = new TableViewerColumn(viewer, SWT.NONE);
//		final TableColumn column = viewerColumn.getColumn();
//		column.setText(title);
//		column.setWidth(bound);
//		column.setResizable(true);
//		column.setMoveable(true);
//		column.setAlignment(SWT.LEFT);
//		return viewerColumn;
//	}
//
//	private class FileListItemFilter extends ViewerFilter {
//
//		private String searchString;
//
//		public void setSearchText(String s) {
//			// ensure that the value can be used for matching
//			this.searchString = ".*" + s + ".*";
//		}
//
//		@Override
//		public boolean select(Viewer viewer, Object parentElement, Object element) {
//			if (this.searchString == null || this.searchString.length() == 0) {
//				return true;
//			}
//			FileListItem item = (FileListItem) element;
//			if (String.valueOf(item.getFileNo()).matches(searchString)) {
//				return true;
//			}
//			if (item.getFileCat().matches(searchString)) {
//				return true;
//			}
//			if (item.getRpath().matches(searchString)) {
//				return true;
//			}
//
//			return false;
//		}
//
//	}

}
