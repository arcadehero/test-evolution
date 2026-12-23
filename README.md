# Эволюция теста

Проект на Java 21, Gradle 9.6.0, JUnit 5 и Selenide. Набор включает 10 браузерных тестов для приложения на autotests.ai. Восемь проверяют вход и валидацию формы, два — главную страницу с авторизацией и без неё.

Harness включает инструкции агента в [AGENTS.md](AGENTS.md), навык [create-ui-test](.agents/skills/create-ui-test/SKILL.md) и скрипты в [tools](tools).

## Запуск

Из корня проекта в POSIX Shell, например Git Bash на Windows:

```sh
sh tools/versions.sh
sh tools/run-tests.sh list
sh tools/run-tests.sh --allow-sut all
```

Нужны Java 21, Gradle 9.6.0, Chrome, совместимый ChromeDriver и зависимости в локальном кэше Gradle. Скрипт запускает Gradle в офлайн-режиме для зависимостей. Флаг `--allow-sut` подтверждает разрешение на обращение к autotests.ai. [Подробности запуска](knowledge/testing/run-tests.md)

## Последний прогон

`sh tools/run-tests.sh --allow-sut all` завершился с кодом `0` за 38 секунд. Выполнено 10, прошло 10, упало 0, пропущено 0.

В журнале Gradle: `tests.LoginTest` — 8 тестов, `tests.HomeTest` — 2 теста. Версии прогона: Java 21.0.8, Gradle 9.6.0, Chrome 159.0.8154.113.

## Итог домашнего задания

Сверил шаги, тестовые данные, ожидаемые результаты и порядок проверок всех 10 сценариев. [Эталон start.qa.guru](https://start.qa.guru/js/test-evolution-map.js)

- При генерации использовал навык [create-ui-test](.agents/skills/create-ui-test/SKILL.md) и файлы [architecture/overview.md](knowledge/architecture/overview.md), [architecture/test-data.md](knowledge/architecture/test-data.md), [pageobjects/style.md](knowledge/pageobjects/style.md) и [testing/assertions.md](knowledge/testing/assertions.md) из каталога `knowledge`.
- При запуске использовал [testing/run-tests.md](knowledge/testing/run-tests.md) и [stack/versions.md](knowledge/stack/versions.md) из `knowledge`.

Фрагмент журнала агента:

```text
+ gradle --offline test
BUILD SUCCESSFUL in 38s
tools/run-tests.sh --allow-sut all exit=0
tests.HomeTest tests=2 failures=0 errors=0 skipped=0
tests.LoginTest tests=8 failures=0 errors=0 skipped=0
```
