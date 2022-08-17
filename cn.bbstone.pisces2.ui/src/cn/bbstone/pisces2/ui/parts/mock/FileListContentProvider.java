package cn.bbstone.pisces2.ui.parts.mock;

import java.util.List;

import org.eclipse.jface.viewers.IStructuredContentProvider;
import org.eclipse.jface.viewers.Viewer;

import cn.bbstone.pisces2.model.FileListItem;
import cn.bbstone.pisces2.model.FileListService;

public class FileListContentProvider implements IStructuredContentProvider {

	private FileListService fileListService;
			
	public FileListContentProvider(FileListService fileListService) {
		this.fileListService = fileListService;
	}

	@Override
	public Object[] getElements(Object inputElement) {
		List<FileListItem> fileListItems = fileListService.findAll();
		return fileListItems.stream().toArray(FileListItem[]::new);
	}
	
	public void dispose() {
	}

	public void inputChanged(Viewer viewer, Object oldInput, Object newInput) {
	}
	

}
