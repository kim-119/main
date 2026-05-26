# COURSE_BOUNDARY.md

## 1. 문서 목적

이 문서는 `NakdongWaterQuality` Android 과제를 구현할 때 사용할 수 있는 수업 학습 범위를 정리한 기준 문서다.

이 프로젝트는 공공데이터포털/오디클라우드 API를 사용해 `한국수자원공사_낙동강 고도정수처리정수장 수질정보` 데이터를 조회하고, Jetpack Compose 화면에 보기 좋은 리스트 형태로 출력하는 앱을 만드는 것을 목표로 한다.

목표는 상용 앱 수준의 과도한 구조가 아니라, 수업에서 배운 범위 안에서 안정적으로 동작하는 Android 앱을 만드는 것이다.

프로젝트명:

```text
NakdongWaterQuality
```

패키지명:

```kotlin
com.example.nakdongwaterquality
```

---

## 2. 수업에서 배운 전체 범위

### 2.1 Android 프로젝트 생성과 실행

수업에서 배운 내용:

- Android Studio에서 새 프로젝트 만들기
- `Empty Activity` 템플릿 선택
- 앱 이름 설정
- 패키지 이름 설정
- Minimum SDK 설정
- Kotlin DSL 기반 Gradle 설정
- Android Studio 프로젝트 구조 확인
- `app` 모듈
- `manifests`
- `kotlin+java`
- `res`
- `Gradle Scripts`
- `build.gradle.kts`
- `libs.versions.toml`
- `settings.gradle.kts`
- Android Emulator 실행
- Device Manager 사용
- Running Device 확인
- 상단 실행 버튼으로 앱 실행
- 실제 스마트폰 실행
- 개발자 옵션 활성화
- USB 디버깅
- 무선 디버깅
- AndroidManifest.xml 수정

이번 과제 적용:

- 프로젝트는 Empty Activity 기반이어야 한다.
- 패키지명은 `com.example.nakdongwaterquality`로 통일한다.
- Minimum SDK는 수업 기준에 맞춰 API 31 이상을 사용한다.
- 인터넷 API 호출을 위해 Manifest에 INTERNET 권한을 추가한다.

---

### 2.2 Activity

수업에서 배운 내용:

- Activity는 Android 애플리케이션의 UI 진입점이다.
- Activity는 Android 운영체제가 lifecycle을 직접 관리한다.
- 개발자가 Activity를 직접 `new`로 생성하지 않는다.
- Activity는 `AndroidManifest.xml`에 등록되어야 한다.
- 한 앱은 여러 Activity를 가질 수 있다.
- Compose 기반 앱에서는 일반적으로 Single Activity 구조를 사용할 수 있다.

사용 가능한 코드 요소:

- `ComponentActivity`
- `onCreate`
- `super.onCreate(savedInstanceState)`
- `setContent`
- `enableEdgeToEdge`

이번 과제 적용:

- `MainActivity`는 `ComponentActivity`를 상속한다.
- `onCreate`에서 `setContent`를 호출해 Compose UI를 실행한다.
- Hilt를 사용할 경우 `MainActivity`에 `@AndroidEntryPoint`를 붙인다.

---

### 2.3 Jetpack Compose 기본

수업에서 배운 내용:

- `@Composable` 함수는 UI를 생성하는 함수다.
- `@Preview`는 UI 미리보기용이다.
- `setContent` 안에서 Composable을 호출해 화면을 구성한다.
- Compose에서는 상태가 바뀌면 Composable이 다시 호출되어 UI가 갱신된다.

사용 가능한 Composable:

- `Text`
- `Button`
- `Image`
- `Column`
- `Row`
- `Box`
- `Spacer`
- `Scaffold`
- `MaterialTheme`
- `Card`
- `LazyColumn`
- `TextField`
- `CircularProgressIndicator`
- `HorizontalDivider`

이번 과제 적용:

- API 데이터 목록은 `LazyColumn`으로 출력한다.
- 각 데이터 항목은 `Card`로 출력한다.
- 전체 화면은 `Scaffold`로 구성한다.
- 상단 제목은 `TopAppBar`로 출력한다.
- 로딩 상태에서는 `CircularProgressIndicator`를 사용한다.
- 오류 상태에서는 `Text`와 `Button`을 사용한다.

