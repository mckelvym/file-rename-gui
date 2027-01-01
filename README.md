# File Rename GUI

## About

Eclipse RCP version of the file renamer, with a model-view-presenter structure.

## Context

This repository has three Eclipse projects:

- [`file_rename_gui`](file_rename_gui): the plug-in with the application and the view.
- [`guava`](guava): Guava 11.0.2 as a plug-in.
- [`org.apache.log4j`](org.apache.log4j): log4j 1.2.16 as a plug-in.

The work stopped at an early stage. The application does not rename files yet.

## Structure

![The File Renamer window](doc/file-rename-gui.png)

The plug-in uses a model-view-presenter structure:

- [`models`](file_rename_gui/src/file_rename_gui/models): the model interface `IModel`, with `AbstractModel` and an empty model.
- [`views`](file_rename_gui/src/file_rename_gui/views): the view interfaces, and [`FileRenameView`](file_rename_gui/src/file_rename_gui/views/impl/FileRenameView.java) with a button **Add files...** and a table. `AbstractViewPart` has helper methods for file dialogs and messages.
- [`presenters`](file_rename_gui/src/file_rename_gui/presenters): `AbstractPresenter` connects a model and a view. `FileRenamePresenter` is the presenter for the view.
- [`managers/Manager`](file_rename_gui/src/file_rename_gui/managers/Manager.java) makes the presenters.

Models and views can send property change events (`IPropertyChangeListenable`). When you drop files on the table, the table shows their paths.

## Run File Rename GUI on macOS

These steps use macOS on Apple silicon and the latest release of the [Eclipse platform](https://download.eclipse.org/eclipse/downloads/). Step 2 finds the latest release. Step 4 finds the Java version that this release needs.

Before you start, clone this repository. Do all the steps in the same terminal window.

1. Make an empty folder and go to it:

   ```sh
   mkdir file-rename-gui-run
   cd file-rename-gui-run
   ```

2. Find the name of the latest Eclipse release:

   ```sh
   ECLIPSE_BUILD=$(curl -s https://download.eclipse.org/eclipse/downloads/data.json | grep -oE 'R-[0-9.]+-[0-9]{12}' | head -1)
   ECLIPSE_VERSION=$(echo "$ECLIPSE_BUILD" | cut -d- -f2)
   echo "$ECLIPSE_BUILD"
   ```

3. Download the Eclipse platform and extract it:

   ```sh
   curl -L -O "https://download.eclipse.org/eclipse/downloads/drops4/$ECLIPSE_BUILD/eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   tar -xzf "eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   ```

4. Find the Java version that Eclipse needs, and find a JDK for it:

   ```sh
   ECLIPSE="$PWD/Eclipse.app/Contents/Eclipse"
   JAVA_VERSION=$(grep -o 'requiredJavaVersion=[0-9]*' "$ECLIPSE/eclipse.ini" | cut -d= -f2)
   JDK_HOME=$(/usr/libexec/java_home -v "$JAVA_VERSION+")
   JDK_VERSION=$("$JDK_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.specification.version/ {print $2}')
   echo "Eclipse needs Java $JAVA_VERSION. The JDK is version $JDK_VERSION: $JDK_HOME"
   ```

   The JDK version must be equal to or more than the Java version. If it is less, install a JDK of the necessary version, for example from [Amazon Corretto](https://aws.amazon.com/corretto/) or [Eclipse Temurin](https://adoptium.net/temurin/releases/). Then do this step again. If no applicable JDK is installed, `java_home` gives a different JDK and shows no error. If you extracted the JDK from a `.tar.gz` file, set `JDK_HOME` to its `Contents/Home` folder after this step.

5. Set `REPO` to the path of your clone:

   ```sh
   REPO=~/file-rename-gui
   ```
6. Copy the bundles that the plug-in needs to the `dropins` folder of Eclipse:

   ```sh
   mkdir -p "$ECLIPSE/dropins"
   cp -R "$REPO/guava" "$REPO/org.apache.log4j" "$ECLIPSE/dropins/"
   ```

7. Compile the plug-in:

   ```sh
   PLUGIN="$REPO/file_rename_gui"
   ECLIPSE_JARS=$(find "$ECLIPSE/plugins" -name '*.jar' | tr '\n' ':')
   mkdir -p build/classes
   "$JDK_HOME/bin/javac" -nowarn -cp "$ECLIPSE_JARS:$(find "$REPO/guava" -name '*.jar' | tr '\n' ':'):$(find "$REPO/org.apache.log4j" -name '*.jar' | tr '\n' ':')" -d build/classes $(find "$PLUGIN/src" -name '*.java')
   ```

8. Make the plug-in jar and copy it to the `dropins` folder of Eclipse:

   ```sh
   (cd "$PLUGIN" && cp -R plugin.xml META-INF icons splash.bmp "$OLDPWD/build/classes/")
   (cd build/classes && "$JDK_HOME/bin/jar" cfm ../file_rename_gui_1.0.0.jar META-INF/MANIFEST.MF .)
   mkdir -p "$ECLIPSE/dropins"
   cp build/file_rename_gui_1.0.0.jar "$ECLIPSE/dropins/"
   ```

   The files in the jar are the files that `build.properties` of the plug-in names.

9. Start File Rename GUI:

   ```sh
   Eclipse.app/Contents/MacOS/eclipse -vm "$JDK_HOME/lib/libjli.dylib" -application file_rename_gui.application -product file_rename_gui.product -data "$PWD/workspace"
   ```

   Use the two options `-application` and `-product`. Without `-application`, Eclipse starts its own workbench.

10. If the window does not come to the front, click **Eclipse** in the Dock.

These steps were tested on macOS 26.7 with Eclipse 4.42 and Temurin JDK 25.0.5.

Known limitations:

- The button **Add files...** does nothing.
- The table has no columns with names. It shows only the paths of dropped files.
- `build.properties` does not include a log4j settings file, so the application uses the basic log4j settings.

## Credits

- The images in [`file_rename_gui/icons`](file_rename_gui/icons) and `splash.bmp` are from the Eclipse RCP application templates, under the Eclipse Public License.
