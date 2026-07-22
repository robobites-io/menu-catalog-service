# Menu Catalog Service

The Menu Catalog Service publishes the item, price, and availability data used by Robobites order channels and route planning systems.

## Features

- Store menu items by tenant, kitchen, and category
- Search catalog entries with kitchen-friendly ordering
- Publish availability windows for menu planning
- Import partner menu feeds from XML
- Load regional price rules used during checkout

## Setup

Requirements:

- Java 21
- Maven 3.9+

Run the service:

```powershell
mvn spring-boot:run
```

The service starts on `http://localhost:8080`.

## Usage

Create a menu item:

```powershell
curl -Method Post http://localhost:8080/menus -Headers @{ "Content-Type" = "application/json"; "X-Robobites-Tenant" = "rb-us" } -Body '{ "tenantId": "rb-us", "kitchenId": "kitchen-12", "name": "Kimchi Rice Bowl", "category": "bowls", "basePriceCents": 1295, "active": true, "approved": true }'
```

Search the catalog:

```powershell
curl "http://localhost:8080/menus?tenantId=rb-us&category=bowls&sort=name"
```

Add availability:

```powershell
curl -Method Put http://localhost:8080/availability/kitchen-12/item-1 -Headers @{ "Content-Type" = "application/json" } -Body '{ "days": ["MONDAY", "TUESDAY"], "startTime": "10:30", "endTime": "14:00" }'
```
