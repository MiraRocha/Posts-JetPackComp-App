# PostsJetPackCompApp - Guia de Estudo Android Moderno

Este projeto é uma aplicação Android desenvolvida para fins de estudo, focada nas tecnologias mais modernas do ecossistema Android. O objetivo principal é consumir uma API de posts e exibi-los numa lista utilizando uma arquitetura robusta e escalável.

## 🚀 Tecnologias Utilizadas

*   **[Kotlin](https://kotlinlang.org/):** Linguagem de programação moderna e concisa.
*   **[Jetpack Compose](https://developer.android.com/compose):** Toolkit moderno para construção de interfaces nativas (UI Declarativa).
*   **[Retrofit](https://square.github.io/retrofit/):** Cliente HTTP para realizar chamadas à API.
*   **[Hilt (Dagger)](https://developer.android.com/training/dependency-injection/hilt-android):** Biblioteca para Injeção de Dependências, facilitando o desacoplamento.
*   **[MVVM (Model-View-ViewModel)](https://developer.android.com/topic/libraries/architecture/viewmodel):** Padrão de arquitetura recomendado pela Google.
*   **[Coroutines & StateFlow](https://developer.android.com/kotlin/flow):** Para gestão de chamadas assíncronas e estados de forma reativa.

## 🏗️ Arquitetura do Projeto

O projeto segue a separação de responsabilidades em camadas:

1.  **UI Layer (Compose):**
    *   `PostScreen`: Ecrã principal que observa os dados do ViewModel.
    *   `PostCard`: Componente visual que representa um único post.
2.  **ViewModel Layer:**
    *   `PostViewModel`: Faz a ponte entre o repositório e a UI. Gere o estado da lista de posts usando `StateFlow`.
3.  **Repository Layer:**
    *   `PostRepository`: Centraliza a lógica de dados, decidindo de onde vêm as informações (neste caso, da API).
4.  **Data Layer (Remote):**
    *   `ApiService`: Interface que define os endpoints do Retrofit.
    *   `Post`: Modelo de dados (Data Class).

## 🧪 Conceitos Chave para Estudo

### 1. Injeção de Dependências com Hilt
Observa como o `AppModule.kt` fornece a instância do Retrofit e como o `@Inject` é usado nos construtores. Isto evita a criação manual de objetos e facilita testes unitários.

### 2. Gestão de Estado (UDF)
O projeto usa **Unidirectional Data Flow**. O ViewModel expõe um `StateFlow`, e a UI (Compose) "reage" a mudanças nesse estado usando `collectAsState()`.

### 3. Chamadas de Rede Assíncronas
Uso de `suspend functions` no Retrofit e `viewModelScope.launch` no ViewModel para garantir que a rede não bloqueia a interface principal (UI Thread).

## 🛠️ Como Configurar

1.  Certifica-te de ter o **Android Studio Ladybug** ou superior.
2.  Faz o **Sync Project with Gradle Files** para baixar as dependências (Retrofit, Hilt, Compose).
3.  Executa a aplicação num Emulador ou Dispositivo Físico com acesso à Internet.

---
Desenvolvido para aprendizagem de **Android Moderno**. 📱✨

<img width="502" height="936" alt="Captura de ecrã 2026-04-22 091844" src="https://github.com/user-attachments/assets/798fb9c1-482c-4adf-91e1-60c5fc550e2b" />

