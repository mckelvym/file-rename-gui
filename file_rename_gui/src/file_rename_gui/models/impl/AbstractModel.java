/**
 * 
 */
package file_rename_gui.models.impl;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import com.google.common.base.Objects;

import file_rename_gui.models.IModel;

/**
 * @author mckelvym
 * 
 */
public abstract class AbstractModel implements IModel
{
	protected PropertyChangeSupport	m_PropertyListeners;

	/**
	 * 
	 */
	public AbstractModel()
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
	 * @see file_rename_gui.models.IModel#getModelName()
	 */
	@Override
	public String getModelName()
	{
		return Objects.toStringHelper(this).toString();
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

	/*
	 * (non-Javadoc)
	 * @see file_rename_gui.util.IPropertyChangeListenable#hasListeners()
	 */
	@Override
	public boolean hasListeners()
	{
		return getPropertyChangeListeners().length > 0;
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

}
