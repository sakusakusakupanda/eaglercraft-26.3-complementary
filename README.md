# Eaglercraft 26.3（ブラウザ版Minecraft）

ブラウザだけで動く Eaglercraft **26.3** クライアントのミラーです。インストール不要で、静的ホスティングに配置してブラウザから遊べます。

- バージョン: `Eaglercraft 26.3 (zeus/master)`
- ファイル: 単一HTML（約77.5 MB、ゲーム本体・アセット・サウンドを内包）
- 対応ブラウザ: Chrome / Edge / Firefox（デスクトップ推奨）
- マルチプレイ・シングルプレイ対応

## 遊び方

1. `index.html` をGitHub Pagesなどの静的ホスティングへ配置して開く（初回は読み込みに時間がかかります）
2. ユーザー名を決めて Done
3. Singleplayer でワールド作成、または Multiplayer でサーバーに接続

### 操作

| キー | 動作 |
| --- | --- |
| WASD | 移動 |
| マウス | 視点 |
| スペース | ジャンプ |
| Shift | スニーク / ダッシュ |
| 左クリック | ブロック破壊 |
| 右クリック | ブロック設置 |
| 1〜9 / ホイール | アイテム選択 |
| E | インベントリ |
| T | チャット |
| Esc | ポーズメニュー |

## Complementary Shadersの導入手順

詳しい手順は [日本語導入ガイド](docs/complementary-setup-ja.md) を参照してください。公式ZIPのダウンロード、ゲーム内の `Shader Packs... → Import ZIP...` の操作、`not a zipfile` エラーの対処を説明しています。

公式ダウンロード: [ComplementaryUnbound_r5.10.zip](https://cdn.modrinth.com/data/R6NEzAwj/versions/QJiYQisE/ComplementaryUnbound_r5.10.zip)
見た目をMinecraftらしくしたい場合は、[ComplementaryReimagined_r5.10.zip](https://cdn.modrinth.com/data/HVnmMxH1/versions/RKfUB9VC/ComplementaryReimagined_r5.10.zip)を使ってください。

## 入手元

- 元ファイル: [TheScrunkliest82/eaglercraft-versions の `eagler26.3` リリース](https://github.com/TheScrunkliest82/eaglercraft-versions/releases/tag/eagler26.3)
- SHA-256: `1bae685a6df0f339b7edd5f7da538c8c312601fe381325311ccc5269417f340f`

この Eaglercraft クライアントは上記ファイルをそのまま収録した非公式ミラーで、HTML自体に改変は加えていません。

## 注意事項

- Eaglercraft は Mojang / Microsoft 公認の製品ではなく、Minecraft のコードとアセットに由来する内容を含みます。Mojang は過去に Eaglercraft 関連リポジトリへ DMCA 削除要請を行っています。本リポジトリは権利を主張せず、個人的な利用・保存を目的としたミラーです。
- 商用利用、再配布、販売は行わないでください。
- 問題がある場合は Issues で連絡してください。権利者からの申し出には速やかに対応します。

## English

A mirror of the Eaglercraft **26.3** (`zeus/master`) browser client, playable directly from GitHub Pages. Single self-contained HTML file (~77.5 MB). Not affiliated with Mojang or Microsoft; Minecraft-related assets remain the property of their owners. This repository claims no ownership and exists for personal archival use only.


## GitHub Pagesについて

このリポジトリには実行用の `index.html` が含まれています。GitHub Pagesを使う場合は、リポジトリの Settings → Pages で `main` ブランチのルートを選択してください。なお、現時点ではGitHub Actionsによる自動デプロイは設定していません。

> **Irisについて:** IrisはJava Edition用MODのため、EaglercraftのHTMLへそのまま追加することはできません。YouTubeのIris版と同じ見た目にするには、Java Edition + Fabric + Irisを使用してください。

## Dreamveil（Fabric mod）

Minecraft 26.3向けFabric mod「Dreamveil」のソースは [`dreamveil/`](dreamveil/) にあります。EaglercraftのHTMLクライアントとは別のJavaプロジェクトです。ビルド方法、検証状況、既知の注意点は [`dreamveil/README.md`](dreamveil/README.md) を参照してください。
