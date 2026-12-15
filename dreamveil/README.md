# Dreamveil (幻夢の帳) - Fabric mod for Minecraft 26.3

幻想的なバイオーム・発光ブロック・ダンジョン・ダンジョン専用モブを追加するmodです。
Complementary シェーダー（Iris）で映えるように、発光ブロックには labPBR の `_s.png`（エミッシブ）を同梱しています。

## ビルド
必要: JDK 25、インターネット接続（初回）
Gradle 9.6.0 のWrapperは同梱済みです。
```
./gradlew build                  # build/libs/dreamveil-0.1.0.jar
./gradlew runClient              # クライアント起動
```
ワールド生成の読み込みエラーが出る場合の「セーフモード」:
```
./gradlew build -Pworldgen=false           # バイオーム無し（ブロック/アイテム/モブ/ダンジョンのみ）
```

## 中身
- ブロック 11種 + アイテム1種（クリエイティブタブ「幻夢の帳」）
- 現世バイオーム 6 / ネザー 4 / エンド 3（計13）
- ダンジョン3種（現世=はしご付き縦穴の地下迷宮、ネザー、エンド）。新規生成チャンクに確率で出現
- 専用モブ3種: 虚ろの騎士 / ルーンの射手 / 夢の番人(ミニボス)
- ワールドプリセット「Dreamveil」

## 使い方
- 現世の新バイオームは **ワールド作成 → ワールドタイプ「Dreamveil」** で全面に出ます（現世・ネザーとも幻想バイオームのみ）。
- ネザー/エンドのバイオームは通常ワールドにも Fabric API 経由で混ざります。
- モブ確認: `/summon dreamveil:hollow_knight` / `rune_archer` / `dream_warden`
- ダンジョン確認: 新しい地形を歩くと確率で生成（現世は地表に水晶の柱が目印）

## 検証状況（重要）
JDK 25、Gradle 9.6.0、Fabric Loom 1.17.21 で **`compileJava` と `processResources` の成功を確認済み**です。
`runClient` はMinecraft 26.3とFabric Loaderを起動し、Dreamveilのロードまで進みましたが、このARM64環境でx64版JDKを使った実行はOpenGL初期化時に `There is no OpenGL context management API available` で停止しました。ARM64版JDKでの再試行も、`org.lwjgl:lwjgl-freetype:3.4.3-mojang-2.15.0` の依存解決で止まりました。メインメニュー・ワールド生成・描画は未確認です。
詳細は同梱の `KNOWN_RISKS.md` を参照してください。
