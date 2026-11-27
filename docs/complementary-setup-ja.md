# Complementary Shaders 導入手順（Eaglercraft 26.3）

この手順は、Eaglercraft 26.3でComplementary Shadersを読み込む方法です。

## 1. ゲーム本体

[公開済みEaglercraft 26.3](https://github.com/sakusakusakupanda/eaglercraft-26.3-complementary)

## 2. シェーダーをダウンロード

公式Modrinth CDNから、次のファイルをダウンロードします。

[ComplementaryUnbound_r5.10.zip（公式）](https://cdn.modrinth.com/data/R6NEzAwj/versions/QJiYQisE/ComplementaryUnbound_r5.10.zip)

ダウンロード対象は、必ず次のファイルです。

```text
ComplementaryUnbound_r5.10.zip
```

ファイル確認情報:

```text
サイズ: 567,391 bytes
SHA-256: f19bf3268669576485124b7a717980f46b6200cde146fa181e794a2df0f9c2da
```

ZIPは解凍しないでください。

## 3. ゲーム内で読み込む

Eaglercraft 26.3を起動し、次の順に開きます。

```text
Options...
  → Video Settings...
    → Quality
      → Shader Packs...
        → Import ZIP...
```

ファイル選択画面で `ComplementaryUnbound_r5.10.zip` を選びます。

一覧に次の項目が表示されたら、それを選択します。

```text
ComplementaryUnbound_r5.10
```

最後に `Apply` を押します。上部に次の表示が出れば適用完了です。

```text
Applied ComplementaryUnbound_r5.10.zip
```

## 4. 重い場合の設定

最初は次のように設定すると安定しやすくなります。

```text
Quality → Preset: Fast
Render Distance: 4〜6 Chunks
Simulation Distance: 4 Chunks
Clouds: Fast または OFF
Particles: Minimal
Entity Shadows: OFF
```

Complementary側の設定も、最初は軽いプリセットを選んでください。低性能端末では初回コンパイルに時間がかかることがあります。

## `Import failed: not a zipfile` が出る場合

次を確認してください。

1. Modrinthのページを保存したものではなく、上記の公式CDNリンクからダウンロードしたファイルを選ぶ。
2. ZIPを解凍せず、`.zip`ファイルそのものを選ぶ。
3. `.crdownload`などダウンロード途中のファイルを選ばない。
4. ファイル名が `ComplementaryUnbound_r5.10.zip` になっているか確認する。
5. ファイルサイズが約567KBあるか確認する。
6. いったん `Off (no shaders)` を選択してから、もう一度ImportとApplyを行う。

## 注意

ComplementaryのZIP本体は作者のライセンスにより、直接再配布できません。このリポジトリにはZIPを収録せず、公式ダウンロードリンクだけを掲載しています。通常のMinecraft Java版向けのIrisやOptiFineは、Eaglercraft 26.3には別途インストールしません。

EaglercraftおよびMinecraft関連の権利は各権利者に帰属します。Mojang/Microsoftの公式製品ではありません。

## 見た目が違う場合：Reimagined版

Unboundはリアル寄りの見た目なので、Minecraftらしい雰囲気を期待している場合は **Complementary Reimagined** の方が適しています。ReimaginedはバニラMinecraftの特徴を残したスタイルです。

[ComplementaryReimagined_r5.10.zip（公式）](https://cdn.modrinth.com/data/HVnmMxH1/versions/RKfUB9VC/ComplementaryReimagined_r5.10.zip)

ゲーム内で次のように切り替えます。

```text
Options...
  → Video Settings...
    → Quality
      → Shader Packs...
        → 現在のUnboundを選択
        → Delete
        → Import ZIP...
        → ComplementaryReimagined_r5.10.zip
        → ComplementaryReimagined_r5.10を選択
        → Apply
```

Unboundはリアル寄りの **Unbound** スタイル、ReimaginedはMinecraftらしさを残す **Reimagined** スタイルです。どちらもZIPを解凍せずに読み込んでください。

## おすすめ設定（Reimagined）

まずは次の設定がおすすめです。見た目を保ちながら重さを抑えたい場合は「軽量設定」から始めてください。項目名はEaglercraftのバージョンやシェーダーの設定画面によって少し異なる場合があります。

### 軽量設定（重いPC・Chromebook向け）

```text
Graphics / Profile        → Potato または Low
Render Distance           → 6～8 chunks
Shadow Quality            → Low
Shadow Distance           → 80～120
Clouds                    → Off または Low
Volumetric Lighting       → Off
Reflections               → Off または Low
Bloom                     → Off
Depth of Field            → Off
Motion Blur               → Off
Ambient Occlusion         → On（重ければOff）
TAA / Anti-Aliasing       → On（重ければOff）
```

### 標準設定（見た目と軽さのバランス）

```text
Graphics / Profile        → Medium または High
Render Distance           → 8～10 chunks
Shadow Quality            → Medium
Shadow Distance           → 120～160
Clouds                    → Fast または Low
Volumetric Lighting       → Low
Reflections               → Low
Bloom                     → Low
Depth of Field            → Off
Motion Blur               → Off
Ambient Occlusion         → On
TAA / Anti-Aliasing       → On
```

### Minecraftらしさを優先する設定

空や光を派手にしすぎたくない場合は、`Bloom`、`Motion Blur`、`Depth of Field`、`Volumetric Lighting`をオフまたは低にします。水面や反射が重い場合は`Reflections`を低にし、雲が重い場合は`Clouds`をオフにしてください。

### カクつくときの調整順

カクつく場合は、最初に`Render Distance`を6～8 chunksへ下げます。それでも重ければ、`Shadow Quality`、`Shadow Distance`、`Reflections`、`Volumetric Lighting`の順に下げてください。画面の解像度を下げられる場合は、それも効果があります。設定を一度に全部変更せず、1項目ずつ変更すると原因を確認しやすくなります。

設定変更後は、シェーダー画面の`Apply`を押してからゲームへ戻ってください。

## Irisについて

IrisはMinecraft **Java Edition**用のシェーダーMODです。FabricまたはQuiltとJava版Minecraftに組み込んで使う仕組みのため、Eaglercraft 26.3の単一HTMLへIrisのJARを追加して動かすことはできません。Eaglercraftはブラウザ上で動く別実装であり、Java版のMODをそのまま読み込めないためです。

YouTubeで見るIris版のComplementaryと同じ見た目にしたい場合は、Minecraft Java EditionにFabricとIrisを導入してください。Eaglercraftで使えるのは、Eaglercraft側に実装されているシェーダー機能と、Eaglercraftで読み込める形式のシェーダーパックです。

したがって、このリポジトリのEaglercraft本体にIrisを追加するのではなく、Eaglercraft用の設定で軽量化するか、Java Edition + Irisを別に使う必要があります。
