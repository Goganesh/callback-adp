# Callback Adapter

Сервис принимает асинхронные callback-уведомления по операциям Клиента-ЮЛ, сохраняет исходный payload и нормализованные данные в БД, а затем отдает результат внутренним потребителям по `correlationId`.

## Назначение

Основной сценарий работы:

1. Внешняя система отправляет callback в API `/api/v4/organisation/callback/**`.
2. Сервис валидирует входной JSON.
3. Для callback с документами сервис декодирует `decryptedCbdcMessage` из Base64, валидирует XML по XSD и маппит XML в доменную модель.
4. Исходный callback сохраняется в `callback_response`.
5. Специализированные данные callback сохраняются в профильные таблицы.
6. Внутренний сервис получает результат через `/api/ms/v1/organisation/callback/{callbackType}?correlationId=...`.

## Технологии

- Java 21
- Spring Boot 4.0.6
- Spring Web, Validation, Security, Data JPA, Actuator
- Springdoc OpenAPI
- Liquibase
- Oracle Database
- H2 для тестов
- JAXB/XSD для XML-сообщений CBDC
- Maven Wrapper

## Структура проекта

```text
src/main/java/ru/unicredit/callbackadapter
├── api/callback/v4      # внешнее callback API
├── api/ms/v1            # внутреннее API чтения результатов callback
├── config               # безопасность, versioning, обработка ошибок, Jackson
├── entity               # JPA-сущности
├── repository           # Spring Data JPA repositories
└── service              # бизнес-логика, обработчики документов и XML-мапперы

src/main/resources
├── application.yaml     # основная конфигурация
├── db/changelog         # Liquibase changelog
└── xsd/cbdc/2024.03     # XSD-схемы для валидации CBDC XML
```

## Поддерживаемые callback-типы

| Тип | Назначение |
| --- | --- |
| `OrganisationRegistration` | Регистрация Клиента-ЮЛ на ПлЦР |
| `OrganisationCertRegistration` | Регистрация сертификата Клиента-ЮЛ |
| `OrganisationBuyingDC` | Уведомление о покупке ЦР |
| `OrganisationSellingDC` | Уведомление о продаже ЦР |
| `OrganisationSellingDCPossibilityResponse` | Ответ о возможности продажи ЦР |

Ошибочные callback сохраняются со статусом `ERROR` и деталями в `callback_error`.

## API

### Callback API

Требует Basic Auth с ролью `CALLBACK`.

| Метод | URL | Описание |
| --- | --- | --- |
| `POST` | `/api/v4/organisation/callback/wallet/OrganisationRegistration` | Callback на регистрацию организации |
| `POST` | `/api/v4/organisation/callback/wallet/OrganisationCertRegistration` | Callback на регистрацию сертификата |
| `POST` | `/api/v4/organisation/callback/error` | Callback с ошибкой процесса |
| `POST` | `/api/v4/organisation/callback/{callbackType}` | Callback с документом CBDC |

Для document callback поддерживаются значения `callbackType`:

- `OrganisationBuyingDC`
- `OrganisationSellingDC`
- `OrganisationSellingDCPossibilityResponse`

Во всех callback endpoint заголовок `referenceId` необязательный.

### MS API

Требует Basic Auth с ролью `MS`.

```http
GET /api/ms/v1/organisation/callback/{callbackType}?correlationId={uuid}
```

Endpoint возвращает агрегированный результат callback: общие поля из `callback_response`, данные успешного callback или блок ошибки.

### OpenAPI

Если `OPENAPI_SPEC_ENABLED=true`, доступны стандартные Springdoc endpoint:

- `/v3/api-docs`
- `/swagger-ui/index.html`

## Безопасность

Сервис использует stateless Basic Auth. Пользователи задаются через переменные окружения:

