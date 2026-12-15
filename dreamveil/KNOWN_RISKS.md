# 既知のリスク（未検証部分）

1. JDK 25 / Gradle 9.6.0 / Fabric Loom 1.17.21 で `compileJava` と `processResources` は成功。
   `runClient` はFabric LoaderがDreamveilを検出した後、OpenGL初期化で
   `There is no OpenGL context management API available` となり停止。ARM64版JDKでの再試行も
   `org.lwjgl:lwjgl-freetype:3.4.3-mojang-2.15.0` の依存解決で止まったため、メニュー・ワールド生成・描画は未検証。
2. モブのレンダラー: `getTextureLocation` の署名が違うとカスタムテクスチャが当たらず、バニラ見た目のままになる（クラッシュはしない）。
3. ワールド生成JSON(26.3形式): biome/feature/placed_feature/world_preset。誤りがあるとワールド読み込み時にエラーになる。
   その場合は `-Pworldgen=false` で再ビルドすると回避できる。
4. バイオーム内の自然スポーン: 26.3 で spawners がバイオームJSONから環境属性へ移動したため設定していない。
   Dreamveil バイオームでは自然スポーンが無い/バニラ既定になる可能性あり（要確認）。
5. 現世の新バイオームを通常ワールドの既存バイオームに混ぜる処理は入っていない（TerraBlender相当が26.3で必要）。
   ワールドプリセット「Dreamveil」で全面的に使う方式。
6. ネザー/エンドは Fabric API の `NetherBiomes` / `TheEndBiomes` を使用。シグネチャ変更の可能性あり。
7. 透明ブロック(ガラス・葉・花)は 26.x のレンダリング変更が大きいため v1 では未追加。