---

### 2.4 Modifier

수업에서 배운 내용:

- Modifier는 Composable의 크기, 여백, 배경, 클릭, 모양 등을 바꾸는 객체다.
- Modifier는 순차적으로 적용되며 순서에 따라 결과가 달라질 수 있다.

사용 가능한 Modifier:

- `Modifier.fillMaxSize()`
- `Modifier.fillMaxWidth()`
- `Modifier.padding()`
- `Modifier.size()`
- `Modifier.background()`
- `Modifier.border()`
- `Modifier.clip()`
- `Modifier.clickable()`

사용 가능한 Shape 관련 요소:

- `CircleShape`
- `RoundedCornerShape`

이번 과제 적용:

- 화면 전체에는 `fillMaxSize()`를 사용한다.
- 리스트와 카드에는 `padding()`을 사용해 여백을 준다.
- 카드 내부 텍스트는 `Column`으로 정리한다.
- 배운 범위 안에서 화면을 보기 좋게 만들기 위해 `Card`, `padding`, `MaterialTheme.typography`, `MaterialTheme.colorScheme`을 적극 활용한다.

---

### 2.5 State와 Recomposition

수업에서 배운 내용:

- Compose UI는 상태가 바뀌면 다시 그려진다.
- `remember`를 사용해 Composable 내부 상태를 저장할 수 있다.
- `mutableStateOf`를 사용해 변경 가능한 상태를 만들 수 있다.
- 상태 변경은 recomposition을 유발한다.

흐름:

```text
Event -> Update State -> Recomposition -> Update UI
```

사용 가능한 요소:

- `remember`
- `mutableStateOf`
- `mutableIntStateOf`
- `MutableState`
- `.value`
- `TextField`
- `onValueChange`

이번 과제 적용:

- 단순 UI 내부 상태가 필요하면 `remember`를 사용할 수 있다.
- 하지만 API 데이터, 로딩 상태, 오류 상태는 ViewModel의 `StateFlow`로 관리한다.

---

### 2.6 State Hoisting

수업에서 배운 내용:

- 상태를 여러 Composable이 공유해야 하면 부모 Composable이 상태를 소유한다.
- 자식 Composable은 값과 이벤트 함수를 전달받는다.
- 상태를 끌어올리는 구조를 State Hoisting이라고 한다.

사용 가능한 형태:

- `(String) -> Unit`
- `(Int) -> Unit`
- `() -> Unit`
- `::functionName`

이번 과제 적용:

- `WaterQualityApp`은 화면 상태를 받아 각 상태 화면으로 분기한다.
- `새로고침`, `다시 시도` 버튼은 ViewModel의 `fetchWaterQuality()` 함수를 이벤트로 전달받아 호출한다.

---

### 2.7 Material Design 3 / Material UI

수업에서 배운 내용:

- Material Design 3는 Google의 디자인 시스템이다.
- 화면 요소는 높이, 색상, 터치 피드백 등의 디자인 원칙을 가진다.
- `Scaffold`는 Material 앱의 기본 화면 뼈대를 제공한다.
- `TopAppBar`, `FloatingActionButton`, `content`, `bottomBar` 등을 구성할 수 있다.
- Theme는 `Color.kt`, `Type.kt`, `Theme.kt`에서 관리할 수 있다.

사용 가능한 요소:

- `MaterialTheme`
- `MaterialTheme.colorScheme`
- `MaterialTheme.typography`
- `Scaffold`
- `TopAppBar`
- `TopAppBarDefaults`
- `FloatingActionButton`
- `Card`
- `Button`
- `Text`
- `CircularProgressIndicator`

이번 과제 적용:

- `Scaffold`와 `TopAppBar`를 사용한다.
- `MaterialTheme.colorScheme.primaryContainer` 또는 `primary`를 사용해 상단바 색을 지정할 수 있다.
- `MaterialTheme.typography.titleMedium`, `bodyMedium`, `labelMedium` 등을 사용해 텍스트 계층을 만든다.
- UI는 배운 범위 안에서 최대한 정돈되게 만든다.
- 복잡한 커스텀 디자인 라이브러리는 사용하지 않는다.

---

### 2.8 List / LazyColumn

