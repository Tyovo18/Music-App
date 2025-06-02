# 📱 MMI3 DWDI <br/>Développement Web et Dispositif Interactif

![logo-iut](docs/misc/logo-iut.jpg)

---
[![Kotlin](https://img.shields.io/badge/Kotlin-2.1.20-purple.svg)](https://kotlinlang.org)
[![AGP](https://img.shields.io/badge/AGP-8.9.2-blue?style=flat)](https://developer.android.com/studio/releases/gradle-plugin)
[![Gradle](https://img.shields.io/badge/Gradle-8.14-blue?style=flat)](https://gradle.org)
[![Android Studio](https://img.shields.io/badge/Android_Studio-Meerkat_|_2024.3.1-darkgreen?style=flat)](https://gradle.org)

L'objectif premier de ce projet est de prendre en main une [architecture](docs/CLEAN-ARCHITECTURE.md) modulaire, évolutive, maintenable et testable.
Bien que l'application puisse sembler simple en apparence, elle englobe des composants cruciaux qui posent les bases d'une application robuste et d'envergure.

Les principes de conception et les choix d'architecture mis en œuvre dans ce projet conviennent particulièrement aux équipes de plus grande taille et à des longs [cycles de vie applicatifs](https://fr.wikipedia.org/wiki/Application_lifecycle_management) (Application Lifecycle Management).
Cette application ne se contente pas de présenter des fonctionnalités : elle démontre comment un code bien structuré et soigné sert de socle stable à des projets de développement logiciel évolutifs et maintenables.

---

Le projet a aussi pour but de mettre en oeuvre les meilleures pratiques en termes de gestion du code source, de la collaboration et de la qualité dans son ensemble.  
Une connaissance minimum des concepts de **versionnage du code** et de **gestions de branches** via l'outil **git** est primordiale afin de maîtriser l'évolution d'un projet.

**Les documentations suivantes sont des fondements pour la gestion de la qualité de vos projets :**

## Documentations

### [Clean Architecture](docs/CLEAN-ARCHITECTURE.md)
![Conception](https://img.shields.io/badge/conception-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdtMjcwLTEyMC0xMC04OCAxMTQtMzE0cTE1IDE0IDMyLjUgMjMuNVQ0NDQtNDg0TDMzNC0xODJsLTY0IDYyWm00MjAgMC02NC02Mi0xMTAtMzAycTIwLTUgMzcuNS0xNC41VDU4Ni01MjJsMTE0IDMxNC0xMCA4OFpNNDgwLTUyMHEtNTAgMC04NS0zNXQtMzUtODVxMC0zOSAyMi41LTY5LjVUNDQwLTc1MnYtODhoODB2ODhxMzUgMTIgNTcuNSA0Mi41VDYwMC02NDBxMCA1MC0zNSA4NXQtODUgMzVabTAtODBxMTcgMCAyOC41LTExLjVUNTIwLTY0MHEwLTE3LTExLjUtMjguNVQ0ODAtNjgwcS0xNyAwLTI4LjUgMTEuNVQ0NDAtNjQwcTAgMTcgMTEuNSAyOC41VDQ4MC02MDBaJy8+PC9zdmc+&style=for-the-badge)
![Modularité](https://img.shields.io/badge/modularité-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNNjY2LTQ0MCA0NDAtNjY2bDIyNi0yMjYgMjI2IDIyNi0yMjYgMjI2Wm0tNTQ2LTgwdi0zMjBoMzIwdjMyMEgxMjBabTQwMCA0MDB2LTMyMGgzMjB2MzIwSDUyMFptLTQwMCAwdi0zMjBoMzIwdjMyMEgxMjBabTgwLTQ4MGgxNjB2LTE2MEgyMDB2MTYwWm00NjcgNDggMTEzLTExMy0xMTMtMTEzLTExMyAxMTMgMTEzIDExM1ptLTY3IDM1MmgxNjB2LTE2MEg2MDB2MTYwWm0tNDAwIDBoMTYwdi0xNjBIMjAwdjE2MFptMTYwLTQwMFptMTk0LTY1Wk0zNjAtMzYwWm0yNDAgMFonLz48L3N2Zz4=&style=for-the-badge)
![Microservices](https://img.shields.io/badge/microservices-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNMjQwLTQwcS01MCAwLTg1LTM1dC0zNS04NXEwLTUwIDM1LTg1dDg1LTM1cTE0IDAgMjYgM3QyMyA4bDU3LTcxcS0yOC0zMS0zOS03MHQtNS03OGwtODEtMjdxLTE3IDI1LTQzIDQwdC01OCAxNXEtNTAgMC04NS0zNVQwLTU4MHEwLTUwIDM1LTg1dDg1LTM1cTUwIDAgODUgMzV0MzUgODV2OGw4MSAyOHEyMC0zNiA1My41LTYxdDc1LjUtMzJ2LTg3cS0zOS0xMS02NC41LTQyLjVUMzYwLTg0MHEwLTUwIDM1LTg1dDg1LTM1cTUwIDAgODUgMzV0MzUgODVxMCA0Mi0yNiA3My41VDUxMC03MjR2ODdxNDIgNyA3NS41IDMydDUzLjUgNjFsODEtMjh2LThxMC01MCAzNS04NXQ4NS0zNXE1MCAwIDg1IDM1dDM1IDg1cTAgNTAtMzUgODV0LTg1IDM1cS0zMiAwLTU4LjUtMTVUNzM5LTUxNWwtODEgMjdxNiAzOS01IDc3LjVUNjE0LTM0MGw1NyA3MHExMS01IDIzLTcuNXQyNi0yLjVxNTAgMCA4NSAzNXQzNSA4NXEwIDUwLTM1IDg1dC04NSAzNXEtNTAgMC04NS0zNXQtMzUtODVxMC0yMCA2LjUtMzguNVQ2MjQtMjMybC01Ny03MXEtNDEgMjMtODcuNSAyM1QzOTItMzAzbC01NiA3MXExMSAxNSAxNy41IDMzLjVUMzYwLTE2MHEwIDUwLTM1IDg1dC04NSAzNVpNMTIwLTU0MHExNyAwIDI4LjUtMTEuNVQxNjAtNTgwcTAtMTctMTEuNS0yOC41VDEyMC02MjBxLTE3IDAtMjguNSAxMS41VDgwLTU4MHEwIDE3IDExLjUgMjguNVQxMjAtNTQwWm0xMjAgNDIwcTE3IDAgMjguNS0xMS41VDI4MC0xNjBxMC0xNy0xMS41LTI4LjVUMjQwLTIwMHEtMTcgMC0yOC41IDExLjVUMjAwLTE2MHEwIDE3IDExLjUgMjguNVQyNDAtMTIwWm0yNDAtNjgwcTE3IDAgMjguNS0xMS41VDUyMC04NDBxMC0xNy0xMS41LTI4LjVUNDgwLTg4MHEtMTcgMC0yOC41IDExLjVUNDQwLTg0MHEwIDE3IDExLjUgMjguNVQ0ODAtODAwWm0wIDQ0MHE0MiAwIDcxLTI5dDI5LTcxcTAtNDItMjktNzF0LTcxLTI5cS00MiAwLTcxIDI5dC0yOSA3MXEwIDQyIDI5IDcxdDcxIDI5Wm0yNDAgMjQwcTE3IDAgMjguNS0xMS41VDc2MC0xNjBxMC0xNy0xMS41LTI4LjVUNzIwLTIwMHEtMTcgMC0yOC41IDExLjVUNjgwLTE2MHEwIDE3IDExLjUgMjguNVQ3MjAtMTIwWm0xMjAtNDIwcTE3IDAgMjguNS0xMS41VDg4MC01ODBxMC0xNy0xMS41LTI4LjVUODQwLTYyMHEtMTcgMC0yOC41IDExLjVUODAwLTU4MHEwIDE3IDExLjUgMjguNVQ4NDAtNTQwWk00ODAtODQwWk0xMjAtNTgwWm0zNjAgMTIwWm0zNjAtMTIwWk0yNDAtMTYwWm00ODAgMFonLz48L3N2Zz4=&style=for-the-badge)

### [Introduction de Git](docs/GIT-INTRODUCTION.md)
![Git Merge](https://img.shields.io/badge/git_merge-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdtMjU2LTEyMC01Ni01NiAxOTMtMTk0cTIzLTIzIDM1LTUydDEyLTYxdi0yMDRsLTY0IDYzLTU2LTU2IDE2MC0xNjAgMTYwIDE2MC01NiA1Ni02NC02M3YyMDRxMCAzMiAxMiA2MXQzNSA1MmwxOTMgMTk0LTU2IDU2LTIyNC0yMjQtMjI0IDIyNFonLz48L3N2Zz4=&style=for-the-badge)
![Git Flow](https://img.shields.io/badge/git_flow-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNNjAwLTE2MHYtODBINDQwdi0yMDBoLTgwdjgwSDgwdi0yNDBoMjgwdjgwaDgwdi0yMDBoMTYwdi04MGgyODB2MjQwSDYwMHYtODBoLTgwdjMyMGg4MHYtODBoMjgwdjI0MEg2MDBabTgwLTgwaDEyMHYtODBINjgwdjgwWk0xNjAtNDQwaDEyMHYtODBIMTYwdjgwWm01MjAtMjAwaDEyMHYtODBINjgwdjgwWm0wIDQwMHYtODAgODBaTTI4MC00NDB2LTgwIDgwWm00MDAtMjAwdi04MCA4MFonLz48L3N2Zz4=&style=for-the-badge)
![Pull Request](https://img.shields.io/badge/pull_request-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNNjU3LTEyMSA1NDQtMjM0bDU2LTU2IDU3IDU3IDEyNy0xMjcgNTYgNTYtMTgzIDE4M1ptLTUzNyAxdi04MGgzNjB2ODBIMTIwWm0wLTE2MHYtODBoMzYwdjgwSDEyMFptMC0xNjB2LTgwaDcyMHY4MEgxMjBabTAtMTYwdi04MGg3MjB2ODBIMTIwWm0wLTE2MHYtODBoNzIwdjgwSDEyMFonLz48L3N2Zz4=&style=for-the-badge)

### [Commandes Git](docs/GIT-COMMANDES.md)
![Git Clone](https://img.shields.io/badge/git_clone-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNMzYwLTI0MHEtMzMgMC01Ni41LTIzLjVUMjgwLTMyMHYtNDgwcTAtMzMgMjMuNS01Ni41VDM2MC04ODBoMzYwcTMzIDAgNTYuNSAyMy41VDgwMC04MDB2NDgwcTAgMzMtMjMuNSA1Ni41VDcyMC0yNDBIMzYwWm0wLTgwaDM2MHYtNDgwSDM2MHY0ODBaTTIwMC04MHEtMzMgMC01Ni41LTIzLjVUMTIwLTE2MHYtNTYwaDgwdjU2MGg0NDB2ODBIMjAwWm0xNjAtMjQwdi00ODAgNDgwWicvPjwvc3ZnPg==&style=for-the-badge)
![Git Branch](https://img.shields.io/badge/git_branch-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNMjgwLTgwcS01MCAwLTg1LTM1dC0zNS04NXEwLTM5IDIyLjUtNzB0NTcuNS00M3YtMzM0cS0zNS0xMi01Ny41LTQzVDE2MC03NjBxMC01MCAzNS04NXQ4NS0zNXE1MCAwIDg1IDM1dDM1IDg1cTAgMzktMjIuNSA3MFQzMjAtNjQ3djdxMCA1MCAzNSA4NXQ4NSAzNWg4MHE4MyAwIDE0MS41IDU4LjVUNzIwLTMyMHY3cTM1IDEyIDU3LjUgNDN0MjIuNSA3MHEwIDUwLTM1IDg1dC04NSAzNXEtNTAgMC04NS0zNXQtMzUtODVxMC0zOSAyMi41LTcwdDU3LjUtNDN2LTdxMC01MC0zNS04NXQtODUtMzVoLTgwcS0zNCAwLTY0LjUtMTAuNVQzMjAtNDgwdjE2N3EzNSAxMiA1Ny41IDQzdDIyLjUgNzBxMCA1MC0zNSA4NXQtODUgMzVabTAtODBxMTcgMCAyOC41LTExLjVUMzIwLTIwMHEwLTE3LTExLjUtMjguNVQyODAtMjQwcS0xNyAwLTI4LjUgMTEuNVQyNDAtMjAwcTAgMTcgMTEuNSAyOC41VDI4MC0xNjBabTQwMCAwcTE3IDAgMjguNS0xMS41VDcyMC0yMDBxMC0xNy0xMS41LTI4LjVUNjgwLTI0MHEtMTcgMC0yOC41IDExLjVUNjQwLTIwMHEwIDE3IDExLjUgMjguNVQ2ODAtMTYwWk0yODAtNzIwcTE3IDAgMjguNS0xMS41VDMyMC03NjBxMC0xNy0xMS41LTI4LjVUMjgwLTgwMHEtMTcgMC0yOC41IDExLjVUMjQwLTc2MHEwIDE3IDExLjUgMjguNVQyODAtNzIwWicvPjwvc3ZnPg==&style=for-the-badge)
![Git Checkout](https://img.shields.io/badge/git_checkout-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNMjgwLTE2MCA4MC0zNjBsMjAwLTIwMCA1NiA1Ny0xMDMgMTAzaDI4N3Y4MEgyMzNsMTAzIDEwMy01NiA1N1ptNDAwLTI0MC01Ni01NyAxMDMtMTAzSDQ0MHYtODBoMjg3TDYyNC03NDNsNTYtNTcgMjAwIDIwMC0yMDAgMjAwWicvPjwvc3ZnPg==&style=for-the-badge)
![Git Status](https://img.shields.io/badge/git_status-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNNDQwLTI4MGg4MHYtMjQwaC04MHYyNDBabTQwLTMyMHExNyAwIDI4LjUtMTEuNVQ1MjAtNjQwcTAtMTctMTEuNS0yOC41VDQ4MC02ODBxLTE3IDAtMjguNSAxMS41VDQ0MC02NDBxMCAxNyAxMS41IDI4LjVUNDgwLTYwMFptMCA1MjBxLTgzIDAtMTU2LTMxLjVUMTk3LTE5N3EtNTQtNTQtODUuNS0xMjdUODAtNDgwcTAtODMgMzEuNS0xNTZUMTk3LTc2M3E1NC01NCAxMjctODUuNVQ0ODAtODgwcTgzIDAgMTU2IDMxLjVUNzYzLTc2M3E1NCA1NCA4NS41IDEyN1Q4ODAtNDgwcTAgODMtMzEuNSAxNTZUNzYzLTE5N3EtNTQgNTQtMTI3IDg1LjVUNDgwLTgwWm0wLTgwcTEzNCAwIDIyNy05M3Q5My0yMjdxMC0xMzQtOTMtMjI3dC0yMjctOTNxLTEzNCAwLTIyNyA5M3QtOTMgMjI3cTAgMTM0IDkzIDIyN3QyMjcgOTNabTAtMzIwWicvPjwvc3ZnPg==&style=for-the-badge)
![Git Commit](https://img.shields.io/badge/git_commit-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNNDQwLTI4MGg4MHYtMTYwaDE2MHYtODBINTIwdi0xNjBoLTgwdjE2MEgyODB2ODBoMTYwdjE2MFptNDAgMjAwcS04MyAwLTE1Ni0zMS41VDE5Ny0xOTdxLTU0LTU0LTg1LjUtMTI3VDgwLTQ4MHEwLTgzIDMxLjUtMTU2VDE5Ny03NjNxNTQtNTQgMTI3LTg1LjVUNDgwLTg4MHE4MyAwIDE1NiAzMS41VDc2My03NjNxNTQgNTQgODUuNSAxMjdUODgwLTQ4MHEwIDgzLTMxLjUgMTU2VDc2My0xOTdxLTU0IDU0LTEyNyA4NS41VDQ4MC04MFptMC04MHExMzQgMCAyMjctOTN0OTMtMjI3cTAtMTM0LTkzLTIyN3QtMjI3LTkzcS0xMzQgMC0yMjcgOTN0LTkzIDIyN3EwIDEzNCA5MyAyMjd0MjI3IDkzWm0wLTMyMFonLz48L3N2Zz4=&style=for-the-badge)
![Git Push](https://img.shields.io/badge/git_push-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNNDQwLTE2MHYtMzI2TDMzNi0zODJsLTU2LTU4IDIwMC0yMDAgMjAwIDIwMC01NiA1OC0xMDQtMTA0djMyNmgtODBaTTE2MC02MDB2LTEyMHEwLTMzIDIzLjUtNTYuNVQyNDAtODAwaDQ4MHEzMyAwIDU2LjUgMjMuNVQ4MDAtNzIwdjEyMGgtODB2LTEyMEgyNDB2MTIwaC04MFonLz48L3N2Zz4=&style=for-the-badge)
![Git Pull](https://img.shields.io/badge/git_pull-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNNDgwLTMyMCAyODAtNTIwbDU2LTU4IDEwNCAxMDR2LTMyNmg4MHYzMjZsMTA0LTEwNCA1NiA1OC0yMDAgMjAwWk0yNDAtMTYwcS0zMyAwLTU2LjUtMjMuNVQxNjAtMjQwdi0xMjBoODB2MTIwaDQ4MHYtMTIwaDgwdjEyMHEwIDMzLTIzLjUgNTYuNVQ3MjAtMTYwSDI0MFonLz48L3N2Zz4=&style=for-the-badge)
![Git Merge](https://img.shields.io/badge/git_merge-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdtMjU2LTEyMC01Ni01NiAxOTMtMTk0cTIzLTIzIDM1LTUydDEyLTYxdi0yMDRsLTY0IDYzLTU2LTU2IDE2MC0xNjAgMTYwIDE2MC01NiA1Ni02NC02M3YyMDRxMCAzMiAxMiA2MXQzNSA1MmwxOTMgMTk0LTU2IDU2LTIyNC0yMjQtMjI0IDIyNFonLz48L3N2Zz4=&style=for-the-badge)

### [Tests Unitaires](docs/TESTS-UNITAIRES.md)
![Unit Tests](https://img.shields.io/badge/unit_tests-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNMjIyLTIwMCA4MC0zNDJsNTYtNTYgODUgODUgMTcwLTE3MCA1NiA1Ny0yMjUgMjI2Wm0wLTMyMEw4MC02NjJsNTYtNTYgODUgODUgMTcwLTE3MCA1NiA1Ny0yMjUgMjI2Wm0yOTggMjQwdi04MGgzNjB2ODBINTIwWm0wLTMyMHYtODBoMzYwdjgwSDUyMFonLz48L3N2Zz4=&style=for-the-badge)
![Test Doubles](https://img.shields.io/badge/test_doubles-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdNMzYwLTI0MHEtMzMgMC01Ni41LTIzLjVUMjgwLTMyMHYtNDgwcTAtMzMgMjMuNS01Ni41VDM2MC04ODBoMzYwcTMzIDAgNTYuNSAyMy41VDgwMC04MDB2NDgwcTAgMzMtMjMuNSA1Ni41VDcyMC0yNDBIMzYwWm0wLTgwaDM2MHYtNDgwSDM2MHY0ODBaTTIwMC04MHEtMzMgMC01Ni41LTIzLjVUMTIwLTE2MHYtNTYwaDgwdjU2MGg0NDB2ODBIMjAwWm0xNjAtMjQwdi00ODAgNDgwWicvPjwvc3ZnPg==&style=for-the-badge)

### [CI/CD](docs/CI-CD.md)
![Automation](https://img.shields.io/badge/automation-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdtMjM0LTQ4MC0xMi02MHEtMTItNS0yMi41LTEwLjVUMTc4LTU2NGwtNTggMTgtNDAtNjggNDYtNDBxLTItMTMtMi0yNnQyLTI2bC00Ni00MCA0MC02OCA1OCAxOHExMS04IDIxLjUtMTMuNVQyMjItODIwbDEyLTYwaDgwbDEyIDYwcTEyIDUgMjIuNSAxMC41VDM3MC03OTZsNTgtMTggNDAgNjgtNDYgNDBxMiAxMyAyIDI2dC0yIDI2bDQ2IDQwLTQwIDY4LTU4LTE4cS0xMSA4LTIxLjUgMTMuNVQzMjYtNTQwbC0xMiA2MGgtODBabTQwLTEyMHEzMyAwIDU2LjUtMjMuNVQzNTQtNjgwcTAtMzMtMjMuNS01Ni41VDI3NC03NjBxLTMzIDAtNTYuNSAyMy41VDE5NC02ODBxMCAzMyAyMy41IDU2LjVUMjc0LTYwMFpNNTkyLTQwbC0xOC04NHEtMTctNi0zMS41LTE0LjVUNTE0LTE1OGwtODAgMjYtNTYtOTYgNjQtNTZxLTItMTgtMi0zNnQyLTM2bC02NC01NiA1Ni05NiA4MCAyNnExNC0xMSAyOC41LTE5LjVUNTc0LTUxNmwxOC04NGgxMTJsMTggODRxMTcgNiAzMS41IDE0LjVUNzgyLTQ4Mmw4MC0yNiA1NiA5Ni02NCA1NnEyIDE4IDIgMzZ0LTIgMzZsNjQgNTYtNTYgOTYtODAtMjZxLTE0IDExLTI4LjUgMTkuNVQ3MjItMTI0bC0xOCA4NEg1OTJabTU2LTE2MHE1MCAwIDg1LTM1dDM1LTg1cTAtNTAtMzUtODV0LTg1LTM1cS01MCAwLTg1IDM1dC0zNSA4NXEwIDUwIDM1IDg1dDg1IDM1WicvPjwvc3ZnPg==&style=for-the-badge)
![Quality](https://img.shields.io/badge/quality-gray?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0naHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmcnIGhlaWdodD0nMjRweCcgdmlld0JveD0nMCAtOTYwIDk2MCA5NjAnIHdpZHRoPScyNHB4JyBmaWxsPScjZTNlM2UzJz48cGF0aCBkPSdtMzQ0LTYwLTc2LTEyOC0xNDQtMzIgMTQtMTQ4LTk4LTExMiA5OC0xMTItMTQtMTQ4IDE0NC0zMiA3Ni0xMjggMTM2IDU4IDEzNi01OCA3NiAxMjggMTQ0IDMyLTE0IDE0OCA5OCAxMTItOTggMTEyIDE0IDE0OC0xNDQgMzItNzYgMTI4LTEzNi01OC0xMzYgNThabTM0LTEwMiAxMDItNDQgMTA0IDQ0IDU2LTk2IDExMC0yNi0xMC0xMTIgNzQtODQtNzQtODYgMTAtMTEyLTExMC0yNC01OC05Ni0xMDIgNDQtMTA0LTQ0LTU2IDk2LTExMCAyNCAxMCAxMTItNzQgODYgNzQgODQtMTAgMTE0IDExMCAyNCA1OCA5NlptMTAyLTMxOFptLTQyIDE0MiAyMjYtMjI2LTU2LTU4LTE3MCAxNzAtODYtODQtNTYgNTYgMTQyIDE0MlonLz48L3N2Zz4=&style=for-the-badge)

---

## Travaux Pratiques

### Ajouter la fonctionnalité d'ajout d'un album en favori

1. Modifier la couche **Domain**
   - Ajouter une propriété dans le **modèle domain Album** qui permet d'identifier si l'album est en favori.
   - Ajouter les méthodes dans **l'interface du repositoy Album** qui permet d'ajouter un album en favori.
2. Modifier la couche **Datasource**
   - Ajouter une propriété dans le **modèle datasource Album** de la base de donnée qui permet d'identifier si l'album est en favori.
   - Ajouter les méthodes dans **l'interface Dao Album** qui permet de modifier l'information favori d'un Album dans la base de données.
3. Modifier la couche **Data**
   - Implémenter la méthode dans **l'implémentation du repository** que vous avez ajouté dans l'interface de la couche Domain.  
     Elle doit permettre d'ajouter un favori dans la base de donnée grâce à l'objet datasource de la base de données.
4. Modifier la couche **Feature**  
   Ajouter **le usecase responsable** de l'ajout/suppression du favori.  
   Ce usecase doit appeler l'interface du repository que vous avez créé dans la couche Domain.

---
## Prérequis pour le projet

### [Android Studio](https://developer.android.com/studio)
#### Installation sous Ubuntu / Debian

Android studio n'est pas disponible dans le gestionnaire de paquet APT. Il existes des méthodes d'installation alternatives : [voir la documentation](https://wiki.debian.org/AndroidStudio).

Avec le gestionnaire de paquets Snap :

`sudo apt install snapd`  
`sudo snap install --classic android-studio`

La version minimum nécessaire est `Meerkat | 2024.3.1`

---
### Configuration du SDK

Installer les composants suivants :
- Android SDK Platform 36 (Android 16.0) et l'image correspondante pour l'émulateur
- SDK Build Tools 36

| Paramètres → SDK Manager                                                | SDK Platforms                                                           | SDK Tools                                                               |
|-------------------------------------------------------------------------|-------------------------------------------------------------------------|-------------------------------------------------------------------------|
| ![android-studio-config-01.png](docs/misc/android-studio-config-01.png) | ![android-studio-config-02.png](docs/misc/android-studio-config-02.png) | ![android-studio-config-03.png](docs/misc/android-studio-config-03.png) |

---
### Émulateur

Ajouter un émulateur avec l'image Android API 36 (Android 16.0) :

| Device Manager                                                          | Virtual Device                                                          |
|-------------------------------------------------------------------------|-------------------------------------------------------------------------|
| ![android-studio-config-04.png](docs/misc/android-studio-config-04.png) | ![android-studio-config-05.png](docs/misc/android-studio-config-05.png) |
