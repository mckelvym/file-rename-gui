package file_rename_gui.views;

import org.eclipse.swt.SWT;
import org.eclipse.swt.dnd.DND;
import org.eclipse.swt.dnd.DropTarget;
import org.eclipse.swt.dnd.DropTargetAdapter;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Text;
import org.eclipse.ui.part.ViewPart;

/**
 * 
 * @author mckelvym
 * 
 */
public class FileRenameView extends ViewPart implements IFileRenameView
{
	public static final String	ID	= FileRenameView.class.getName()
											.toLowerCase();

	private Text				text;

	public FileRenameView()
	{
	}

	/**
	 * This is a callback that will allow us to create the viewer and initialize
	 * it.
	 */
	@Override
	public void createPartControl(final Composite parent)
	{
		parent.setLayout(new GridLayout(2, false));

		final Label lblDirectory = new Label(parent, SWT.NONE);
		lblDirectory.setLayoutData(new GridData(SWT.RIGHT, SWT.CENTER, false,
				false, 1, 1));
		lblDirectory.setText("Directory:");

		text = new Text(parent, SWT.BORDER);
		text.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 1, 1));

		final DropTarget dropTarget = new DropTarget(text, DND.DROP_MOVE
				| DND.DROP_COPY | DND.DROP_DEFAULT);
		dropTarget.addDropListener(new DropTargetAdapter()
		{
		});
	}

	/**
	 * Passing the focus request to the viewer's control.
	 */
	@Override
	public void setFocus()
	{

	}
}