# FlashSpeak 💬

英文・文法・英単語を効率的に復習し、記憶定着度と復習頻度を管理する Android アプリケーションです。  
現場の実務で採用されている高度なアーキテクチャ設計・状態管理思想を厳密に再現・実践して開発しています。

---

## 🏛️ アーキテクチャ & 設計思想

本プロジェクトでは **Clean Architecture** および **マルチモジュール構成** を採用し、各レイヤーの責務分離と依存方向の制御を徹底しています。

```
                    ┌─────────────────────────┐
                    │          :app           │ (全体の起動・Navigation登録)
                    └────────────┬────────────┘
                                 │
           ┌─────────────────────┼─────────────────────┐
           ▼                     ▼                     ▼
┌────────────────────┐ ┌────────────────────┐ ┌────────────────────┐
│   :feature:home    │ │   :feature:word    │ │      :design       │ (デザインシステム)
└──────────┬─────────┘ └──────────┬─────────┘ └────────────────────┘
           │                     │
           └──────────┬──────────┘
                      ▼
            ┌──────────────────┐
            │     :domain      │ (Android非依存のPure Kotlin)
            └─────────▲────────┘
                      │
            ┌─────────┴────────┐
            │      :data       │ (Repository実装・データ変換)
            └──────────────────┘
```

### モジュール構成と役割

| モジュール | 種別 | 役割・依存ルール |
| :--- | :--- | :--- |
| **`:app`** | App | アプリ全体の起動、EntranceNavigation、全体モジュールの接続 |
| **`:domain`** | Pure Kotlin | **Android完全非依存**。Domain Model、Repository インターフェース、Domain Error の定義 |
| **`:data`** | Android Library | `:domain` に依存。`RepositoryImpl` の実装、Entity ↔ Domain Model の変換 |
| **`:design`** | Android Library | Compose 用のデザインシステム（`Color`, `Typography`, `Theme`）の一元管理 |
| **`:feature:xxx`** | Android Library | 機能単位の画面モジュール（例: `:feature:home`, `:feature:word`）。機能間での直接依存は禁止 |

---

## 🛡️ 堅牢な状態管理と設計原則

### 1. 不正な状態・変化を許さない（Fail-Fast ＆ State Guard）

本アプリでは、**「あり得ない状態は作れないようにする」「あり得ない変化はできないようにする」** という現場の厳しい品質原則を導入しています。

- **不変状態ガード（State Transition Guard）**:
  - ViewModel 内の状態更新において、不正な状態遷移（例: `Error` 状態から突然 `Contents` へ遷移しようとする等）が発生した場合、黙ってスローせず **`IllegalStateException` を即座にスローしてシステムエラーで落とします（Fail-Fast）**。
  - UnitTest において「不正な状態変化が起きないこと」「起きた場合に正しく例外が投げられること」を厳密に検証可能です。

```kotlin
// 状態遷移ガードの例（Loading 状態からのみ Contents へ遷移を許可）
private fun transitionToContents(uiModel: HomeUiModel) {
    _uiState.update { current ->
        when (current) {
            is HomeUiState.Loading -> {
                HomeUiState.Contents(uiModel = uiModel)
            }
            // 不正な状態からの遷移は即座に例外をスローして落とす
            else -> error("Loading 状態からのみ Contents へ遷移可能です。currentState=$current")
        }
    }
}
```

### 2. UiState 内での UiModel / UiEvent の一元管理（SSOT）

`UiState` を **Single Source of Truth（SSOT）** として扱い、表示データ（`UiModel`）と一時的なUI副作用イベント（`UiEvent`）を並列のプロパティとして一括保持します。

```kotlin
sealed interface HomeUiState {
    data object Loading : HomeUiState

    data class Contents(
        val uiModel: HomeUiModel,
        /** 一時的な UI イベント（画面遷移など） */
        val uiEvent: HomeUiEvent? = null
    ) : HomeUiState

    data class Error(val message: String) : HomeUiState
}
```

### 3. イベント消費（Event Consumption）パターン

- **ユーザー操作 (View ➔ ViewModel)**: ViewModel の公開メソッドを直接呼び出し（例: `onClickStartReview()`）。
- **ワンショットイベント (ViewModel ➔ View)**: ViewModel が `uiState` 内の `uiEvent` にイベントをセット ➔ View 側（Screen）の `LaunchedEffect` で検知・処理 ➔ 処理完了後に `viewModel.consumeUiEvent(event)` でイベントを消費（`null` にクリア）。

---

## 📱 Screen と Layout の役割分離

プレゼンテーション層では **Screen（接続）** と **Layout（描画）** の責務を厳格に分離しています。

```
[ ViewModel ] ◄── (State収集 / Event送信) ── [ Screen (接続) ] ── (UiState / Callback) ──► [ Layout (描画) ]
```

- **Screen**:
  - `ViewModel` の取得と `UiState` の Collect。
  - `DefaultLifecycleObserver` の登録による Lifecycle 連動。
  - `uiEvent` の検知と `LaunchedEffect` による画面遷移・消費処理。
- **Layout**:
  - ViewModel や NavController を**一切知らず**、`UiState` と Callback のみを受け取って Compose 描画に特化。

---

## 🛠️ 技術スタック

- **言語**: Kotlin
- **UI**: Jetpack Compose (Material3)
- **アーキテクチャ**: Clean Architecture + Multi-Module + MVVM
- **非同期・状態管理**: Coroutines, Flow / StateFlow (SSOT)
- **ライフサイクル連携**: `DefaultLifecycleObserver`, `collectAsStateWithLifecycle`
- **ビルドツール**: Gradle (Kotlin DSL, Version Catalog)