수업에서 배운 내용:

- `Column`은 모든 아이템을 한 번에 그린다.
- `LazyColumn`은 화면에 보이는 아이템만 그린다.
- 데이터가 많은 리스트는 `LazyColumn`이 적합하다.
- `item`은 단일 항목을 넣을 때 사용한다.
- `items`는 리스트 데이터를 반복 출력할 때 사용한다.
- 리스트 항목은 `Card`로 감싸면 보기 좋게 표현할 수 있다.

사용 가능한 요소:

- `LazyColumn`
- `item`
- `items`
- `Card`
- `Row`
- `Column`
- `PaddingValues`
- `Arrangement.spacedBy`
- `contentPadding`

이번 과제 적용:

- 공공 API의 `data` 배열을 `LazyColumn`으로 출력한다.
- 각 `JsonObject`는 하나의 `Card`로 출력한다.
- 상단에는 전체 데이터 수, 현재 표시 수, 새로고침 버튼을 배치한다.

---

### 2.9 온라인 이미지 로딩

수업에서 배운 내용:

- Android 기본 이미지는 `res/drawable` 안의 리소스를 사용할 수 있다.
- 온라인 이미지를 출력하려면 Coil 같은 추가 라이브러리를 사용할 수 있다.
- `AsyncImage`를 사용한 온라인 이미지 출력도 배웠다.

이번 과제 적용:

- 현재 API 데이터는 수질 정보 텍스트 중심이다.
- 온라인 이미지가 필요하지 않으므로 Coil은 사용하지 않는다.
- 아이콘이 꼭 필요하면 Vector Asset을 직접 추가하는 방식은 가능하지만, 이번 앱은 텍스트 UI만으로 충분하다.

---

### 2.10 Navigation과 Lifecycle

수업에서 배운 내용:

- 기존에는 여러 Activity로 화면 이동을 구현할 수 있었다.
- Compose에서는 Single Activity + 여러 Composable 구조로 화면 이동을 구현할 수 있다.
- `NavController`, `NavHost`, Route를 사용해 화면을 이동할 수 있다.
- 2024년 하반기 이후 Navigation에서는 문자열 기반보다 Type-Safe Route를 사용할 수 있다.
- `@Serializable object Route`
- `@Serializable data class Route`
- `navController.navigate(...)`
- `navController.popBackStack()`
- `backStackEntry.toRoute<T>()`

Composable lifecycle:

```text
enter -> recompose -> leave
```

Side Effect:

- Composable이 직접 네트워크 요청이나 DB 작업을 수행하면 문제가 생길 수 있다.
- `LaunchedEffect`는 Composable이 enter될 때 실행되고 leave될 때 취소될 수 있다.
- key가 바뀌면 기존 작업을 취소하고 다시 시작한다.

이번 과제 적용:

- 현재 앱은 단일 화면 API 리스트 앱이다.
- 상세 화면 요구사항이 없으므로 Navigation은 사용하지 않는다.
- 네트워크 요청은 Composable에서 직접 하지 않고 ViewModel에서 수행한다.

---

### 2.11 ViewModel

수업에서 배운 내용:

- 화면 회전이 발생하면 Activity가 destroy되고 새로 생성될 수 있다.
- `remember`만 사용하면 화면 회전 시 입력값이나 상태가 사라질 수 있다.
- ViewModel은 UI에 표시될 데이터를 저장하는 클래스다.
- ViewModel은 구성 변경에도 데이터를 유지한다.
- ViewModel은 `ViewModelStoreOwner`와 연결된다.
- Activity에서는 `by viewModels()`로 ViewModel을 얻을 수 있다.
- Composable에서는 `viewModel()` 또는 Hilt 사용 시 `hiltViewModel()`을 사용할 수 있다.

사용 가능한 요소:

- `ViewModel`
- `by viewModels()`
- `viewModel()`
- `hiltViewModel()`
- `MutableStateFlow`
- `StateFlow`
- `asStateFlow()`
- `collectAsState()`
- `viewModelScope`

이번 과제 적용:

- API 로딩/성공/실패 상태는 ViewModel에서 관리한다.
- UI는 `collectAsState()`로 상태를 관찰한다.
- Hilt를 사용할 경우 `@HiltViewModel`과 `hiltViewModel()`을 사용한다.

