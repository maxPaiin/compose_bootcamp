This is a Kotlin Multiplatform project targeting Android, iOS, Web.

* [/iosApp](./iosApp/iosApp) contains an iOS application. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Web app:
  - Wasm target (faster, modern browsers): `./gradlew :webApp:wasmJsBrowserDevelopmentRun`
  - JS target (slower, supports older browsers): `./gradlew :webApp:jsBrowserDevelopmentRun`
- iOS app: open the [/iosApp](./iosApp) directory in Xcode and run it from there.

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- Web tests:
  - Wasm target: `./gradlew :shared:wasmJsTest`
  - JS target: `./gradlew :shared:jsTest`
- iOS tests: `./gradlew :shared:iosSimulatorArm64Test`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html),
[Compose Multiplatform](https://kotlinlang.org/compose-multiplatform/),
[Kotlin/Wasm](https://kotl.in/wasm/)…

We would appreciate your feedback on Compose/Web and Kotlin/Wasm in the public Slack channel [#compose-web](https://slack-chats.kotlinlang.org/c/compose-web).
If you face any issues, please report them on [YouTrack](https://youtrack.jetbrains.com/newIssue?project=CMP).

# compose_bootcamp

> 面向 **Jetpack Compose 初學者**的練習專案：以「面試題庫 App」為題材，從底部導航、首頁輪播、分類頁籤到題目列表，
> 逐步拆解成一個個可重用的 `@Composable` 元件。每個 Composable 的原始碼上方都附有詳細 KDoc 註解，
> 其中「💡 Compose 初學者重點」段落說明了該元件用到的 Compose 核心觀念。

## 目錄

1. [UML 圖例：如何閱讀下面的圖](#1-uml-圖例如何閱讀下面的圖)
2. [Android 頁面與導航結構（類圖）](#2-android-頁面與導航結構類圖)
3. [首頁元件組合關係（類圖）](#3-首頁元件組合關係類圖)
4. [Composable 樹狀結構（文字版）](#4-composable-樹狀結構文字版)
5. [點擊底部頁籤時發生了什麼（序列圖）](#5-點擊底部頁籤時發生了什麼序列圖)
6. [輪播圖自動播放的生命週期（狀態圖）](#6-輪播圖自動播放的生命週期狀態圖)
7. [KMP 共享模組結構（類圖）](#7-kmp-共享模組結構類圖)
8. [`@Composable` 函式職責一覽](#8-composable-函式職責一覽)
9. [非 Composable 類別一覽](#9-非-composable-類別一覽)
10. [建議閱讀順序與目前已知問題](#10-建議閱讀順序與目前已知問題)

---

## 1. UML 圖例：如何閱讀下面的圖

本文件的圖皆以 **Mermaid** 撰寫的標準 UML 圖表示（GitHub、Android Studio / IntelliJ 的 Markdown 預覽皆可直接渲染）。
純 `@Preview` 預覽函式（如 `AppAndroidPreview()`、`Homepages.kt` 中的 `Preview()`）不在圖中。

Compose 沒有「類別」，所以這裡把每個 **`@Composable` 函式視為一個 UML 類別方塊**，方塊中的：
- `-xxx` 欄位 = 函式內以 `remember` 保存的**狀態**或區域資料；
- `+Xxx(...)` 方法 = 函式本身的**呼叫簽章（參數列表）**；
- `<<...>>` 構造型（Stereotype）= 該方塊的角色；
- 參數型別 `Callback` 代表 Kotlin 的事件回調函式型別 `() -> Unit`（例如 `onClick`）。

| 構造型 | 意義 |
| :--- | :--- |
| `<<Activity>>` | Android 系統進入點，負責「掛載」Compose UI |
| `<<Composable Page>>` | 頁面級 Composable，負責組合多個元件 |
| `<<Composable Placeholder>>` | 佔位頁面，只顯示一行文字，之後會被真正頁面取代 |
| `<<Composable Component>>` | 可重用的 UI 元件（本專案以 `HM` 前綴命名） |
| `<<Data>>` / `<<Navigation>>` / `<<Theme>>` | 非 UI 的資料模型、路由常數、色票 |

| UML 關係符號 | 名稱 | 在本專案中的意思 |
| :--- | :--- | :--- |
| `A *-- B` | **組合（Composition）** | A 在自己的函式內**直接呼叫** B，B 是 A 的 UI 子節點；A 離開畫面時 B 也跟著消失 |
| `A ..> B` | **依賴（Dependency）** | A 用到 B（讀取常數、資料模型、色票，或「計畫取代」關係），但 B 不是 A 的 UI 子節點 |
| `A --> B` | **關聯（Association）** | A 長期持有 B 的參考（例如成員欄位） |
| `A <\|.. B` | **實現（Realization）** | B 實作了介面 A |
| `"1"` / `"0..1"` / `"0..*"` | **多重性（Multiplicity）** | 同一時間會出現幾個實例，例如 `0..*` 表示列表中可以有任意多筆 |

---

## 2. Android 頁面與導航結構（類圖）

App 啟動後，`MainActivity` 透過 `setContent` 掛載 `MainScreen`，`MainScreen` 再以 `Scaffold` 放置底部導航欄，
並用 `NavHost` 依目前路由**同一時間只顯示一個**分頁（所以四個頁面的多重性都是 `0..1`）。

```mermaid
classDiagram
    direction TB

    class MainActivity {
        <<Activity>>
        +onCreate(savedInstanceState: Bundle?)
    }

    class MainScreen {
        <<Composable Page>>
        -navController: NavHostController
        -tabs: List~TabItem~
        -navBackStackEntry: State~NavBackStackEntry?~
        +MainScreen()
    }

    class TabItem {
        <<Data>>
        +name: String
        +selectedIcon: ImageVector
        +unselectedIcon: ImageVector
        +route: String
    }

    class Routes {
        <<Navigation>>
        +HOME: String
        +PROJECT: String
        +INTERVIEW: String
        +MINE: String
    }

    class HomePage {
        <<Composable Placeholder>>
        +HomePage()
    }

    class ProjectPage {
        <<Composable Placeholder>>
        +ProjectPage()
    }

    class InterviewPage {
        <<Composable Placeholder>>
        +InterviewPage()
    }

    class MinePage {
        <<Composable Placeholder>>
        +MinePage()
    }

    class Homepages {
        <<Composable Page>>
        +Homepages()
    }

    MainActivity "1" *-- "1" MainScreen : setContent
    MainScreen "1" *-- "4" TabItem : 建立底部頁籤清單
    MainScreen ..> Routes : NavHost 註冊路由
    TabItem ..> Routes : route 取值
    MainScreen "1" *-- "0..1" HomePage : NavHost 路由 home（起始頁）
    MainScreen "1" *-- "0..1" ProjectPage : NavHost 路由 project
    MainScreen "1" *-- "0..1" InterviewPage : NavHost 路由 interview
    MainScreen "1" *-- "0..1" MinePage : NavHost 路由 mine
    Homepages ..> HomePage : 開發完成後計畫取代
```

> `Homepages`（完整版首頁，開發中）目前**還沒有**被掛到導航上，只能透過 `Homepages.kt` 底部的 `@Preview` 預覽；
> 它的內部結構見下一張圖。

---

## 3. 首頁元件組合關係（類圖）

`Homepages` 像積木一樣把多個 `HM*` 元件組合在一起；`HMQuestionItemRow` 又重用了 `HMTag`。
所有 `HM*` 元件的顏色都取自 `AppColors`（為了讓圖保持清楚，僅畫出代表性的依賴）。

```mermaid
classDiagram
    direction TB

    class Homepages {
        <<Composable Page>>
        -mockItems: List~QuestionItem~
        +Homepages()
    }

    class HMBanner {
        <<Composable Component>>
        -pagerState: PagerState
        -realIndex: Int
        +HMBanner(images: List~Int~, autoScrollInterval: Long)
    }

    class HMHomeCategorySection {
        <<Composable Component>>
        -mockTypes: List~QuestionType~
        -activeIndex: Int
        +HMHomeCategorySection()
    }

    class HMQuestionItemRow {
        <<Composable Component>>
        +HMQuestionItemRow(item: QuestionItem)
    }

    class HMTag {
        <<Composable Component>>
        +HMTag(difficulty: Int, text: String, color: Color)
    }

    class HMSearchBox {
        <<Composable Component>>
        +HMSearchBox(placeholder: String, placeholderColor: Color, backgroundColor: Color, modifier: Modifier, onClick: Callback)
    }

    class HMClockIn {
        <<Composable Component>>
        +HMClockIn(clockInCount: Int, onClick: Callback)
    }

    class QuestionItem {
        <<Data>>
        +id: String
        +stem: String
        +difficulty: Int
        +likeCount: Int
        +views: Int
        +readFlag: Int
        +likeFlag: Int
        +collectFlag: Int
    }

    class QuestionType {
        <<Data>>
        +id: Int
        +name: String
        +displayNewestFlag: Int
    }

    class AppColors {
        <<Theme>>
        +MainColor: Color
        +Green: Color
        +Blue: Color
        +Black: Color
        +White: Color
        +Gray01: Color
        +Gray02: Color
        +GrayBg: Color
        +GrayBorder: Color
        +Red: Color
    }

    Homepages "1" *-- "1" HMBanner : 1 輪播圖區
    Homepages "1" *-- "1" HMHomeCategorySection : 2 分類頁籤區
    Homepages "1" *-- "0..*" HMQuestionItemRow : 3 LazyColumn 題目列表
    Homepages "1" *-- "1" HMSearchBox : 4 功能列 搜尋入口
    Homepages "1" *-- "1" HMClockIn : 4 功能列 每日簽到
    Homepages ..> QuestionItem : mockItems 模擬資料

    HMQuestionItemRow "1" *-- "1" HMTag : 難度標籤
    HMQuestionItemRow ..> QuestionItem : 參數 item
    HMHomeCategorySection ..> QuestionType : mockTypes 模擬資料

    HMTag ..> AppColors : 難度顏色
    HMBanner ..> AppColors : 指示器顏色
    HMHomeCategorySection ..> AppColors : 頁籤顏色
```

> 圖中關係標籤前的數字 `1`～`4` 是它們在 `Homepages` 的 `Column` 中的呼叫順序（即畫面由上到下的順序）。

---

## 4. Composable 樹狀結構（文字版）

UML 類圖說明「誰用到誰」，下面這棵樹則對應**實際執行時的 UI 樹**（Compose 稱為 Composition）。
`★` 為本專案自訂的 Composable，其餘為 Compose / Material 3 框架內建元件。

```text
MainActivity.setContent
└── ★ MainScreen
    └── Scaffold
        ├── bottomBar = NavigationBar
        │   └── NavigationBarItem × 4（由 List<TabItem> 產生）
        │       ├── icon  = Icon（選中：實心圖示／未選中：空心圖示）
        │       └── label = Text
        └── content = NavHost（同時只顯示下列其中一個）
            ├── "home"      → ★ HomePage       → Box → Text("Home")
            ├── "project"   → ★ ProjectPage    → Box → Text("Project")
            ├── "interview" → ★ InterviewPage  → Box → Text("Interview")
            └── "mine"      → ★ MinePage       → Box → Text("My page")

★ Homepages（開發中，僅 @Preview）
└── Column
    ├── ★ HMBanner
    │   └── Box
    │       ├── HorizontalPager → Image（每一頁一張圖）
    │       └── Row（指示器）→ Box × 圖片數量
    ├── ★ HMHomeCategorySection
    │   └── Column → Box
    │       ├── SecondaryScrollableTabRow
    │       │   └── Tab × 分類數量 → Row
    │       │       ├── Column → Text（分類名）+ Box（選中底線）
    │       │       └── Image（NEW 角標，displayNewestFlag == 1 時才出現）
    │       └── Box（篩選按鈕）→ Box（漸層遮罩）+ Image（篩選圖示）
    ├── LazyColumn
    │   └── items(mockItems) × N
    │       ├── ★ HMQuestionItemRow
    │       │   └── Column
    │       │       ├── Row → ★ HMTag + Text（題幹）
    │       │       └── Row → Text（點讚）+ Text（瀏覽）+ Text（已看过，readFlag == 1 時才出現）
    │       └── HorizontalDivider
    └── Row（功能操作列）
        ├── Image（掃碼）
        ├── ★ HMSearchBox → Row → Image（放大鏡）+ Text（提示文字）
        └── ★ HMClockIn   → Row → Text（簽到）或 Column → Text + Text（連續天數）
```

---

## 5. 點擊底部頁籤時發生了什麼（序列圖）

這張 UML 序列圖示範 Compose 最重要的觀念 **「UI = f(State)」**：程式碼裡沒有任何一行「手動把頁籤設為選中」，
選中狀態完全是 **State 改變 → 自動重組（Recomposition）** 的結果。

```mermaid
sequenceDiagram
    autonumber
    actor User as 使用者
    participant Item as NavigationBarItem（MainScreen 內）
    participant NC as NavController
    participant State as currentBackStackEntryAsState
    participant MS as MainScreen
    participant NH as NavHost

    User->>Item: 點擊「项目」頁籤
    Item->>NC: navigate(Routes.PROJECT)
    Note over NC: popUpTo 起始頁並 saveState<br/>launchSingleTop 避免重複建立<br/>restoreState 還原之前的狀態
    NC->>NC: 返回堆疊頂端變為 project
    NC-->>State: 發出新的 NavBackStackEntry
    State-->>MS: State 改變，觸發重組
    MS->>MS: 重新計算每個頁籤的 selected 與圖示
    NC-->>NH: 目前目的地為 project
    NH->>NH: HomePage 離開畫面，改為顯示 ProjectPage
```

---

## 6. 輪播圖自動播放的生命週期（狀態圖）

`HMBanner` 使用 `LaunchedEffect(pagerState)` 在協程中執行 `while (true)` 無限迴圈。
這張 UML 狀態圖說明為什麼這樣寫**不會**造成記憶體洩漏，也不會因為重組而重複啟動。

```mermaid
stateDiagram-v2
    state "首次進入畫面" as Enter
    state "等待中 delay(autoScrollInterval)" as Waiting
    state "翻頁動畫 animateScrollToPage(currentPage + 1)" as Animating
    state "協程已取消" as Cancelled

    [*] --> Enter : HMBanner 被組合
    Enter --> Waiting : LaunchedEffect 啟動協程
    Waiting --> Animating : 等待時間到
    Animating --> Waiting : 動畫完成 currentPage 加 1
    Waiting --> Cancelled : HMBanner 離開畫面
    Animating --> Cancelled : HMBanner 離開畫面
    Cancelled --> [*]

    note right of Waiting
        currentPage 改變會讓指示器重組
        但 LaunchedEffect 的 key 是 pagerState 沒有改變
        所以協程不會被重新啟動
    end note
```

---

## 7. KMP 共享模組結構（類圖）

`shared` 模組的 `App()` 是精靈產生的跨平台範本畫面，目前供 **iOS** 與 **Web** 使用；
**Android 端（`androidApp`）沒有使用它**，而是直接掛載上面的 `MainScreen`。

```mermaid
classDiagram
    direction TB

    class ContentView {
        <<iOS SwiftUI>>
        +ComposeView()
    }

    class MainViewController {
        <<iOS Entry>>
        +MainViewController() UIViewController
    }

    class WebMain {
        <<Web Entry>>
        +main()
    }

    class App {
        <<Composable Page>>
        -showContent: Boolean
        +App()
    }

    class Greeting {
        -platform: Platform
        +greet() String
    }

    class GreetingUtil {
        <<Function>>
        +sayHello(to: String) String
    }

    class Platform {
        <<interface>>
        +name: String
    }

    class AndroidPlatform
    class IOSPlatform
    class JsPlatform
    class WasmPlatform

    ContentView ..> MainViewController : 呼叫
    MainViewController "1" *-- "1" App : ComposeUIViewController
    WebMain "1" *-- "1" App : ComposeViewport
    App ..> Greeting : remember greet()
    Greeting --> Platform : getPlatform() expect/actual
    Greeting ..> GreetingUtil : sayHello()
    Platform <|.. AndroidPlatform
    Platform <|.. IOSPlatform
    Platform <|.. JsPlatform
    Platform <|.. WasmPlatform
```

> `WebMain` 對應 `webApp/.../main.kt` 中的 `main()`；`GreetingUtil` 對應 `GreetingUtil.kt` 中的頂層函式 `sayHello()`。

---

## 8. `@Composable` 函式職責一覽

| Composable 函式 | 類型 | 所屬檔案 | 職責說明 | 主要 Compose 觀念 |
| :--- | :--- | :--- | :--- | :--- |
| `MainScreen` | Page（根容器） | `androidApp/.../ui/pages/MainScreen.kt` | 以 `Scaffold` 放置底部 `NavigationBar`，以 `NavHost` 切換四大分頁並保存各頁狀態。 | `Scaffold` 插槽、`rememberNavController`、`State` 驅動重組 |
| `HomePage` | Page（佔位） | `androidApp/.../ui/pages/LoginAndMinePage.kt` | `Routes.HOME` 目前掛載的佔位頁，待替換為完整版 `Homepages`。 | `Box` + `contentAlignment` 置中 |
| `ProjectPage` | Page（佔位） | `androidApp/.../ui/pages/LoginAndMinePage.kt` | `Routes.PROJECT`「項目」分頁佔位視圖。 | 同上 |
| `InterviewPage` | Page（佔位） | `androidApp/.../ui/pages/LoginAndMinePage.kt` | `Routes.INTERVIEW`「面經」分頁佔位視圖。 | 同上 |
| `MinePage` | Page（佔位） | `androidApp/.../ui/pages/LoginAndMinePage.kt` | `Routes.MINE`「我的」個人中心佔位視圖。 | 同上 |
| `Homepages` | Page（開發中） | `androidApp/.../ui/pages/Homepages.kt` | 首頁完整介面，依序組合 `HMBanner`、`HMHomeCategorySection`、`HMQuestionItemRow` 列表與功能操作列（`HMSearchBox`、`HMClockIn`）。 | 元件組合、`LazyColumn` + `items`、`Modifier.weight` |
| `HMBanner` | Component | `androidApp/.../ui/pages/Homepages.kt` | 基於 `HorizontalPager` 的無限循環＋定時自動輪播橫幅，附帶底部指示器。 | `rememberPagerState`、`LaunchedEffect` 副作用、`Box` 疊放 |
| `HMHomeCategorySection` | Component | `androidApp/.../ui/pages/Homepages.kt` | 可橫向捲動的題目分類頁籤，支援自繪選中底線、NEW 角標與右側漸層篩選按鈕。 | `remember { mutableIntStateOf() }`、`Modifier.then`、狀態提升 |
| `HMQuestionItemRow` | Component | `androidApp/.../ui/components/HMQuestionItemRow.kt` | 題目列表的單筆卡片：難度標籤＋題幹，下方顯示點讚數、瀏覽數與「已看过」。 | 無狀態元件、`Column`/`Row` 巢狀、`Arrangement.spacedBy` |
| `HMTag` | Component | `androidApp/.../ui/components/HMtag.kt` | 通用圓角標籤，`difficulty` 為 `1..5` 時自動映射文字與顏色，否則顯示自訂文字／顏色。 | 參數預設值、以 Modifier 鏈完成樣式 |
| `HMSearchBox` | Component | `androidApp/.../ui/components/HMSearchBox.kt` | 膠囊造型、不可輸入的搜尋入口，點擊透過 `onClick` 通知外部跳轉搜尋頁。 | 對外開放 `modifier` 參數、Modifier 順序 |
| `HMClockIn` | Component | `androidApp/.../ui/components/CommonComponents.kt` | 每日簽到徽章按鈕，依 `clockInCount` 切換「簽到」與「已連續簽到 N 天」兩種樣式。 | 單向資料流、`Modifier.paint`、`buildAnnotatedString` |
| `App` | Page（KMP 範本） | `shared/src/commonMain/.../App.kt` | iOS／Web 共用的範本畫面：點擊按鈕以動畫顯示平台問候語（同時標註 `@Preview`）。 | `AnimatedVisibility`、`mutableStateOf`、跨平台資源 |

## 9. 非 Composable 類別一覽

| 類別 | 類型 | 所屬檔案 | 職責說明 |
| :--- | :--- | :--- | :--- |
| `MainActivity` | Activity | `androidApp/.../MainActivity.kt` | Android 唯一進入點，`enableEdgeToEdge()` 後以 `setContent { MainScreen() }` 進入 Compose 世界。 |
| `Routes` | `object` 常數 | `androidApp/.../ui/navigation/Routes.kt` | 集中定義四個分頁的路由字串，供 `NavHost` 註冊與 `navigate()` 跳轉共用，避免手打字串出錯。 |
| `TabItem` | `data class` | `androidApp/.../ui/pages/MainScreen.kt` | 底部頁籤設定：名稱、選中／未選中圖示與目標路由。 |
| `QuestionItem` | `data class` | `androidApp/.../model/QuestionItem.kt` | 題目列表單筆資料（題幹、難度、點讚、瀏覽、已讀／點讚／收藏旗標）。 |
| `QuestionType` | `data class` | `androidApp/.../model/QuestionType.kt` | 題目分類資料（名稱、是否顯示 NEW 角標）。 |
| `AppColors` | `object` 常數 | `androidApp/.../ui/theme/AppColor.kt` | 全域色票，所有 `HM*` 元件的顏色來源。 |
| `Platform` / `getPlatform()` | `interface` + `expect fun` | `shared/src/commonMain/.../Platform.kt` | 跨平台平台資訊介面，各平台以 `actual` 提供 `AndroidPlatform`、`IOSPlatform`、`JsPlatform`、`WasmPlatform`。 |
| `Greeting` | `class` | `shared/src/commonMain/.../Greeting.kt` | 共享業務邏輯範例：取得平台名稱並組出問候語。 |

---

## 10. 建議閱讀順序與目前已知問題

**建議閱讀順序（由淺入深）**

1. `MainActivity.kt` → 了解 Compose UI 從哪裡開始。
2. `LoginAndMinePage.kt` → 最簡單的 Composable：`Box` + `Text`。
3. `HMTag.kt` → 參數預設值與 Modifier 鏈。
4. `HMQuestionItemRow.kt` → `Column` / `Row` 巢狀佈局與元件重用。
5. `HMSearchBox.kt`、`CommonComponents.kt` → 對外開放 `modifier`、`onClick` 事件回調、Modifier 順序。
6. `Routes.kt` + `MainScreen.kt` → `Scaffold`、`NavHost` 導航與 State 驅動重組。
7. `Homepages.kt` → `remember` 狀態、`LaunchedEffect` 副作用、`LazyColumn` 長列表、頁面組合。

**目前已知問題**（已在對應 KDoc 的「⚠️」段落中標註，方便學習時對照觀察）

- `Homepages` 的 `Column` 中，`HMHomeCategorySection` 根節點使用 `fillMaxSize()`，會佔滿剩餘高度，
  導致下方的 `LazyColumn` 題目列表與功能操作列高度為 0 而看不見。建議分類區改用 `fillMaxWidth()`，`LazyColumn` 改用 `Modifier.weight(1f)`。
- 功能操作列（掃碼／搜尋／簽到）設計上應位於頂部，但目前位於 `Column` 的最後一個子元件。
- `HMHomeCategorySection` 中留有除錯用的背景色（`Color.Red`、`Color.Blue`）。
- `Homepages` 尚未接入導航，`Routes.HOME` 目前仍顯示佔位頁 `HomePage`。
