# appium_java

Appium E2E test automation project for iOS, built with Java 21 and Gradle.

## Prerequisites

- Java 21 JDK
- [Appium Server](https://appium.io) running locally (`appium`)
- Xcode and iOS Simulator (or a physical iOS device)
- The app under test pre-installed on the simulator/device

## Project Structure

```
src/test/java/com/example/
├── base/
│   └── BaseTest.java        # AppiumDriver setup and teardown
├── pages/
│   ├── BasePage.java        # Base Page Object (POM)
│   └── HomePage.java        # Sample page object
└── tests/
    └── HomeTest.java        # Sample JUnit 5 test class

src/test/resources/
└── capabilities.json        # Appium/XCUITest capabilities
```

## Configuration

### capabilities.json

デバイス・シミュレーターの基本設定を `src/test/resources/capabilities.json` で管理します：

```json
{
  "platformName": "iOS",
  "appium:automationName": "XCUITest",
  "appium:deviceName": "iPhone 15",
  "appium:platformVersion": "17.0",
  "appium:noReset": true
}
```

### 環境変数 (.env)

機密情報や環境依存の値はプロジェクトルートの `.env` ファイルで管理します。
`.env` ファイルはリポジトリにコミットしないでください（`.gitignore` に追加済み）。

`.env.example` を参考に `.env` を作成してください：

```bash
cp .env.example .env
```

`.env.example`:

```
APPIUM_SERVER_URL=http://127.0.0.1:4723
BUNDLE_ID=com.example.app
XCODE_ORG_ID=                  # Apple Developer Team ID（実機テスト時のみ必要）
XCODE_SIGNING_ID=iPhone Developer  # 実機テスト時のみ必要
```

| 変数名 | 説明 | デフォルト値 |
|---|---|---|
| `APPIUM_SERVER_URL` | AppiumサーバーのURL | `http://127.0.0.1:4723` |
| `BUNDLE_ID` | テスト対象アプリのBundle ID | なし（必須） |
| `XCODE_ORG_ID` | Apple Developer Team ID | なし（実機テスト時必須） |
| `XCODE_SIGNING_ID` | コード署名証明書の種類 | なし（実機テスト時必須） |

CI環境（GitHub Actions等）ではリポジトリのシークレット変数として登録してください。

## Running Tests

```bash
./gradlew test
```

To pass a custom Appium server URL:

```bash
./gradlew test -Dappium.url=http://127.0.0.1:4723
```

## Adding Tests

1. Create a new page object in `src/test/java/com/example/pages/` extending `BasePage`.
2. Create a new test class in `src/test/java/com/example/tests/` extending `BaseTest`.
3. Use `@iOSXCUITFindBy` annotations to locate elements by accessibility ID, class name, predicate, or XPath.