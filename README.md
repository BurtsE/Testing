# 🧪 UI-тестирование Wikipedia (Selenium + Appium)

Этот проект содержит автоматизированные UI-тесты для:

- **Веб-сайта Wikipedia** — с использованием **Selenium + TestNG**
- **Android-приложения Wikipedia** — с использованием **Appium + TestNG**

---

## 📂 Структура проекта
```
test/
├── java/
│   └── com/
│       └── uitesting/
│           ├── mobile/
│           │   ├── config/        ← Конфигурация для мобильных тестов
│           │   ├── driver/        ← Инициализация AppiumDriver
│           │   ├── pages/         ← Page Object'ы для Android-приложения
│           │   └── tests/         ← Тестовые классы (mobile)
│           └── web/
│               ├── config/        ← Конфигурация для веб-тестов
│               ├── driver/        ← Инициализация WebDriver (Chrome/Firefox/Edge)
│               ├── pages/         ← Page Object'ы для сайта
│               └── tests/         ← Тестовые классы (web)
└── resources/
    └── testng.xml                 ← TestNG-сьют с группами 'web' и 'mobile'
```
## 🛠️ Требования

- **JDK 11 или выше**
- **Maven 3.8+**
- **Браузер**: Chrome (по умолчанию), также поддерживаются Firefox и Edge
- Для мобильных тестов:
    - Установленный **Android SDK**
    - Запущенный **Appium Server**
    - Установленное приложение **Wikipedia** (`org.wikipedia`) на эмуляторе или устройстве

---

## 🌍 Необходимые переменные окружения

```bash
    export ANDROID_HOME="$HOME/Library/Android/sdk"
    export ANDROID_SDK_ROOT="$ANDROID_HOME"
    export PATH="$PATH:$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator"
```


---

## 🌐 Веб-тесты (Selenium)

### ✅ Сценарии
- Открытие главной страницы английской Wikipedia
- Поиск статьи «Wikipedia»
- Проверка блока «Today’s featured article» (Избранная статья дня)
- Открытие случайной статьи

### ▶️ Запуск только веб-тестов
```bash
mvn test -Dgroups=web