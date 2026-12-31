<a id="readme-top"></a>

<!-- PROJECT HEADER -->
<div align="center">
  <img src="preview/banner.png" alt="Ecosystem Simulation" width="600">

  <h3 align="center">Ecosystem Simulation</h3>

  <p align="center">
    Lions, zebras and vegetation in a world with evolution, autonomous agents and live charts
    <br />
    <a href="#about-the-project"><strong>Explore the Documentation »</strong></a>
    <br />
    <br />
    <a href="https://github.com/belarminooO/ecosystem-simulation/issues">Report Bug</a>
    ·
    <a href="https://github.com/belarminooO/ecosystem-simulation/issues">Request Feature</a>
  </p>
</div>

<!-- TABLE OF CONTENTS -->
<details>
  <summary>Table of Contents</summary>
  <ol>
    <li>
      <a href="#about-the-project">About The Project</a>
      <ul>
        <li><a href="#built-with">Built With</a></li>
        <li><a href="#features--key-highlights">Features & Key Highlights</a></li>
      </ul>
    </li>
    <li><a href="#architecture">Architecture</a></li>
    <li><a href="#lessons-learned">Lessons Learned</a></li>
    <li>
      <a href="#getting-started">Getting Started</a>
      <ul>
        <li><a href="#prerequisites">Prerequisites</a></li>
        <li><a href="#installation--running-locally">Installation & Running Locally</a></li>
      </ul>
    </li>
    <li><a href="#usage">Usage</a></li>
    <li><a href="#contact">Contact</a></li>
    <li><a href="#acknowledgments">Acknowledgments</a></li>
  </ol>
</details>

---

<!-- ABOUT THE PROJECT -->
## About The Project

<div align="center">
  <a href="preview/demo.mp4"><img src="preview/demo.gif" alt="Ecosystem demo" width="800"></a>
  <br>
  <a href="preview/demo.mp4">Click here to watch/download the video demo »</a>
</div>

This repository contains **Ecosystem Simulation**, an academic project developed from scratch in **2024/25** for the *Modelling and Simulation of Natural Systems (Modelação e Simulação de Sistemas Naturais)* course at **[ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)**, in collaboration with **Tiago Chinita**.

The primary goal of this project is to combine cellular automata, autonomous agents and population dynamics in one interactive simulation.

> [!NOTE]
> The interface and the report are in Portuguese. The project was revised after the course to correct the movement across the world edges and add tests.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Built With

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Processing](https://img.shields.io/badge/Processing-006699?style=for-the-badge&logo=processingfoundation&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1?style=for-the-badge)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

### Features & Key Highlights

**Living Terrain:** a cellular automaton creates obstacles, fertile land and food, which grows again after being eaten.

**Autonomous Animals:** zebras wander, avoid obstacles and flee. Lions choose and chase the closest prey.

**Energy and Evolution:** moving costs energy and eating restores it. Animals with enough energy reproduce, and their offspring inherit a slightly mutated maximum speed.

**Live Charts:** the total, predator and prey populations are plotted during the simulation.

**Configurable Start:** choose the initial number of animals.

<div align="center">
  <img src="preview/start-screen.png" alt="Start screen" width="480">
  <br>
  <em>Start screen</em>
</div>

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ARCHITECTURE -->
## Architecture

```mermaid
flowchart TD
    C[Start screen] --> P[Processing loop]
    P --> T[Terrain: cellular automaton]
    P --> N[Population]
    N --> Z[Prey: wander, avoid, flee]
    N --> L[Predator: wander, pursue]
    Z -- eats --> T
    L -- hunts --> Z
    N --> D[DNA: inheritance and mutation]
    N --> G[Time charts]
```

<details>
  <summary>Full class diagram from the original submission</summary>
  <br>
  <img src="preview/uml.png" alt="UML class diagram" width="800">
</details>

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- LESSONS LEARNED -->
## Lessons Learned

* **Toroidal distance:** in a world without edges, the shortest path may cross the border. Ignoring this kept most animals near the edges.
* **Shared vectors:** changing a vector in place can silently change another agent.
* **Balance is fragile:** small energy changes decide whether the predators survive.

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- GETTING STARTED -->
## Getting Started

### Prerequisites

* JDK 17 or later. The Processing library is included.

### Installation & Running Locally

1. Clone the repository
   ```bash
   git clone https://github.com/belarminooO/ecosystem-simulation.git
   cd ecosystem-simulation
   ```
2. Start the simulation
   ```bash
   cd FINAL_PREPARACAO/PRJ_FINAL_MSSN/PRJ
   ./run.sh
   ```
3. Run the tests
   ```bash
   ./run.sh test
   ```

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- USAGE -->
## Usage

Choose the initial populations and press **Iniciar Simulação**.

| Key | Action |
| --- | --- |
| `A` / `S` | Add a prey / predator |
| `+` / `-` | Change the maximum speed of the prey |
| `M` / `L` | Increase / decrease the maximum speed of the predators |
| Click | Restart the charts |

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- CONTACT -->
## Contact

Belarmino Sacate - [LinkedIn Profile](https://www.linkedin.com/in/belarmino-sacate-1b830037b/) - [GitHub Profile](https://github.com/belarminooO)

Project Link: [https://github.com/belarminooO/ecosystem-simulation](https://github.com/belarminooO/ecosystem-simulation)

<p align="right">(<a href="#readme-top">back to top</a>)</p>

---

<!-- ACKNOWLEDGMENTS -->
## Acknowledgments

* [ISEL (Instituto Superior de Engenharia de Lisboa)](https://www.isel.pt/)
* Professor Arnaldo Abrantes
* [Processing](https://processing.org/)
* [The Nature of Code](https://natureofcode.com/)

<p align="right">(<a href="#readme-top">back to top</a>)</p>