---

### 2.12 Coroutine

수업에서 배운 내용:

- Android 앱은 Main Thread를 가진다.
- Main Thread는 UI 렌더링과 사용자 입력 처리를 담당한다.
- Main Thread가 오래 멈추면 화면이 멈추거나 ANR이 발생할 수 있다.
- Coroutine은 경량 스레드처럼 동시성을 제공한다.
- Coroutine은 CoroutineScope 안에서 실행된다.
- Android에서는 `viewModelScope`를 사용할 수 있다.
- 네트워크, 파일, DB 같은 입출력 작업은 `Dispatchers.IO`를 사용할 수 있다.
- `delay`는 Coroutine만 지연시키고 Thread 전체를 막지 않는다.

사용 가능한 요소:

- `viewModelScope.launch`
- `Dispatchers.IO`
- `Dispatchers.Main`
- `Dispatchers.Default`
- `delay`
- `suspend fun`

이번 과제 적용:

- Retrofit API 함수는 `suspend fun`으로 선언한다.
- ViewModel에서 `viewModelScope.launch`로 API 요청을 수행한다.
- 필요하면 `Dispatchers.IO`를 사용해 네트워크 요청을 수행한다.

---

### 2.13 Retrofit HTTP Client

수업에서 배운 내용:

- Retrofit2는 HTTP Client다.
- OkHttp 기반으로 동작한다.
- Interface에 HTTP 요청 함수를 선언하면 Retrofit이 구현체를 생성한다.
- `@GET`, `@Path`, `@Query`를 사용할 수 있다.
- API 요청 함수는 `suspend fun`으로 만들 수 있다.
- `kotlinx.serialization`을 사용해 JSON 응답을 Kotlin 객체로 변환할 수 있다.
- `Json { ignoreUnknownKeys = true }`를 사용하면 DTO에 없는 필드를 무시할 수 있다.

사용 가능한 요소:

- `Retrofit`
- `Retrofit.Builder()`
- `.baseUrl(...)`
- `.addConverterFactory(...)`
- `.build()`
- `retrofit.create(Api::class.java)`
- `@GET`
- `@Path`
- `@Query`
- `@Serializable`
- `Json`
- `ignoreUnknownKeys`
- `isLenient`
- `asConverterFactory`

이번 과제 적용:

- 공공데이터 API 호출에 Retrofit을 사용한다.
- Base URL은 `https://api.odcloud.kr/api/`로 설정한다.
- 응답은 `WaterQualityResponse`로 받는다.
- `data` 내부는 컬럼명이 유동적일 수 있으므로 `List<JsonObject>`로 받는다.

---

### 2.14 MVVM 기본

수업에서 배운 내용:

- MVVM은 Model - View - ViewModel 구조다.
- View는 UI 출력과 사용자 입력 처리를 담당한다.
- ViewModel은 View를 위한 상태와 데이터를 제공한다.
- Model은 데이터의 출처다.
- UI와 비즈니스 로직을 분리할 수 있다.
- UI 상태는 Loading / Success / Error 등으로 나눌 수 있다.

사용 가능한 요소:

- `sealed interface`
- `data object`
- `data class`
- `Loading`
- `Success`
- `Error`
- `StateFlow`

이번 과제 적용:

- `WaterQualityUiState`를 `Loading`, `Success`, `Error`로 나눈다.
- ViewModel이 Repository를 호출해 데이터를 가져온다.
- Compose UI는 상태에 따라 화면을 분기한다.

---

### 2.15 Repository 패턴

수업에서 배운 내용:

- ViewModel이 직접 HTTP 요청을 보내면 데이터 출처 변경 시 ViewModel 수정이 커진다.
- Repository는 데이터 공급원을 감싸는 Model 계층 역할을 한다.
- Repository는 interface로 선언할 수 있다.
- Remote 구현체, Local DB 구현체 등을 바꿔도 ViewModel은 같은 메서드를 호출할 수 있다.

사용 가능한 요소:

- Repository interface
- Repository 구현체
- Remote Repository 구현체
- ViewModel에서 Repository 호출

구조:

```text
View -> ViewModel -> Repository -> Retrofit API -> Remote Server
```

