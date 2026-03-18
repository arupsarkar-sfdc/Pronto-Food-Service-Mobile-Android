# Pronto Food Delivery - Android (Salesforce Data Cloud Integration)

## 📌 Project Overview
**Pronto Food Delivery** is a modern Android application demonstrating a pattern-driven integration with the **Salesforce Data Cloud Engagement Mobile SDK**. 

The app mirrors a production-grade architecture (Clean Architecture + MVVM) to track behavioral data, manage user identities, and enforce privacy consent via the Data Cloud Mobile Connector.

---

## 🏗 Class Hierarchy & Relationship Diagram
The following diagram illustrates the dependency flow and architectural layers of the application, mirroring the **Salesforce Apex Trigger/Handler** pattern for clear separation of concerns.

```mermaid
classDiagram
    class ProntoApplication {
        «Entry Point»
        +DataCloudService dataCloudService
        +onCreate() bootstrap SDK
    }

    class DataCloudService {
        «SDK Manager»
        -isConfigured: Bool
        +configure(DataCloudConfiguration)
        +isOperational() : Bool
    }

    class HomeViewModel {
        «Presentation Logic»
        +restaurants: StateFlow
        +fullLog: StateFlow
        +trackRestaurantClick(Restaurant)
    }

    class DataCloudTrackable {
        «Interface / Mixin»
        +trackScreenView(String)
        +trackProductView(id, name, price)
        +trackProfileUpdate(fName, lName, email)
    }

    class EngagementServiceImpl {
        «Event Engine»
        +latestPayload: SharedFlow
        +trackCatalogView(id, type)
        -sendSchemaEvent(type, attributes)
        -broadcastPayload(String)
    }

    class ConsentService {
        «Privacy Manager»
        +consentStatus: StateFlow
        +updateConsent(ConsentStatus)
        delegates to CdpSdk.consent
    }

    class ProfileDataService {
        «Identity Manager»
        +profileState: StateFlow
        +setKnownProfile(fName, lName, email)
        syncs to sdk.identity API
    }

    %% Relationships
    ProntoApplication --|> DataCloudService : initializes
    DataCloudService --|> EngagementServiceImpl : logs init state
    HomeViewModel --|> DataCloudTrackable : implements
    DataCloudTrackable ..> EngagementServiceImpl : delegates tracking
    DataCloudTrackable ..> ProfileDataService : delegates identity
    ConsentService ..> EngagementServiceImpl : enforces flow
```

---

## ⚙️ Credentials Configuration
Before building the application, you must provide your unique Salesforce Data Cloud credentials.

1. Open `app/src/main/java/com/pronto/fooddelivery/ProntoApplication.kt`.
2. Locate the `DataCloudConfiguration` block in the `onCreate()` method.
3. Replace the placeholders with your values from the **Salesforce Mobile Connector**:

```kotlin
val config = DataCloudConfiguration(
    appId = "YOUR_APP_ID",           // Your Mobile Connector App ID
    endpoint = "YOUR_ENDPOINT_URL",  // Your Tenant Specific Endpoint
    enableLogging = true,
    trackLifecycle = true,
    trackScreens = true
)
```

---

## 🚀 Key Functionality & Code Citations

### **1. SDK Bootstrapping**
The application uses a centralized `DataCloudService` to initialize the Salesforce SDK. This ensures the configuration is applied exactly once and respects the environment settings (Logging, Lifecycle, Screen Tracking).
*   **Reference:** [Salesforce Mobile Connector Setup](https://help.salesforce.com/s/articleView?id=sf.c360_a_setup_mobile_connector.htm)

### **2. Dataspace Configuration**
By default, the SDK uses the `"default"` dataspace. However, the architecture is designed to support custom dataspaces for multi-tenant or segmented environments. This is controlled via the `DataCloudConfiguration` model.

To configure a custom dataspace, update the initialization in `ProntoApplication.kt`:
```kotlin
val config = DataCloudConfiguration(
    appId = "YOUR_APP_ID",
    endpoint = "YOUR_ENDPOINT",
    personalizationDataspace = "your_custom_dataspace_name" // Change from "default"
)
```
*Note: In the current version, this value is passed to the Personalization module configuration during bootstrap.*

### **3. Behavioral & Identity Tracking**
Events are captured using the `EngagementService`. We use **Structured Catalog Events** for restaurant clicks and the **Identity API** for profile updates.
*   **Catalog Mapping:** `id: "Pizza"`, `type: "ViewCatalogObject"`.
*   **Identity Mapping:** Links anonymous `deviceId` to a unique `email`.
*   **Reference:** [Capturing Engagement Data](https://developer.salesforce.com/docs/data/data-cloud-engagement-mobile-sdk/guide/c360a-api-engagement-mobile-sdk-capturing-engagement-data.html)

### **4. Privacy & Consent Enforcement**
The `ConsentService` manages the state of data collection. In compliance with Salesforce requirements, the SDK remains in a "Pending" state (queuing events locally) until an explicit `OPT_IN` is granted.
*   **Reference:** [Consent Management API](https://developer.salesforce.com/docs/data/data-cloud-engagement-mobile-sdk/guide/c360a-api-engagement-mobile-sdk-consent.html)

### **5. Real-time Payload Inspector**
To facilitate educational discovery, the app includes a **Live Salesforce Logs** card. This component observes the `EngagementService.latestPayload` stream and displays the raw JSON being transmitted to Salesforce.

---

## 🏗 Architecture Patterns (Refactoring Guru)
*   **Singleton:** All core services are Hilt-managed singletons to maintain a consistent SDK state.
*   **Strategy:** Interchangeable sorting logic for the restaurant discovery list.
*   **Repository:** Abstraction of the data layer to support mock and remote Data Cloud sources.
*   **Observer:** Real-time UI updates via Kotlin `StateFlow`.

---

## 🛠 Setup & Build
1. Open project in **Android Studio (Ladybug 2024.2.1 or later)**.
2. Ensure **Java 17** is the selected JDK.
3. Sync Gradle and run on a physical device.
4. Verify the `Build Version: 1.1.1` appears at the bottom.
