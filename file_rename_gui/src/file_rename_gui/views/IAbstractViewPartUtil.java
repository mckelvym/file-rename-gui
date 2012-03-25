package file_rename_gui.views;

import org.eclipse.swt.SWT;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.ui.IViewPart;

import file_rename_gui.views.impl.AbstractViewPart;

/**
 * Interface for any class that may wish to utilize common user-facing methods.
 * The class that implements this interface can make use of the
 * {@link AbstractViewPart} static methods
 * 
 * @author mckelvym
 * 
 */
public interface IAbstractViewPartUtil extends IViewPart
{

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
	public Boolean askYesNo(final String p_Title, final String p_Message);

	/**
	 * Get the shell associated with the active workbench window. Caller should
	 * have access to UI thread.
	 * 
	 * @return null if UI thread not accessible or shell could not be found.
	 */
	public abstract Shell getShell();

	/**
	 * Convenience method to open a simple Yes/No question dialog.
	 * 
	 * @param p_Title
	 *            the dialog's title, or null if none
	 * @param p_Message
	 *            the message
	 * @return true if the user presses the Yes button, false otherwise
	 */
	public abstract Boolean openQuestion(final String p_Title,
			final String p_Message);

	/**
	 * Show an error dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	public abstract void showErrorDialog(final String p_Message);

	/**
	 * Show an error dialog to the user with the given message.
	 * 
	 * @param p_Title
	 * @param p_Message
	 */
	public abstract void showErrorDialog(final String p_Title,
			final String p_Message);

	/**
	 * Shows an open directory dialog.
	 * 
	 * @param p_Title
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	public abstract String showFilePathPrompt(final String p_Title,
			final String p_FilterPath);

	/**
	 * Shows an open directory dialog.
	 * 
	 * @param p_Title
	 * @param p_Message
	 * @param p_FilterPath
	 *            Default system-dependent filter path to start in, or null.
	 * @return
	 */
	public abstract String showFilePathPrompt(final String p_Title,
			final String p_Message, final String p_FilterPath);

	/**
	 * Show a file prompt with the given title and style
	 * 
	 * @param p_Title
	 * @param p_Style
	 *            {@link SWT#OPEN} or {@link SWT#SAVE}
	 * @return
	 */
	public abstract String showFilePrompt(final String p_Title,
			final int p_Style);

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
	public abstract String showFilePrompt(final String p_Title,
			final int p_Style, final String[] p_FilterNames,
			final String[] p_FilterExtensions, final String p_FilterPath);

	/**
	 * Show an information dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	public abstract void showInfoDialog(final String p_Message);

	/**
	 * Show an information dialog to the user with the given message.
	 * 
	 * @param p_Title
	 * @param p_Message
	 */
	public abstract void showInfoDialog(final String p_Title,
			final String p_Message);

	/**
	 * File dialog for selecting multiple files.
	 * 
	 * @param p_Title
	 * @return
	 */
	public abstract String[] showMultiFilePrompt(final String p_Title);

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
	public abstract String[] showMultiFilePrompt(final String p_Title,
			final String[] p_FilterNames, final String[] p_FilterExtensions,
			final String p_FilterPath);

	/**
	 * Show a warning dialog to the user with the given message.
	 * 
	 * @param p_Message
	 */
	public abstract void showWarningDialog(final String p_Message);
}