# 🌿 FloraApp

**FloraApp** é um aplicativo Android desenvolvido em Kotlin e Jetpack Compose, voltado à descoberta, organização e gerenciamento de plantas.

O projeto integra a API **Trefle** para consulta de informações botânicas e o **Room Database** para armazenamento local, permitindo organizar favoritos, cadastrar plantas personalizadas e gerenciar informações diretamente pelo aplicativo.

---

## 📑 Sumário

- [Visão geral](#-visão-geral)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias utilizadas](#-tecnologias-utilizadas)
- [Arquitetura](#-arquitetura)
- [Integração com a API Trefle](#-integração-com-a-api-trefle)
- [Banco de dados local](#-banco-de-dados-local)
- [Organização do projeto](#-organização-do-projeto)
- [Como executar](#-como-executar-o-projeto)
- [Manutenção e desenvolvimento](#-manutenção-e-desenvolvimento)
- [Possíveis melhorias](#-possíveis-melhorias)
- [Autor](#-autor)
- [Licença](#-licença)

---

## 🌱 Visão geral

O FloraApp foi desenvolvido para oferecer uma experiência simples e organizada para pessoas interessadas em conhecer, descobrir e gerenciar diferentes espécies de plantas.

O aplicativo trabalha com duas fontes principais de informação:

- **API Trefle:** fornece informações botânicas sobre espécies de plantas.
- **Room Database:** permite armazenar informações localmente no dispositivo.

Essa integração permite consultar informações externas e manter dados importantes disponíveis no armazenamento local.

O projeto também oferece recursos para cadastrar plantas personalizadas, editar informações e organizar uma coleção de favoritos.

---

## ✨ Funcionalidades

### 🌿 Catálogo de plantas

- Listagem de plantas obtidas pela API Trefle.
- Exibição de imagens e informações botânicas.
- Visualização dos detalhes de cada planta.
- Organização por categorias:
  - Plantas internas;
  - Plantas externas;
  - Suculentas;
  - Flores.
- Carregamento progressivo de plantas utilizando paginação.

### ❤️ Favoritos

- Adicionar plantas aos favoritos.
- Remover plantas dos favoritos.
- Visualizar a coleção de plantas favoritas.
- Armazenamento local das informações.

### 🪴 Gerenciamento de plantas

- Cadastro de plantas personalizadas.
- Edição de informações.
- Seleção de fotografias.
- Persistência dos registros no banco de dados local.

### 📱 Navegação

O aplicativo possui diferentes áreas de navegação:

- Home;
- Favoritos;
- Adicionar planta;
- Sobre;
- Perfil.

---

## 🧠 Tecnologias utilizadas

| Tecnologia | Utilização |
|---|---|
| Kotlin | Linguagem principal |
| Jetpack Compose | Construção das interfaces |
| Material 3 | Componentes visuais |
| Navigation Compose | Navegação entre telas |
| MVVM | Arquitetura |
| ViewModel | Gerenciamento de estados |
| Coroutines | Operações assíncronas |
| StateFlow | Observação de estados |
| Retrofit | Consumo da API |
| OkHttp | Comunicação HTTP |
| Kotlinx Serialization | Conversão de JSON |
| Room | Banco de dados local |
| KSP | Processamento de anotações |
| Coil | Carregamento de imagens |

---

## 🏗️ Arquitetura

O FloraApp utiliza uma arquitetura baseada em **MVVM (Model-View-ViewModel)**, com separação entre interface, gerenciamento de estados e acesso aos dados.

### Organização das camadas

**UI (Interface)**

- Telas desenvolvidas com Jetpack Compose.
- Componentes reutilizáveis.
- Material Design 3.

**ViewModel**

- Gerenciamento dos estados da interface.
- Comunicação com os repositórios.
- Tratamento das ações do usuário.

**Domain**

- Modelos utilizados pela aplicação.
- Contratos dos repositórios.

**Data**

- Integração com a API Trefle.
- Persistência com Room.
- DTOs, entidades e mapeadores.
- Implementações dos repositórios.

### Fluxo de dados

```text
UI (Jetpack Compose)
        |
        v
    ViewModel
        |
        v
    Repository
        |
        +----------------+
        |                |
        v                v
    API Trefle          Room
     (Remote)          (Local)
        |                |
        v                v
       DTO             Entity
        |                |
        +-------+--------+
                |
                v
              Mapper
                |
                v
           Domain Model
                |
                v
             ViewModel
                |
                v
                UI
```

Essa separação permite modificar a implementação de uma fonte de dados sem precisar alterar diretamente os componentes visuais.

---

## 🌐 Integração com a API Trefle

O aplicativo utiliza a API Trefle para consultar informações sobre diferentes espécies de plantas.

A comunicação é realizada utilizando Retrofit e OkHttp.

Os dados recebidos são convertidos por meio de DTOs e mapeadores, mantendo a separação entre os modelos da API, as entidades do banco e os modelos utilizados pela aplicação.

### DTOs e mapeamento

Os DTOs (Data Transfer Objects) representam os dados recebidos da API.

Os mapeadores convertem essas informações para os modelos utilizados internamente pela aplicação.

Fluxo de conversão:

```text
API TREFLE
    |
    v
DTO
    |
    v
MAPPER
    |
    v
MODEL / ENTITY
    |
    v
REPOSITÓRIO
    |
    v
VIEWMODEL
```

### Paginação

O catálogo utiliza consultas paginadas, com carregamento de até 30 registros por página (`per_page=30`).

O carregamento progressivo permite solicitar novos conjuntos de plantas conforme a necessidade da interface.

Isso reduz o volume de informações processadas inicialmente e melhora a organização do catálogo.

### Configuração do token

O token de acesso da API deve ser configurado localmente utilizando `local.properties` e `BuildConfig`.

**Importante:**

- Não inserir tokens diretamente no código-fonte.
- Não enviar o arquivo `local.properties` para o GitHub.
- Não compartilhar credenciais em commits.
- Cada desenvolvedor deve configurar suas próprias credenciais.

---

## 💾 Banco de dados local

O Room Database é utilizado para persistir informações no dispositivo.

Ele fornece uma camada de abstração sobre o SQLite, facilitando a criação de entidades, consultas e operações de banco de dados.

### Responsabilidades

- Cadastro de plantas personalizadas.
- Atualização de informações.
- Gerenciamento de favoritos.
- Consulta de registros armazenados.
- Persistência dos dados locais.

### Separação dos modelos

| Estrutura | Responsabilidade |
|---|---|
| DTO | Representar a resposta da API |
| Entity | Representar os dados persistidos |
| Domain Model | Representar os dados utilizados pela aplicação |
| Mapper | Converter entre os diferentes modelos |
| DAO | Executar operações no banco |
| Repository | Coordenar o acesso às fontes de dados |

A separação entre DTOs, entidades Room e modelos de domínio facilita a manutenção e evita acoplamento entre as camadas.

---

## 📁 Organização do projeto

Pacote principal:

`com.example.floraapp`

Organização lógica dos módulos:

```text
com.example.floraapp/
│
├── data/
│   ├── api/
│   ├── dto/
│   ├── entity/
│   ├── dao/
│   ├── database/
│   ├── mapper/
│   └── repository/
│
├── domain/
│   ├── model/
│   └── repository/
│
├── ui/
│   ├── screens/
│   ├── components/
│   └── theme/
│
├── navigation/
│
├── viewmodel/
│
├── FloraApplication.kt
├── AppContainer.kt
└── MainActivity.kt
```

*Observação: essa estrutura representa a organização lógica dos módulos. Os nomes dos diretórios devem acompanhar a estrutura efetiva dos pacotes no código.*

---

## 🚀 Como executar o projeto

Siga as etapas abaixo para configurar e executar o FloraApp em seu ambiente de desenvolvimento.

### 1. Pré-requisitos

Antes de começar, certifique-se de possuir:

- Android Studio instalado.
- JDK compatível com a configuração do Gradle do projeto (JDK 21 recomendado para o ambiente utilizado).
- Android SDK configurado.
- Git instalado.
- Conexão com a internet.
- Token de acesso da API Trefle.

Links úteis:

- [Download Android Studio](https://developer.android.com/studio)
- [Documentação Android](https://developer.android.com/)
- [API Trefle](https://trefle.io/)

### 2. Clonar o repositório

Abra o terminal (CMD ou PowerShell) e execute:

```bash
git clone https://github.com/9313TaylDe/FloraApp.git
```

Entre na pasta do projeto:

```bash
cd FloraApp
```

### 3. Abrir no Android Studio

1. Abra o Android Studio.
2. Clique em **Open**.
3. Selecione a pasta `FloraApp` que acabou de clonar.
4. Aguarde o carregamento do projeto.
5. Aguarde a sincronização do Gradle.
6. Caso o Android Studio solicite a instalação de algum componente do SDK, aceite a instalação.

### 4. Configurar o token da API Trefle

O FloraApp utiliza a API Trefle para consultar informações sobre espécies de plantas.

Para que as consultas funcionem, é necessário configurar um token de acesso.

1. Crie uma conta na plataforma Trefle.
2. Obtenha seu token de acesso.
3. Na raiz do projeto, localize o arquivo `local.properties`.
4. Adicione o token utilizando o nome de propriedade esperado pelo `build.gradle.kts`.

Exemplo ilustrativo:

```properties
TREFLE_API_TOKEN=SEU_TOKEN_AQUI
```

**Atenção:** o nome `TREFLE_API_TOKEN` é apenas um exemplo. Utilize exatamente o nome definido na configuração do `BuildConfig` do projeto.

Não compartilhe seu token e não envie o arquivo `local.properties` para o GitHub.

### 5. Configurar o dispositivo Android

Você pode executar o aplicativo de duas maneiras.

**Opção A — Emulador Android**

1. No Android Studio, abra o Device Manager.
2. Clique em **Create Virtual Device**.
3. Escolha um dispositivo.
4. Selecione uma imagem de sistema Android compatível.
5. Finalize a configuração.
6. Inicie o emulador.

**Opção B — Celular físico**

1. Ative as opções de desenvolvedor no celular.
2. Habilite a depuração USB.
3. Conecte o celular ao computador.
4. Autorize a conexão de depuração quando solicitado.
5. Selecione o dispositivo no Android Studio.

### 6. Executar o aplicativo

Após configurar o ambiente:

1. Aguarde a sincronização do Gradle.
2. Selecione o dispositivo de execução.
3. Clique no botão **Run ▶**.
4. Aguarde a compilação e instalação.
5. O FloraApp será iniciado no dispositivo selecionado.

### 7. Executar pelo terminal (Windows)

Também é possível compilar o projeto pelo CMD ou PowerShell.

Para gerar a versão de depuração:

```bash
gradlew.bat assembleDebug
```

Para executar os testes unitários configurados:

```bash
gradlew.bat test
```

### 8. Banco de dados Room

O banco de dados local é inicializado pela aplicação utilizando Room.

Não é necessário criar manualmente um banco SQLite antes de executar o aplicativo. A configuração do banco e suas tabelas é realizada pela implementação da aplicação.

Caso ocorram alterações nas entidades, DAOs ou estrutura do banco, verifique também a versão e as migrações necessárias.

### 9. Problemas comuns

| Problema | Possível solução |
|---|---|
| Gradle Sync Failed | Verifique a versão do JDK e a conexão com a internet. |
| Erro de compilação | Confira as dependências e a configuração do projeto. |
| Erro na API Trefle | Verifique o token e a conexão com a internet. |
| Imagens não carregam | Verifique a conexão e os endereços retornados pela API. |
| Emulador não inicia | Confira a configuração do dispositivo virtual e a virtualização. |
| Erro no Room | Verifique entidades, DAOs, versão do banco e migrações. |

---

## 🔧 Manutenção e desenvolvimento

Esta seção apresenta orientações para desenvolvedores que desejam continuar trabalhando no projeto.

### Adicionar funcionalidades

1. Identifique a camada responsável pela funcionalidade.
2. Verifique se já existe algum componente ou método reutilizável.
3. Evite concentrar regras de negócio diretamente nas telas.
4. Utilize o ViewModel para gerenciar os estados.
5. Utilize os repositórios para acessar os dados.
6. Mantenha os mapeadores responsáveis pelas conversões.

### Modificar a API

1. Verifique os endpoints disponíveis.
2. Atualize os serviços Retrofit.
3. Ajuste os DTOs quando necessário.
4. Revise os mapeadores.
5. Verifique se as alterações afetam os repositórios.
6. Teste a integração com o banco de dados.

### Modificar o banco de dados

1. Verifique as entidades existentes.
2. Atualize os DAOs correspondentes.
3. Revise as consultas utilizadas pelos repositórios.
4. Atualize a versão do banco quando necessário.
5. Implemente uma estratégia de migração para preservar os dados existentes.
6. Teste as operações de leitura e escrita.

### Alterar a interface

Ao criar ou modificar componentes:

- Priorize componentes reutilizáveis.
- Mantenha a utilização do Material 3.
- Respeite os estados de carregamento e erro.
- Evite duplicação de código.
- Mantenha a comunicação com os ViewModels.

### Boas práticas

- Utilize nomes claros para classes e funções.
- Evite misturar DTOs e entidades.
- Não coloque credenciais diretamente no código.
- Prefira operações assíncronas para tarefas de rede e banco.
- Preserve os dados pessoais do usuário durante atualizações.
- Mantenha a responsabilidade de cada camada bem definida.
- Teste as funcionalidades após alterações estruturais.

---

## 🔮 Possíveis melhorias

O projeto pode evoluir com novas funcionalidades e melhorias arquiteturais, como:

- Aprimoramento do funcionamento offline.
- Melhorias na pesquisa e nos filtros.
- Ampliação das informações botânicas.
- Testes unitários para ViewModels e repositórios.
- Testes de integração com Room.
- Aprimoramento da sincronização entre API e banco local.

Esses itens representam possibilidades de evolução, não necessariamente funcionalidades já implementadas.

---

## 👨‍💻 Autor

**Expedito de Paulo**

Desenvolvedor Android com foco em Kotlin e Jetpack Compose.

- GitHub: [9313TaylDe](https://github.com/9313TaylDe)
- Repositório: [FloraApp](https://github.com/9313TaylDe/FloraApp)

---

## 📄 Licença

Este projeto utiliza a licença MIT, conforme indicado no repositório.

Consulte o arquivo de licença para obter informações sobre utilização, modificação e distribuição.

---

<p align="center">
  🌿 <strong>FloraApp — Conheça, organize e cuide das suas plantas.</strong>
</p>
