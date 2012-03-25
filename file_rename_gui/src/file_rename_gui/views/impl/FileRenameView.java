package file_rename_gui.views.impl;

import org.apache.log4j.Logger;
import org.eclipse.jface.viewers.ArrayContentProvider;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.ViewerDropAdapter;
import org.eclipse.swt.SWT;
import org.eclipse.swt.dnd.DND;
import org.eclipse.swt.dnd.FileTransfer;
import org.eclipse.swt.dnd.TextTransfer;
import org.eclipse.swt.dnd.Transfer;
import org.eclipse.swt.dnd.TransferData;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Table;

import com.google.common.base.Objects;

import file_rename_gui.views.IFileRenameView;

/**
 * 
 * @author mckelvym
 * 
 */
public class FileRenameView extends AbstractViewPart implements IFileRenameView
{
	public static final String	ID	= FileRenameView.class.getName()
											.toLowerCase();
	private static final Logger	log	= Logger.getLogger(FileRenameView.class);
	private Table				m_Table;
	protected TableViewer		m_TableViewer;
	protected Button			m_AddFilesButton;

	public FileRenameView()
	{

	}

	/**
	 * This is a callback that will allow us to create the viewer and initialize
	 * it.
	 */
	@Override
	public void createPartControl(final Composite p_Parent)
	{
		p_Parent.setLayout(new GridLayout(2, false));

		m_AddFilesButton = new Button(p_Parent, SWT.NONE);
		m_AddFilesButton.setText("Add files...");

		new Label(p_Parent, SWT.NONE);

		m_TableViewer = new TableViewer(p_Parent, SWT.V_SCROLL | SWT.BORDER
				| SWT.FULL_SELECTION);
		m_Table = m_TableViewer.getTable();
		m_Table.setHeaderVisible(true);
		m_Table.setLinesVisible(true);
		m_Table.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true, 2, 1));
		m_TableViewer.setContentProvider(ArrayContentProvider.getInstance());

		m_TableViewer.addDropSupport(DND.DROP_MOVE | DND.DROP_COPY
				| DND.DROP_LINK | DND.DROP_DEFAULT, new Transfer[] {
				TextTransfer.getInstance(), FileTransfer.getInstance() },
				new ViewerDropAdapter(m_TableViewer)
				{

					@Override
					public boolean performDrop(final Object data)
					{
						final String[] stringData = (String[]) data;
						m_TableViewer.setInput(stringData);
						return true;
					}

					@Override
					public boolean validateDrop(final Object target,
							final int operation, final TransferData transferType)
					{
						log.info(Objects.toStringHelper("Validating Drop")
								.add("target", target)
								.add("operation", operation)
								.add("transferType", transferType).toString());
						return true;
					}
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