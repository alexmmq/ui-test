# UI Autotests (DuckDuckGo Web + Wikipedia Android)

Стек:
- Java 11+
- Maven
- Selenium WebDriver + TestNG (Web)
- Appium Java Client + TestNG (Mobile)

## Требования
- JDK 11+
- Maven 3.8+
- Chrome или Firefox
- Android Studio + Android Emulator
- Appium Server (локально) + UiAutomator2 driver
- Установленное приложение Wikipedia на эмуляторе (Play Store или APK)

## Конфигурация
`src/test/resources/config.properties`

### Web
- web.baseUrl=https://duckduckgo.com/
- web.browser=chrome|firefox
- web.headless=true|false

### Mobile
- appium.serverUrl=http://127.0.0.1:4723
- wiki.appPackage=org.wikipedia
- wiki.appActivity=org.wikipedia.main.MainActivity

## Запуск Web тестов (DuckDuckGo)

```mvn -Dtest=DuckDuckGoWebTests test```

## Запуск Mobile тестов (Wikipedia)

1) Запустить Android Emulator

2) Запустить Appium:

```appium --address 127.0.0.1 --port 4723```

3) Убедиться что UiAutomator2 установлен:

```appium driver install uiautomator2```

4) Запуск:

```mvn -Dtest=WikipediaMobileTests test```

### Запуск всего набора (web + mobile)

```mvn test```

### Тестовые сценарии 
Web (DuckDuckGo) — 4 сценария
- Открытие главной страницы (проверка заголовка/доступности поиска)
- Поиск запроса и проверка, что есть результаты
- Переход по первому результату и проверка, что мы ушли с duckduckgo.com
- Проверка доступности вкладки Images (или наличие результатов)

Mobile (Wikipedia Android) — 3 сценария
- Открытие приложения и проверка главного экрана
- Поиск статьи, открытие, проверка заголовка
- Прокрутка статьи и проверка, что заголовок не “сломался”