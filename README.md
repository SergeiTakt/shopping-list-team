# Shopping List

Android-приложение для ведения списка покупок. Проект позволяет:
- создавать и редактировать несколько списков покупок;
- добавлять, изменять и удалять товары в выбранном списке;
- отмечать и сортировать товары;
- работать с локальным хранением данных без подключения к серверу.

## Использованные технологии и библиотеки

### Основной стек
- **Kotlin**
- **Android SDK**
- **Jetpack Compose** (UI)
- **Jetpack Navigation Compose** (навигация)
- **Material 3** (дизайн-система)

### Архитектура и данные
- **Room** (локальная база данных)
- **Koin** (dependency injection)
- **Kotlin Coroutines** (асинхронность)
- **kotlinx.collections.immutable** (immutable-коллекции)

### Сериализация и маршруты
- Для типобезопасной навигации используются `@Serializable` модели роутов (Navigation Compose + Kotlin Serialization).

### Качество кода
- **Detekt** (статический анализ)

### Release
В проекте настроен `release` build type:
- `isMinifyEnabled = false`;
- подключены правила ProGuard (`proguard-android-optimize.txt` и `proguard-rules.pro`).

Команда сборки:
```bash
./gradlew assembleRelease
```
