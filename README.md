
# Cat Up

Cat Up is a JavaFX desktop app that shows an animated piel cat when a new app process starts or a new file appears in your Downloads folder. The cat announces the activity in a speech bubble then stays on screen until you click it. You can also view recent notifications in the Activity screen.

## Run it locally

Use JDK 21. Open the project as a Maven project in IntelliJ IDEA and run `fi.jyu.prg2.starvera.cat_up.Main`.

## Customize your cat

Open **Customize** choose a cat colour and a speech-bubble font then click **Save & Preview**. Your choises are saved in `.cat-up.properties` in your home directory and restored the next time you start the app. If a selected font is unavailable on your computer JavaFX uses a fallback font.