| Переменная | Значение по умолчанию | Назначение |
| --- | --- | --- |
| `CALLBACK_BASIC_AUTH_USERNAME` | `callback` | Логин для callback API |
| `CALLBACK_BASIC_AUTH_PASSWORD` | `callback` | Пароль для callback API |
| `MS_BASIC_AUTH_USERNAME` | `ms` | Логин для MS API |
| `MS_BASIC_AUTH_PASSWORD` | `ms` | Пароль для MS API |

## Конфигурация

Основные параметры из `application.yaml`:

| Переменная | Значение по умолчанию | Описание |
| --- | --- | --- |
| `DB_URL` | `jdbc:oracle:thin:@localhost:1521/FREE` | JDBC URL Oracle |
| `DB_USERNAME` | `system` | Пользователь БД |
| `DB_PASSWORD` | `pcr_connect_adp_admin` | Пароль БД |
| `OPENAPI_SPEC_ENABLED` | `true` | Включение OpenAPI/Swagger UI |

Liquibase включен по умолчанию и использует changelog:

```text
classpath:/db/changelog/db.changelog-master.yaml
```

## Локальный запуск

### 1. Запустить Oracle

```bash
docker compose -f local/docker/docker-compose.yml up -d
```

Контейнер поднимает Oracle Free 23 на порту `1521`, пароль пользователя `system` по умолчанию: `pcr_connect_adp_admin`.

### 2. Запустить приложение

```bash
./mvnw spring-boot:run
```

При старте Liquibase применит миграции к настроенной БД.

### 3. Проверить Swagger UI

```text
http://localhost:8080/swagger-ui/index.html
```

## Сборка и тесты

Запуск тестов:

```bash
./mvnw test
```

Сборка артефакта:

```bash
./mvnw clean package
```

Тестовая конфигурация использует H2 в режиме совместимости с Oracle:

```text
src/main/resources/application-test.yaml
```

## База данных

Миграции находятся в `src/main/resources/db/changelog/changes`.

Основные таблицы:

- `callback_response` - общий журнал callback с исходным payload, типом, статусом и `correlation_id`
- `callback_error` - детали ошибочных callback
- `organisation_registration` - данные регистрации организации
- `organisation_cert_registration` - данные регистрации сертификата
- `organisation_buying_dc` - данные callback покупки ЦР
- `organisation_selling_dc` - данные callback продажи ЦР
- `organisation_selling_dc_possibility_response` - данные ответа о возможности продажи ЦР

## XML и XSD

Для callback с документами поле `decryptedCbdcMessage` ожидается в Base64. После декодирования XML валидируется по XSD из `src/main/resources/xsd/cbdc/2024.03`.

Связка callback-типа, версии альбома и XSD задается в `app.cbdc-message-validation.schemas`.

JAXB-классы генерируются Maven-плагином `jaxb2-maven-plugin` на фазе `generate-sources` из этих XSD:

- `cbdc.777.001.04_OrganisationDCBuyingNotification_2024.03.xsd`
- `cbdc.777.001.04_OrganisationDCSellingNotification_2024.03.xsd`
- `cbdc.013.001.04_OrganisationDCSellingPossibilityResponse_2024.03.xsd`

## Добавление нового callback-типа

Минимальный набор изменений:

1. Добавить тип в `CallbackType`.
2. Добавить DTO и mapper для callback API или XML mapper для document callback.
3. Добавить JPA-сущность, repository и service для хранения данных.
4. Добавить Liquibase changelog с новой таблицей.
5. Для document callback добавить `OrganisationDocumentCallbackHandler`.
6. Если нужен XML, добавить XSD и настройку в `app.cbdc-message-validation.schemas`.
7. Добавить DTO/mapper в `api/ms/v1` и обработку в `OrganisationCallbackResultService`.
8. Покрыть mapper/service тестами.

## Полезные команды

```bash
# Запуск Oracle
docker compose -f local/docker/docker-compose.yml up -d

# Остановка Oracle
docker compose -f local/docker/docker-compose.yml down

# Генерация исходников JAXB и компиляция
./mvnw compile

# Тесты
./mvnw test

# Сборка
./mvnw clean package
```