이번 과제 적용:

- `WaterQualityRepository` interface를 만든다.
- `WaterQualityRepositoryImpl`이 Retrofit API를 호출한다.
- ViewModel은 `WaterQualityRepository`만 의존한다.

---

### 2.16 Hilt 의존성 주입

수업에서 배운 내용:

- Hilt는 Android용 의존성 주입 라이브러리다.
- Java Dagger 기반이다.
- Annotation 기반으로 사용한다.
- Android app lifecycle에 맞게 의존성을 관리할 수 있다.
- ViewModel, Repository, Retrofit API 객체 생성과 연결에 사용할 수 있다.

사용 가능한 요소:

- `@HiltAndroidApp`
- `@AndroidEntryPoint`
- `@HiltViewModel`
- `@Inject`
- `@Module`
- `@InstallIn`
- `SingletonComponent`
- `@Provides`
- `@Binds`
- `@Singleton`
- `hiltViewModel()`

개념:

- `@HiltAndroidApp`: Application 클래스에 붙여 앱 전체 DI 컨테이너를 생성한다.
- `@AndroidEntryPoint`: Activity에 붙여 의존성 주입 진입점을 만든다.
- `@HiltViewModel`: ViewModel을 Hilt가 생성하고 관리하게 한다.
- `@Inject constructor`: 생성자 주입을 의미한다.
- `@Module`: 객체 생성 방법을 알려주는 설정 클래스다.
- `@Provides`: Retrofit, API처럼 직접 객체를 만들어 반환할 때 사용한다.
- `@Binds`: interface에 어떤 구현체를 연결할지 지정할 때 사용한다.
- `@Singleton`: 앱 실행 동안 하나의 인스턴스를 공유한다.

이번 과제 적용:

- Hilt와 Repository는 수업에서 배운 범위이므로 사용할 수 있다.
- `Application` 클래스를 만들고 `@HiltAndroidApp`을 붙인다.
- `MainActivity`에 `@AndroidEntryPoint`를 붙인다.
- ViewModel에 `@HiltViewModel`을 붙인다.
- NetworkModule에서 Retrofit과 API를 제공한다.
- RepositoryModule에서 Repository interface와 구현체를 연결한다.

---

### 2.17 DTO와 Model 분리

수업에서 배운 내용:

- DTO는 API 응답 구조를 담는다.
- Model은 앱 내부에서 사용할 데이터 구조다.
- Mapper를 통해 DTO를 Model로 변환할 수 있다.
- `toModel()` 같은 확장 함수를 사용할 수 있다.

이번 과제 적용:

- 공공데이터 API는 한글 컬럼명과 연도별 컬럼 변동 가능성이 있다.
- 그래서 이번 과제에서는 DTO와 Model을 세밀하게 분리하기보다 `JsonObject` 기반으로 유연하게 출력한다.
- 즉, `WaterQualityResponse`의 `data`는 `List<JsonObject>`로 둔다.

---

### 2.18 Room ORM / SQLite

수업에서 배운 내용:

- SQLite는 앱 내부 저장소에 생성되는 로컬 데이터베이스다.
- Room은 Google이 만든 SQLite ORM이다.
- `@Entity`는 테이블을 정의한다.
- `@Dao`는 쿼리를 정의한다.
- `@Database`는 데이터베이스를 정의한다.
- DAO는 Flow를 반환할 수 있다.
- 데이터가 수정되면 Flow를 구독하는 쪽으로 자동 전달될 수 있다.
- Hilt와 Room을 함께 사용할 수 있다.

사용 가능한 요소:

- `@Entity`
- `@PrimaryKey`
- `@Dao`
- `@Query`
- `@Insert`
- `@Delete`
- `@Database`
- `RoomDatabase`
- `Room.databaseBuilder`
- `Flow`
- Repository와 Room 연동

이번 과제 적용:

- 현재 과제는 원격 API 조회 후 화면 출력이 목표다.
- 로컬 저장, 메모 작성, 삭제 기능이 요구되지 않는다.
- 따라서 Room은 수업에서 배웠지만 이번 앱에는 사용하지 않는다.

---

## 3. 현재 과제에서 사용할 최종 구조

이번 앱은 다음 구조로 구현한다.

