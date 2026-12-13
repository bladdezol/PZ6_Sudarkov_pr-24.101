# ПЗ-6 — работа с Jetpack Compose

На одном экране размещены результаты уроков 6–10:
- состояние и `TextField`;
- `Checkbox`;
- счётчик, демонстрирующий recomposition;
- `remember` и `mutableStateOf` с раскрывающимся пояснением;
- список сообщений;
- Material 3, пользовательские цвета, шрифт и светлая/тёмная тема.

Откройте проект в Android Studio и запустите `app`.
## Сборка и запуск

Требования: JDK 17, Android SDK 35 и доступ к интернету при первой сборке. В проекте закреплён Gradle 8.9.

- Windows: `gradlew.bat assembleDebug`
- macOS/Linux: `./gradlew assembleDebug`

При первом запуске скрипт скачает Gradle 8.9 в каталог пользователя, затем Gradle загрузит необходимые Android-плагины и библиотеки. APK после успешной сборки появится в `app/build/outputs/apk/debug/app-debug.apk`.

Примечание: `gradlew` и `gradlew.bat` в этом комплекте — лёгкие загрузчики Gradle, которые запускают саму дистрибуцию напрямую; стандартный `gradle-wrapper.jar` не используется.
