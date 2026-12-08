# MATEUS OS GOLD EDITION

Launcher Android/Android TV com tema preto e dourado, chuva animada de caracteres, atalhos de aplicativos, grade de apps instalados e configurações.

## Requisitos
- Android Studio recente
- JDK 17
- Android SDK Platform 35
- Gradle 8.9 (o wrapper está configurado para baixar a distribuição)

## Abrir e compilar
1. Extraia o ZIP.
2. Abra a pasta `MATEUS-OS-GOLD` no Android Studio.
3. Aguarde o Gradle sincronizar e baixar as dependências.
4. Use **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. O APK ficará em `app/build/outputs/apk/debug/app-debug.apk`.

## Instalação na TV
Transfira o APK para a Xiaomi TV Stick e instale-o. Pode ser necessário permitir a instalação da fonte usada para transferir o arquivo.
Ao pressionar Home, escolha MATEUS OS como tela inicial, se o firmware mostrar essa opção.

## Atalhos
O launcher tenta abrir os pacotes comuns:
- YouTube TV: `com.google.android.youtube.tv`
- Netflix: `com.netflix.ninja`
- Play Store: `com.android.vending`
- Prime Video: `com.amazon.amazonvideo.livingroom`

Se o pacote de algum app for diferente na sua TV, esse atalho mostrará que o app não foi encontrado. A tela "Ver mais aplicativos" lista apps que o Android permite iniciar.

## Observações importantes
- O projeto é um launcher, não um sistema operacional novo.
- Os aplicativos de streaming não estão incluídos no APK; eles precisam estar instalados na TV.
- A lista de apps depende do que o Android/firmware disponibiliza.
- A animação de caracteres é desenhada localmente com Compose Canvas; não usa internet.
- A tela é pensada para controle remoto e toque, mas o comportamento de HOME e a escolha de launcher padrão dependem do firmware da Xiaomi.
- O projeto inclui scripts de wrapper, mas o arquivo binário `gradle-wrapper.jar` não é incluído. Se necessário, rode `gradle wrapper` em uma instalação Gradle local ou abra o projeto pelo Android Studio, que gerencia o Gradle.


## Visual Gold Edition
O projeto inclui `app/src/main/res/drawable-nodpi/gold_wallpaper.png`, um wallpaper original preto e dourado com personagem encapuzado e chuva de símbolos. A animação de caracteres do Canvas continua por cima do wallpaper.


## Gerar APK pelo celular (sem Android Studio)
O ZIP inclui um workflow do GitHub Actions em `.github/workflows/android-build.yml`.
1. Crie um repositório GitHub e envie todos os arquivos extraídos deste ZIP para a branch `main`.
2. No GitHub, abra a aba **Actions** e selecione **Build MATEUS OS APK**.
3. Toque em **Run workflow** (ou aguarde o build automático após enviar os arquivos).
4. Quando terminar, abra a execução concluída e baixe o artefato `mateus-os-debug-apk`.
5. Extraia o artefato e instale `app-debug.apk` no Android/TV.

O APK é de depuração (`debug`), adequado para testes. A compilação acontece nos servidores do GitHub; o celular só precisa do navegador.
