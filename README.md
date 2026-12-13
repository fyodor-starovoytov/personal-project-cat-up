# Cat Up

Cat Up is a JavaFX desktop app that shows an animated pixel cat when a new app process starts or a new file appears in your Downloads folder. The cat announces what happened in a speech bubble and stays on screen until you click it.

## Run it locally

Use JDK 25. Open the project as a Maven project in IntelliJ IDEA and run `fi.jyu.prg2.starvera.cat_up.Main`.

## Main menu

**Customize** opens the cat settings, **Choose** controls what the app monitors, and **Activity** shows the notifications from the current session.

![Blue main menu with Customize, Choose, and Activity](docs/screenshots/main-menu.png)

## Customize your cat

Choose Brown, Black, or White and one of the three speech-bubble fonts. To save that combination, click **Save Preset**. Enter a name, select one of the four slots, and click **Confirm**. Saving to an occupied slot replaces that preset.

![Customization screen with colour, font, and preset controls](docs/screenshots/customize.png)

![Save Preset window with a name field and four slots](docs/screenshots/cat-create.png)

Presets are saved in `.cat.properties` in your home directory. Open **Load Preset** to fill in the colour and font controls from a saved preset. Reopen **Customize** if you just saved a preset and it is not in the menu yet.

## Choose what to monitor

Use the checkboxes in **Choose** to turn app-start and Downloads notifications on or off. You can also include system processes when app-start monitoring is enabled. Changes take effect when you click the checkboxes.

![Tracking options for apps, system processes, and Downloads](docs/screenshots/tracking-options.png)

## Notifications and activity

To try a notification, launch an app that is not already running or add a new file to your Downloads folder with the matching option enabled. The cat can appear while the main window is minimized. Click the cat to make it walk off the screen.

![Cat popup announcing an app launch](docs/screenshots/cat-popup.png)

Open **Activity** to see what the app detected and when. The screenshot shows two example entries. The list resets when you restart the app.

![Activity view with example app and download notifications](docs/screenshots/activity.png)
