# Banking System Flowchart

## System Workflow

```mermaid
flowchart TD
    A([Start]) --> B[Display Banking Menu]
    B --> C[Enter User Choice]
    C --> D{Choice}
    D -->|1| E[Create Account]
    D -->|2| F[View Account]
    D -->|3| G[Deposit]
    D -->|4| H[Withdraw]
    D -->|5| I[Display All Accounts]
    D -->|6| J[Transaction History]
    D -->|7| K([Exit])
    D -->|Invalid| L[Display Invalid Choice]
    E --> B
    F --> B
    G --> B
    H --> B
    I --> B
    J --> B
    L --> B
    K --> M([Stop])
```