```text
Compose View
↓
WaterQualityViewModel
↓
WaterQualityRepository
↓
WaterQualityApi
↓
공공데이터 API
```

사용할 기술:

- Kotlin
- Jetpack Compose
- Material3
- Scaffold
- TopAppBar
- LazyColumn
- Card
- ViewModel
- StateFlow
- Coroutine
- Retrofit2
- kotlinx.serialization
- Repository
- Hilt

이번 앱에서 사용하지 않을 기술:

- Room
- Navigation
- Coil
- Paging
- Clean Architecture
- OkHttp Interceptor
- 멀티 모듈 구조

이유:

- Room은 로컬 DB 저장 기능이 필요할 때 사용한다.
- Navigation은 여러 화면 이동이 필요할 때 사용한다.
- 현재 앱은 단일 화면 API 조회 앱이므로 둘 다 필수 요구사항이 아니다.

---

## 4. API 정보

Base URL:

```text
https://api.odcloud.kr/api/
```

Endpoint:

```text
15117566/v1/uddi:216cd1d1-6b2f-48f4-94a6-bc0d2a6f2944
```

요청 형태:

```text
GET https://api.odcloud.kr/api/15117566/v1/uddi:216cd1d1-6b2f-48f4-94a6-bc0d2a6f2944?page=1&perPage=20&serviceKey=내_API_키
```

API 키 placeholder:

```kotlin
private const val SERVICE_KEY = "여기에_공공데이터_API_키_붙여넣기"
```

---

## 5. API 응답 DTO

다음 구조를 사용한다.

```kotlin
@Serializable
data class WaterQualityResponse(
    val currentCount: Int = 0,
    val data: List<JsonObject> = emptyList(),
    val matchCount: Int = 0,
    val page: Int = 1,
    val perPage: Int = 10,
    val totalCount: Int = 0
)
```

이유:

- 공공데이터 API의 `data` 내부 컬럼명은 한글일 수 있다.
- 연도별 endpoint마다 컬럼명이 다를 수 있다.
- 특정 필드명 DTO로 고정하면 파싱 실패 가능성이 있다.
- `JsonObject`로 받으면 모든 key-value를 그대로 화면에 출력할 수 있다.

---

## 6. 구현 파일 구조

다음 파일 구조를 기준으로 한다.

```text
app/src/main/AndroidManifest.xml

app/src/main/java/com/example/nakdongwaterquality/NakdongWaterQualityApplication.kt

app/src/main/java/com/example/nakdongwaterquality/MainActivity.kt

app/src/main/java/com/example/nakdongwaterquality/data/remote/WaterQualityApi.kt

app/src/main/java/com/example/nakdongwaterquality/data/remote/NetworkModule.kt

app/src/main/java/com/example/nakdongwaterquality/data/repository/WaterQualityRepository.kt

app/src/main/java/com/example/nakdongwaterquality/data/repository/WaterQualityRepositoryImpl.kt

app/src/main/java/com/example/nakdongwaterquality/di/RepositoryModule.kt

app/src/main/java/com/example/nakdongwaterquality/ui/WaterQualityViewModel.kt

gradle/libs.versions.toml

app/build.gradle.kts
```

---

## 7. Gradle 기준

기본 버전:

```toml
agp = "8.12.3"
kotlin = "2.0.21"
composeBom = "2024.09.00"
```

Android 설정:

```kotlin
compileSdk = 36
minSdk = 31
targetSdk = 36
```

Hilt 사용 시:

```toml
hilt = "2.59.2"
hiltNavigationCompose = "1.3.0"
ksp = "2.3.7"
```

사용 가능한 주요 의존성:

```text
androidx.core:core-ktx
androidx.activity:activity-compose
androidx.lifecycle:lifecycle-runtime-ktx
androidx.lifecycle:lifecycle-viewmodel-ktx
androidx.lifecycle:lifecycle-viewmodel-compose
androidx.compose:compose-bom
androidx.compose.ui:ui
androidx.compose.ui:ui-graphics
androidx.compose.ui:ui-tooling-preview
androidx.compose.material3:material3
org.jetbrains.kotlinx:kotlinx-serialization-json
com.squareup.retrofit2:retrofit
com.squareup.retrofit2:converter-kotlinx-serialization
com.google.dagger:hilt-android
com.google.dagger:hilt-android-compiler
androidx.hilt:hilt-navigation-compose
```

