/*******************************************************************************
 * Copyright (c) 2000, 2019 IBM Corporation and others.
 *
 * This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License 2.0
 * which accompanies this distribution, and is available at
 * https://www.eclipse.org/legal/epl-2.0/
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *     IBM Corporation - initial API and implementation
 *     vogella GmbH - Bug 287303 - [patch] Add Word Wrap action to Console View
 *     Paul Pazderski  - Bug 550621 - improved verification of user input
 *******************************************************************************/
package cn.bbstone.e4.ui.log.views;

import org.eclipse.swt.widgets.Composite;
import org.eclipse.ui.console.IOConsole;
import org.eclipse.ui.console.IScrollLockStateProvider;
import org.eclipse.ui.console.TextConsole;
import org.eclipse.ui.internal.console.IOConsoleViewer;

/**
 * 
 * and will change other part for E4 used.
 * 
 * Viewer used to display an {@link IOConsole}.
 *
 * @since 3.1
 * @see org.eclipse.ui.internal.console.IOConsoleViewer
 * 
 * 
 * NOTICE: this source file is copy from {@link org.eclipse.ui.internal.console.IOConsoleViewer}, 
 * 	and adapted to match E4 application model.
 * 
 * 
 */
@SuppressWarnings("restriction")
public class LogsIOConsoleViewer extends IOConsoleViewer {

	/**
	 * Constructs a new viewer in the given parent for the specified console.
	 *
	 * @param parent  the containing composite
	 * @param console the IO console
	 */
	public LogsIOConsoleViewer(Composite parent, TextConsole console) {
		super(parent, console);
	}
	
	public LogsIOConsoleViewer(Composite parent, LogsIOConsole console) {
		super(parent, console);
	}

	/**
	 * Constructs a new viewer in the given parent for the specified console.
	 *
	 * @param parent                  the containing composite
	 * @param console                 the IO console
	 * @param scrollLockStateProvider the scroll lock state provider
	 * @since 3.6
	 */
	public LogsIOConsoleViewer(Composite parent, TextConsole console,
			IScrollLockStateProvider scrollLockStateProvider) {
		super(parent, console, scrollLockStateProvider);
	}

	@Override
	public boolean isAutoScroll() {
		return super.isAutoScroll();
	}

	@Override
	public void setAutoScroll(boolean scroll) {
		super.setAutoScroll(scroll);
	}

	@Override
	public boolean isWordWrap() {
		return super.isWordWrap();
	}

	@Override
	public void setWordWrap(boolean wordwrap) {
		super.setWordWrap(wordwrap);
	}

	@Override
	public void setReadOnly() {
		super.setReadOnly();
	}

	@Override
	public boolean isReadOnly() {
		return super.isReadOnly();
	}

	
}
