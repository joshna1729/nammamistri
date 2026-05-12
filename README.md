# 🧱 Namma-Mistri
### *Construction Assistant for the Local Builder*

> **Empowering rural masons (Mistris) with digital tools — Bill of Materials, Labour Diary, Site Gallery, and GenAI guidance — all in Kannada.**

---

## 📋 Table of Contents

- [Overview](#overview)
- [Problem Statement](#problem-statement)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [App Structure](#app-structure)
- [Functional Requirements](#functional-requirements)
- [Non-Functional Requirements](#non-functional-requirements)
- [Success Criteria](#success-criteria)
- [Impact Goals](#impact-goals)
- [Getting Started](#getting-started)
- [Project Scope](#project-scope)

---

## Overview

| Attribute | Detail |
|-----------|--------|
| **Project Name** | Namma-Mistri |
| **Domain** | Construction Tech / Rural Empowerment |
| **Platform** | Android (Kotlin / Java) |
| **AI Integration** | Google Gemini API (`gemini-1.5-flash`) |
| **Language Support** | Kannada (Primary) + English |
| **Target Users** | Local Masons (Mistris), Rural Contractors |
| **Min SDK** | API 24 (Android 7.0) |
| **Target SDK** | API 34 (Android 14) |

Namma-Mistri digitises the three pillars of a Mistri's daily work: **Material Planning**, **Labour Management**, and **Client Communication**. By combining standard civil engineering formulas with a GenAI assistant, the app bridges the gap between informal rural construction and the precision tools available to large firms.

---

## Problem Statement

Masons are the backbone of rural construction in India — yet they operate entirely without digital tools.

| Pain Point | Impact |
|------------|--------|
| 📦 No BoM Tool | Materials estimated by eye — leads to **15–30% wastage or shortage** |
| 📓 Manual Wage Tracking | Paper diaries are lost; disputes over advances are common |
| 📸 No Progress Evidence | House owners doubt quality without visual proof of work |
| 💰 Material Price Fog | Mistri unaware of current market rates; overcharged by suppliers |

---

## Features

### ✅ Must-Have (MVP)

| # | Feature | Description |
|---|---------|-------------|
| M1 | **Wall BoM Calculator** | Bricks + cement + sand for any wall dimension & thickness |
| M2 | **Labour Attendance Log** | Daily present/absent + advance tracking per worker |
| M3 | **Balance Due Computation** | Auto: `Total Earned – Advances = Balance Due` |
| M4 | **Multi-Site Support** | Create & switch between multiple project sites |
| M5 | **Local Rate Card** | User-editable material prices used in cost estimates |
| M6 | **Site Photo Gallery** | Camera capture + date-tagged storage per site |
| M7 | **Kannada UI** | All screens in Kannada with large, icon-based buttons |
| M8 | **Offline Operation** | No internet required for calculator, diary & gallery |

### 💡 Good-to-Have (Post-MVP)

| # | Feature | Description |
|---|---------|-------------|
| G1 | **GenAI Assistant (Gemini)** | Chat + voice Q&A in Kannada for construction guidance |
| G2 | **PDF BoM Report Export** | One-tap PDF export of material list to share with client |
| G3 | **Floor / Column Calculator** | Extend BoM to slabs, columns, and plaster estimation |
| G4 | **Material Cost Summary** | Total estimated cost using rate card per project |
| G5 | **WhatsApp Progress Share** | Share site photos as a progress report via WhatsApp |
| G6 | **Weather Widget** | Local weather to help plan outdoor concreting days |
| G7 | **Voice Input (Kannada)** | Enter dimensions by speaking in Kannada |
| G8 | **Dark Mode** | Reduce glare for outdoor daylight use |
| G9 | **Wastage Factor Slider** | Configurable 5–15% wastage buffer added to BoM results |

---

## Tech Stack

| Component | Technology |
|-----------|------------|
| **Language** | Kotlin (primary) / Java |
| **Architecture** | MVVM + Repository Pattern |
| **Local Database** | Room (SQLite abstraction) |
| **Dependency Injection** | Hilt |
| **UI Framework** | Jetpack Compose / XML + Material 3 |
| **Navigation** | Jetpack Navigation Component (Bottom Tab) |
| **Camera** | CameraX API |
| **AI / LLM** | Google Gemini API (`gemini-1.5-flash`) |
| **Localisation** | `strings.xml` — `kn` (Kannada) locale |
| **Build Tool** | Gradle (Android Studio) |

---

## App Structure

```
Namma-Mistri/
├── app/
│   ├── src/main/
│   │   ├── java/
│   │   │   ├── ui/           # Jetpack Compose screens & ViewModels
│   │   │   ├── data/         # Room DB entities, DAOs, repositories
│   │   │   ├── domain/       # Use cases & formula logic
│   │   │   └── ai/           # Gemini API integration
│   │   └── res/
│   │       ├── values-kn/    # Kannada string resources
│   │       └── layout/       # XML layouts (if applicable)
│   └── build.gradle
├── README.md
└── build.gradle
```

---

## Functional Requirements

### FR-01 — Material Calculator
- Accept **Length × Width × Height** inputs in feet or metres
- Support wall thicknesses: **4.5 inch, 9 inch, 13.5 inch**
- Calculate number of **bricks**, **cement bags**, and **sand loads**
- Display summary card; allow **PDF export**
- Sub-calculators for floors (tiles/concrete) and columns

### FR-02 — Labour Diary
- Add workers with name, daily wage rate, and contact number
- Mark daily attendance: **Present / Absent / Half-Day**
- Record advance payments with date and amount
- Auto-calculate: `Total Earned – Total Advance = Balance Due`
- Per-worker ledger and weekly summary view

### FR-03 — Site Photo Gallery
- Capture directly from camera or import from gallery
- Auto-tag with **date, time, and site name**
- Grid view grouped by site and week
- Share via **WhatsApp / email**

### FR-04 — Material Rate Card
- Maintain list of materials with local price per unit
- Allow updates at any time
- Rates reflected in all BoM cost estimates

### FR-05 — GenAI Assistant (Gemini)
- Chat interface for construction Q&A
- Supports **voice input in Kannada**
- Example query: *"How much water-cement ratio for M20?"*
- AI suggestions surfaced on the calculator screen after results

### FR-06 — Multi-Site Management
- Create, rename, and archive project sites
- Each site has independent BoM logs, labour diary, and gallery
- Dashboard shows all active sites with last-updated timestamp

---

## Non-Functional Requirements

| Category | Requirement |
|----------|-------------|
| **Performance** | BoM result in < 1 second; cold-start < 3 seconds |
| **Usability** | All primary actions in ≤ 2 taps; buttons ≥ 48 dp |
| **Offline-First** | Core features work without internet |
| **Localisation** | Full Kannada UI — labels, toasts, error messages |
| **Reliability** | Room DB ensures no data loss on crash or restart |
| **Accessibility** | High-contrast mode; font size ≥ 16 sp for outdoor use |
| **Security** | All data stored locally; no PII sent to cloud without consent |
| **Scalability** | Supports up to 50 active sites and 200 workers per install |
| **Maintainability** | MVVM architecture; unit tests for all formula classes |
| **Battery** | No background services; camera optimised for outdoor light |

---

## Success Criteria

| ID | Criteria |
|----|----------|
| SC-01 | Material Calculator supports at least three wall thicknesses (4.5", 9", 13.5") |
| SC-02 | Labour Diary auto-computes `Balance Due = Total Earned – Total Advance` per worker |
| SC-03 | UI uses large buttons (≥ 48 dp) with icon + label, suitable for site use with dusty hands |
| SC-04 | Minimum two active sites managed simultaneously without data cross-contamination |
| SC-05 | At least one GenAI feature integrated (Gemini chat or AI material suggestion) |
| SC-06 | App functions fully offline for all core features (calculator + diary + gallery) |
| SC-07 | Kannada locale strings applied consistently across all screens |

---

## Impact Goals

- 🏗️ **Professionalising Construction** — Equipping rural builders with tools equivalent to large construction firms
- ♻️ **Waste Reduction** — Precision BoM estimation reduces material over-purchase by **15–25%**
- 💵 **Financial Discipline** — Digital wage tracking eliminates disputes and reduces unpaid advance losses
- 📱 **Digital Literacy** — Kannada-first, icon-driven UX lowers the barrier for first-time smartphone users
- 💼 **Self-Employment Boost** — A more professional Mistri can attract better clients and charge fair rates

---

## Getting Started

### Prerequisites
- Android Studio (latest stable)
- JDK 11+
- Google Gemini API key ([Get one here](https://aistudio.google.com/))

### Setup

```bash
# Clone the repository
git clone https://github.com/your-username/namma-mistri.git
cd namma-mistri
```

1. Open the project in **Android Studio**
2. Add your Gemini API key to `local.properties`:
   ```
   GEMINI_API_KEY=your_api_key_here
   ```
3. Sync Gradle and **Run** on a device or emulator (API 24+)

---

## Project Scope

### ✅ In Scope
- Bill of Materials calculator for walls, floors, and columns
- Daily wage diary with automatic balance-due computation
- Site photo gallery segmented by project
- User-editable local material price list
- Multi-site management (multiple active projects)
- Kannada-language UI with large touch-friendly buttons
- AI-powered material suggestion using Gemini API
- Offline-first architecture using Room DB

### ❌ Out of Scope
- Structural load calculations or architectural drawings
- GST invoicing or formal accounting
- Real-time material price feeds (prices are user-entered)
- iOS / cross-platform support (Android only)
- Cloud sync or multi-user collaboration

---

<div align="center">

**Namma-Mistri** — *Empowering Rural Builders with the Power of Technology* 🧱

</div>
