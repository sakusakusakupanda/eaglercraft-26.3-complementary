# Dreamveil (幻夢の帳) - Fabric mod for Minecraft 26.3

幻想的なバイオーム・発光ブロック・ダンジョン・ダンジョン専用モブを追加するmodです。
Complementary シェーダー（Iris）向けに、発光ブロックへ labPBR の `_s.png`（エミッシブ）を同梱しています。

## ビルド
JDK 25 が必要です。
```
./gradlew build                  # build/libs/dreamveil-0.1.0.jar
./gradlew runClient
./gradlew build -Pworldgen=false # セーフモード（バイオーム無し）
```

## 検証状況
2026-12-16: Gradle 9.6.0 / Java 25 / Fabric Loom 1.17.21 で `compileJava` 成功。`runClient` は実行環境で `org.lwjgl:lwjgl-freetype:3.4.3-mojang-2.15.0` を解決できず、クライアント起動・ゲーム内動作は未確認です（詳細は `KNOWN_RISKS.md`）。

## 中身
- ブロック 17種 + アイテム1種（クリエイティブタブ「幻夢の帳」）
  - 通常ブロック11、**半透明ガラス1（極光ガラス）**、**葉2（輝葉・夢桜の葉）**、**発光する花3（月見草・星百合・虚空蘭）**
  - 透明/切り抜きの描画方法は、26.x ではテクスチャの透明度から自動で決まります（コード側の登録は不要）
- 現世バイオーム 6 / ネザー 4 / エンド 3（計13）
  - 現世では、花・幹と葉の「花柱」・水晶の柱が生えます
  - **自然スポーン設定済み**（`minecraft:gameplay/natural_mob_spawns`。現世/ネザー/エンドそれぞれ バニラ相当）
- ダンジョン3種（現世・ネザー・エンド）、専用モブ3種（虚ろの騎士 / ルーンの射手 / 夢の番人）
- ワールドプリセット「Dreamveil」（全面が幻想バイオーム）

## 現世バイオームを通常ワールドへ混ぜる（JONE500 Biome API）
26.3 に対応した JONE500 Biome API を使います。ただし API の import 先（パッケージ名）を確認できなかったため、**既定では無効**です。
1. `gradle.properties` で `biomeapi=true` にする
2. `src/main/java/dev/dreamveil/compat/OverworldBiomes.java` を開き、赤くなった `BiomeRegion` と `BiomeReplacements` に IDE で import を追加（IntelliJ: Alt+Enter → Import class）
3. `./gradlew runClient`（配布時は Biome API の jar を mods に入れる。Modrinth: jone500-biome-api 1.1.0+26.3）
4. **新しいワールド**を作る（既存ワールドの生成済みチャンクは変わりません）。F3 に `Biome API region` が出れば成功

## 使い方
- 幻想バイオームだけの世界: ワールド作成 → ワールドタイプ「Dreamveil」
- モブ確認: `/summon dreamveil:hollow_knight` / `rune_archer` / `dream_warden`
- ダンジョン: 新規生成チャンクに確率で出現（現世は地表の水晶の柱が目印）

詳細・未検証の部分は `KNOWN_RISKS.md` を参照。
