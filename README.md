# Cloud Virtual Mobilador

Projeto Android ARM64 com uma interface de desktop inspirada no Windows 10/11.

> Este projeto é um ambiente visual Android, não é o Windows da Microsoft.
> A execução de programas Windows (.exe) ainda não está implementada. A primeira versão apenas permite selecionar um arquivo `.exe` para demonstrar o fluxo de importação.

## Requisitos
- Android Studio recente
- JDK 17
- Android SDK 35
- Gradle 8.9 (o GitHub Actions configura automaticamente)

## Abrir e compilar localmente
1. Abra esta pasta no Android Studio.
2. Aguarde a sincronização do Gradle.
3. Selecione `Build > Build Bundle(s) / APK(s) > Build APK(s)`.

## Compilação automática no GitHub
1. Crie um repositório público chamado `Cloud-Virtual-Mobilador`.
2. Envie todos os arquivos desta pasta para a raiz do repositório.
3. Abra a aba **Actions** e habilite workflows, se solicitado.
4. O workflow **Android ARM64 APK** compila o app em cada push para `main` e também pode ser iniciado manualmente.
5. Abra a execução concluída e baixe o artefato `Cloud-Virtual-Mobilador-debug-apk`.

O APK ficará em `app/build/outputs/apk/debug/app-debug.apk`.

## Arquitetura
O APK declara `arm64-v8a` como ABI nativa alvo. Como esta versão não contém bibliotecas nativas, a interface também pode ser testada em outros dispositivos Android compatíveis.

## Próximas etapas
- Melhorar a experiência para tablets e orientação paisagem.
- Adicionar gerenciamento real de arquivos usando Storage Access Framework.
- Projetar a integração com Wine/uma camada de compatibilidade Android. Isso exige trabalho específico e não está incluído neste MVP.
