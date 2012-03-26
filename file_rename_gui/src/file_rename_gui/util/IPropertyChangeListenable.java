/**
 * 
 */
package file_rename_gui.util;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * This is an interface that other interfaces can extend and have a subset of
 * the {@link PropertyChangeSupport} methods added. The implementing class can
 * delegate to a private {@link PropertyChangeSupport} for implementing these
 * methods.
 * 
 * @author mckelvym
 * 
 */
public interface IPropertyChangeListenable
{
	/**
	 * Add a PropertyChangeListener to the listener list. The listener is
	 * registered for all properties. The same listener object may be added more
	 * than once, and will be called as many times as it is added. If listener
	 * is null, no exception is thrown and no action is taken.
	 * 
	 * @param listener
	 *            The PropertyChangeListener to be added
	 */
	public void addPropertyChangeListener(PropertyChangeListener listener);

	/**
	 * Report a bound property update to any registered listeners. No event is
	 * fired if old and new are equal and non-null.
	 * 
	 * @param propertyName
	 *            The programmatic name of the property that was changed.
	 * @param oldValue
	 *            The old value of the property.
	 * @param newValue
	 *            The new value of the property.
	 */
	public void firePropertyChange(String propertyName, Object oldValue,
			Object newValue);

	/**
	 * Returns an array of all the listeners that were added to the
	 * {@link PropertyChangeSupport} object with
	 * {@link #addPropertyChangeListener(PropertyChangeListener)}. If the
	 * calling method is interested in distinguishing the listeners then it must
	 * test each element to see if it's a PropertyChangeListenerProxy, perform
	 * the cast, and examine the parameter.
	 * 
	 * @return all of the {@link PropertyChangeListener}s added or an empty
	 *         array if no listeners have been added
	 */
	public PropertyChangeListener[] getPropertyChangeListeners();

	/**
	 * Check if there are any listeners.
	 * 
	 * @return true if there are one or more listeners
	 */
	public boolean hasListeners();

	/**
	 * Remove a PropertyChangeListener from the listener list. This removes a
	 * PropertyChangeListener that was registered for all properties. If
	 * listener was added more than once to the same event source, it will be
	 * notified one less time after being removed. If listener is null, or was
	 * never added, no exception is thrown and no action is taken.
	 * 
	 * @param listener
	 *            The PropertyChangeListener to be removed
	 */
	public void removePropertyChangeListener(PropertyChangeListener listener);
}
