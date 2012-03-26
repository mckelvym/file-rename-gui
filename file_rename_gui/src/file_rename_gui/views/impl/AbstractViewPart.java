package file_rename_gui.views.impl;

/**
 * 
 */

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.File;

import org.eclipse.core.runtime.IProgressMonitor;
import org.eclipse.core.runtime.IStatus;
import org.eclipse.core.runtime.Status;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.DirectoryDialog;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.ui.PlatformUI;
import org.eclipse.ui.part.ViewPart;
import org.eclipse.ui.progress.UIJob;

import file_rename_gui.views.IView;

/**
 * View/UI related utility methods
 * 
 * @author mckelvym
 */
public abstract class AbstractViewPart extends ViewPart implements IView
{
	protected PropertyChangeSupport	m_PropertyListeners;

	public AbstractViewPart()
	{
		m_PropertyListeners = new PropertyChangeSupport(this);
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * file_rename_gui.util.IPropertyChangeListenable#addPropertyChangeListener
	 * (java.beans.PropertyChangeListener)
	 */
	@Override
	public void addPropertyChangeListener(final PropertyChangeListener listener)
	{
		m_PropertyListeners.addPropertyChangeListener(listener);
	}

	/**
	 * Open a YES/NO Question dialog to the user displaying the given message
	 * and customized title.
	 * 
	 * @param p_Title
	 *            The title to display instead of the standard one.
	 * @param p_Message
	 *            The message to show to the user.
	 * @return True if user clicked yes, false if they did not click yes.
	 */
	@Override
	public Boolean askYesNo(final String p_Title, final String p_Message)
	{
		final MessageBox messageBox = new MessageBox(getShell(),
				SWT.ICON_QUESTION | SWT.YES | SWT.NO);
		messageBox.setMessage(p_Message);
		messageBox.setText(p_Title);
		final int response = messageBox.open();
		if (response == SWT.YES)
		{
			return true;
		}
		else
		{
			return false;
		}
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * file_rename_gui.util.IPropertyChangeListenable#firePropertyChange(java
	 * .lang.String, java.lang.Object, java.lang.Object)
	 */
	@Override
	public void firePropertyChange(final String propertyName,
			final Object oldValue, final Object newValue)
	{
		m_PropertyListeners
				.firePropertyChange(propertyName, oldValue, newValue);
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * file_rename_gui.util.IPropertyChangeListenable#getPropertyChangeListeners
	 * ()
	 */
	@Override
	public PropertyChangeListener[] getPropertyChangeListeners()
	{
		return m_PropertyListeners.getPropertyChangeListeners();
	}

	/**
	 * Get the shell associated with the active workbench window. Caller should
	 * have access to UI thread.
	 * 
	 * @return null if UI thread not accessible or shell could not be found.
	 */
	@Override
	public Shell getShell()
	{
		Shell shell = null;
		if (PlatformUI.getWorkbench().getActiveWorkbenchWindow() != null)
		{
			shell = PlatformUI.getWorkbench().getActiveWorkbenchWindow()
					.getShell();
		}
		else if (PlatformUI.getWorkbench().getWorkbenchWindows().length > 0)
		{
			shell = PlatformUI.getWorkbench().getWorkbenchWindows()[0]
					.getShell();
		}
		if (shell == null)
		{
			shell = PlatformUI.getWorkbench().getDisplay().getActiveShell();
		}
		if (shell == null
				&& PlatformUI.getWorkbench().getDisplay().getShells().length > 0)
		{
			shell = PlatformUI.getWorkbench().getDisplay().getShells()[0];
		}
		return shell;
	}

	/*
	 * (non-Javadoc)
	 * @see file_rename_gui.util.IPropertyChangeListenable#hasListeners()
	 */
	@Override
	public boolean hasListeners()
	{
		return getPropertyChangeListeners().length > 0;
	}

	/**
	 * Convenience method to open a simple Yes/No question dialog.
	 * 
	 * @param p_Title
	 *            the dialog's title, or null if none
	 * @param p_Message
	 *            the message
	 * @return true if the user presses the Yes button, false otherwise
	 */
	@Override
	public Boolean openQuestion(final String p_Title, final String p_Message)
	{
		return MessageDialog.openQuestion(getShell(), p_Title, p_Message);
	}

	/*
	 * (non-Javadoc)
	 * @see
	 * file_rename_gui.util.IPropertyChangeListenable#removePropertyChangeListener
	 * (java.beans.PropertyChangeListener)
	 */
	@Override
	public void removePropertyChangeListener(
			final PropertyChangeListener listener)
	{
		m_PropertyListeners.removePropertyChangeListener(listener);
	}

	protected void showDialog(final int p_Style, final String p_Title,
			final String p_Message)
	{
		if (p_Message != null)
		{
			new UIJob("")
			{
				@Override
				public IStatus runInUIThread(final IProgressMonitor monitor)
				{
					final MessageBox mb = new MessageBox(getShell(), p_Style);
					if (p_Title != null)
					{
						mb.setText(p_Title);
					}
					mb.setMessage(p_Message);
					mb.open();
					return Status.OK_STATUS;
				}

			}.schedule();
		}
	}

	/**
	 * Show an error dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	@Override
	public void showErrorDialog(final String p_Message)
	{
		showDialog(SWT.ICON_ERROR | SWT.OK, "Error", p_Message);
	}

	/**
	 * Show an error dialog to the user with the given message.
	 * 
	 * @param p_Title
	 * @param p_Message
	 */
	@Override
	public void showErrorDialog(final String p_Title, final String p_Message)
	{
		showDialog(SWT.ICON_ERROR | SWT.OK, p_Title, p_Message);
	}

	/**
	 * Shows an open directory dialog.
	 * 
	 * @param p_Title
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	@Override
	public String showFilePathPrompt(final String p_Title,
			final String p_FilterPath)
	{
		final DirectoryDialog dd = new DirectoryDialog(getShell(), SWT.OPEN);
		dd.setText(p_Title);
		dd.setMessage("Select a Folder to Save the Output");
		dd.setFilterPath(p_FilterPath);
		final String path = dd.open();

		return path;
	}

	/**
	 * Shows an open directory dialog.
	 * 
	 * @param p_Title
	 * @param p_Message
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	@Override
	public String showFilePathPrompt(final String p_Title,
			final String p_Message, final String p_FilterPath)
	{
		final DirectoryDialog dd = new DirectoryDialog(getShell(), SWT.OPEN);
		dd.setText(p_Title);
		dd.setMessage(p_Message);
		dd.setFilterPath(p_FilterPath);
		final String path = dd.open();

		return path;
	}

	/**
	 * Show a file prompt with the given title and style
	 * 
	 * @param p_Title
	 * @param p_Style
	 *            {@link SWT#OPEN} or {@link SWT#SAVE}
	 * @return
	 */
	@Override
	public String showFilePrompt(final String p_Title, final int p_Style)
	{
		return showFilePrompt(p_Title, p_Style, null, null, null);
	}

	/**
	 * 
	 * @param p_Title
	 * @param p_Style
	 *            {@link SWT#OPEN} or {@link SWT#SAVE}
	 * @param p_FilterNames
	 *            Allowed file type descriptions.
	 * @param p_FilterExtensions
	 *            Allowed file type extensions.
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	@Override
	public String showFilePrompt(final String p_Title, final int p_Style,
			final String[] p_FilterNames, final String[] p_FilterExtensions,
			final String p_FilterPath)
	{
		final FileDialog fd = new FileDialog(getShell(), p_Style);
		fd.setText(p_Title);
		if (p_FilterExtensions != null)
		{
			fd.setFilterExtensions(p_FilterExtensions);
		}
		if (p_FilterNames != null)
		{
			fd.setFilterNames(p_FilterNames);
		}
		final String path = fd.open();

		return path;
	}

	/**
	 * Show an information dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	@Override
	public void showInfoDialog(final String p_Message)
	{
		showDialog(SWT.ICON_INFORMATION | SWT.OK, null, p_Message);
	}

	/**
	 * Show an information dialog to the user with the given message.
	 * 
	 * @param p_Title
	 * @param p_Message
	 */
	@Override
	public void showInfoDialog(final String p_Title, final String p_Message)
	{
		showDialog(SWT.ICON_INFORMATION | SWT.OK, p_Title, p_Message);
	}

	/**
	 * File dialog for selecting multiple files.
	 * 
	 * @param p_Title
	 * @return
	 */
	@Override
	public String[] showMultiFilePrompt(final String p_Title)
	{
		return showMultiFilePrompt(p_Title, null, null, null);
	}

	/**
	 * File dialog for selecting multiple files.
	 * 
	 * @param p_Title
	 * @param p_FilterNames
	 *            Allowed file type descriptions.
	 * @param p_FilterExtensions
	 *            Allowed file type extensions.
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	@Override
	public String[] showMultiFilePrompt(final String p_Title,
			final String[] p_FilterNames, final String[] p_FilterExtensions,
			final String p_FilterPath)
	{
		final FileDialog fd = new FileDialog(getShell(), SWT.MULTI);
		fd.setText(p_Title);
		fd.setFilterPath(p_FilterPath);
		if (p_FilterExtensions != null)
		{
			fd.setFilterExtensions(p_FilterExtensions);
		}
		if (p_FilterNames != null)
		{
			fd.setFilterNames(p_FilterNames);
		}
		final String path = fd.open();

		if (path != null)
		{
			// Append all the selected files. Since getFileNames() returns only
			// the names, and not the path, prepend the path, normalizing
			// if necessary
			StringBuffer buf = null;
			final String[] fileNames = fd.getFileNames();
			final String[] filePaths = new String[fileNames.length];

			for (int i = 0; i < fileNames.length; i++)
			{
				buf = new StringBuffer();
				buf.append(fd.getFilterPath());
				if (buf.charAt(buf.length() - 1) != File.separatorChar)
				{
					buf.append(File.separatorChar);
				}

				buf.append(fileNames[i]);
				filePaths[i] = buf.toString();
			}
			return filePaths;
		}
		return null;
	}

	/**
	 * Show a warning dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	@Override
	public void showWarningDialog(final String p_Message)
	{
		showDialog(SWT.ICON_WARNING | SWT.OK, "Warning", p_Message);
	}

}