---

## 8. AndroidManifest 기준

반드시 INTERNET 권한을 추가한다.

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

조건:

- `<manifest>` 태그는 한 번만 작성한다.
- `<uses-permission>`은 `<application>` 밖에 둔다.
- `<uses-permission>`은 `<manifest>` 안에 둔다.
- Hilt를 사용할 경우 `<application>`에 `android:name=".NakdongWaterQualityApplication"`을 추가한다.
- MainActivity는 `.MainActivity`로 등록한다.

---

## 9. UI 요구사항

UI는 수업에서 배운 Compose와 Material3 범위 안에서 최대한 보기 좋게 만든다.

### 9.1 전체 화면

사용:

- `Scaffold`
- `TopAppBar`
- `MaterialTheme`
- `Column`
- `LazyColumn`

상단바:

```text
낙동강 정수장 수질정보
```

상단바 색상:

- `MaterialTheme.colorScheme.primaryContainer`
- 또는 `MaterialTheme.colorScheme.primary`

---

### 9.2 Loading 화면

출력 요소:

- `CircularProgressIndicator`
- `Text("데이터를 불러오는 중입니다.")`

배치:

- 화면 중앙 정렬
- `Column`
- `horizontalAlignment = Alignment.CenterHorizontally`
- `verticalArrangement = Arrangement.Center`

---

### 9.3 Error 화면

출력 요소:

- `Text("데이터 조회 실패")`
- 오류 메시지
- `Button`
- `Text("다시 시도")`

배치:

- 화면 중앙 정렬
- 오류 메시지는 너무 길 수 있으므로 Column 안에 출력
- 버튼 클릭 시 다시 API 요청

---

### 9.4 Success 화면

상단 요약 영역:

- 전체 데이터 수
- 현재 표시 데이터 수
- 새로고침 버튼

구성:

- `Column`
- `Row`
- `Text`
- `Button`

리스트 영역:

- `LazyColumn`
- `Card`
- `Column`
- `Text`
- `Spacer`

각 카드:

- 제목: `getMainTitle(item)`
- 본문: `JsonObject`의 모든 key-value
- 제목은 `MaterialTheme.typography.titleMedium`
- key-value는 `MaterialTheme.typography.bodyMedium`
- 카드 사이 간격은 `Arrangement.spacedBy(8.dp)` 또는 `12.dp`
- 화면 전체 여백은 `PaddingValues(12.dp)` 또는 `16.dp`
- 카드 내부 여백은 `Modifier.padding(16.dp)`

---

## 10. 카드 제목 기준

카드 제목은 다음 key 중 존재하는 값을 우선 사용한다.

```text
정수장명
취수장명
측정소명
지점명
시설명
구분
```

없으면 다음을 사용한다.

```text
수질 데이터
```

---

## 11. 금지 사항

현재 과제에서는 아래를 사용하지 않는다.

- Room
- Navigation
- NavHost
- NavController
- Paging
- Coil
- OkHttp Interceptor
- Clean Architecture
- 멀티 모듈
- 수업에서 배우지 않은 외부 라이브러리
- 과도한 추상화
- 필요 없는 상세 화면
- 필요 없는 로컬 저장 기능

---

## 12. 구현 원칙

1. COURSE_BOUNDARY.md에 적힌 범위 안에서만 구현한다.
2. 현재 과제에 필요 없는 기술은 사용하지 않는다.
3. Hilt와 Repository는 수업에서 배운 범위이므로 사용한다.
4. Room은 배웠지만 현재 과제에는 불필요하므로 사용하지 않는다.
5. Navigation은 배웠지만 현재 과제에는 단일 화면만 필요하므로 사용하지 않는다.
6. UI는 배운 Compose/Material3 요소만 사용해서 최대한 보기 좋게 구성한다.
7. 공공 API 응답은 `JsonObject`로 유연하게 처리한다.
8. API 키는 placeholder로 남긴다.
9. Gradle 오류가 나면 alias와 버전 카탈로그를 확인한다.
10. Manifest에 `<manifest>` 태그를 중복 작성하지 않는다.
