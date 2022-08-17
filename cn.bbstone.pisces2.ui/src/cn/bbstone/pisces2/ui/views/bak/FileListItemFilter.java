package cn.bbstone.pisces2.ui.views.bak;

import org.eclipse.jface.viewers.Viewer;
import org.eclipse.jface.viewers.ViewerFilter;

import cn.bbstone.pisces2.model.FileListItem;

//public class FileListItemFilter extends ViewerFilter {
//
//	private String searchString;
//
//	public void setSearchText(String s) {
//		// ensure that the value can be used for matching
//		this.searchString = ".*" + s + ".*";
//	}
//
//	@Override
//	public boolean select(Viewer viewer, Object parentElement, Object element) {
//		if (this.searchString == null || this.searchString.length() == 0) {
//			return true;
//		}
//		FileListItem item = (FileListItem) element;
//		if (String.valueOf(item.getFileNo()).matches(searchString)) {
//			return true;
//		}
//		if (item.getFileCat().matches(searchString)) {
//			return true;
//		}
//		if (item.getRpath().matches(searchString)) {
//			return true;
//		}
//
//		return false;
//	}
//
//}
