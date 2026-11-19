# CHESS-CAFT

Extension of [Eclipse CHESS](https://gitlab.eclipse.org/eclipse/chess/chess) for safety and security co-assurance with Component Attack Fault Trees (CAFTs).

The extension adds the CAFT concepts to the CHESS UML profile (CHESSML), so that hazards, failures, attacks, security assets and assurance levels can be modelled together on the CHESS component model. It follows Section 4 and Table 1 of the paper *Extending PolarSys CHESS to Support Safety and Security Co-assurance*.

Status: the profile extension is implemented and tested in a CHESS runtime, and the full CHESS build with Maven/Tycho passes. Tree generation, visualization, minimal cut sets and ODE export are planned as separate plugins.

## Repository layout

| Path | Content |
| --- | --- |
| `plugins/org.polarsys.chess.chessmlprofile` | CHESSML profile (`.emf`, `.ecore`, `.genmodel`, `CHESS.profile.uml`) and generated code, with the CAFT extension. |
| `plugins/org.polarsys.chess.contracts.profile` | Contracts profile, with `ComponentInstance.prefRV`. |
| `plugins/org.polarsys.chess.core` | CHESS core, with the new view registered. |
| `upstream/` | Local clone of CHESS (`devel` branch), used as the base and for the build. Not versioned here. |

The three plugins are modified copies of the CHESS originals. Each plugin was first committed unmodified, so `git log` and `git diff` from that commit show every change made for CAFT.

## What changed in CHESS

### New `CAFT` package in the CHESS profile

`CAFT` is a plain UML package that groups four subprofiles:

| Subprofile | Main elements |
| --- | --- |
| `Levels` | `AssuranceLevel` (abstract), `ASIL`, `CAL` |
| `Tree` | `Event`, `DependabilityThreat`, `Cause`, `Gate` (with `k`), `ProbDistribution`, common cause events (`isCCE`, `ccEvents`) |
| `Security` | `CybersecurityEvent`, `Weakness`, `DamageScenario`, `Asset` and the TARA enumerations (STRIDE category, cybersecurity property, impact and feasibility ratings) |
| `Components` | `CAFTComponent` (specializes `ComponentImplementation`), `CAFTPort` (specializes MARTE `FlowPort` and `Tree::Event`), `Item` |

### Changes to existing CHESS stereotypes

- `Core::CHESSViews`: new `CAFTRealizationView` (hazard, exposed instances and exposed events), created and registered with the other views in `org.polarsys.chess.core`.
- `Dependability::DependableComponent`:
  - `FailureMode`: risk parameters and `safetyAssuranceLevel` (ASIL);
  - `ErrorModelBehavior`: `caftModels`.
- `Dependability::ThreatsPropagation`:
  - `ErrorState`, `Failure`, `InternalFault` and `Attack` become `Tree::DependabilityThreat`, so they can be events of a CAFT;
  - `Failure` gets reliability attributes and probability distributions;
  - `Attack` and `Vulnerability` get CAPEC, CVE, CWE and TARA attributes;
  - `AttackScenario` becomes a stereotype extending `Interaction` (it was a plain class, so it could not be applied);
  - the subprofile is registered as a generated package, like the other static subprofiles.
- `contracts.profile`: `ComponentInstance.prefRV` references the preferred `CAFTRealizationView`.

## Development environment

- Eclipse Modeling Tools 2021-03 with JDK 11.
- Target platform: `upstream/org.polarsys.chess.parent/releng/org.polarsys.chess.target.2021-03/org.polarsys.chess.target.2021-03.target` (*Set as Active Target Platform*).
- Import the CHESS plugins from `upstream/`, close the CHESS copies of the three plugins above, and import the ones from `plugins/`.
- The CHESS projects `org.polarsys.chess.cdo` and `org.polarsys.chess.discovery` can stay closed.
- Papyrus is used from the runtime Eclipse to inspect profiles and models.

## Changing the profile

The profile is defined twice: `chessmlprofile.emf`/`.ecore` (static definition and Java code) and `CHESS.profile.uml` (the UML profile applied to models). Both must stay consistent, with the same names and types.

1. Edit `model/chessmlprofile.emf`. New elements go at the end of their package.
2. Right-click the `.emf` and choose *Generate Ecore Model*.
3. Open `CHESS.genmodel` and save it. Do not use *Reload*.
4. In the genmodel, run *Generate Model Code* only on the packages that changed. Generating from the root regenerates `Core` and breaks `CorePackage` (`GA_RESOURCES_PLATFORM_OPERATION_COUNT`). If `CorePackage.java` or `CorePackageImpl.java` change without reason, restore them with `git restore`.
5. Classes that specialize MARTE stereotypes generate `<MARTE class>_OPERATION_COUNT + n`, which does not compile against the MARTE in the target. Replace the sum by `n` and mark the constant `@generated NOT`.
6. Update `CHESS.profile.uml` with the same elements. Do not use *Define* on the profile.

### Rules learned for new subprofiles

- A package that only groups subprofiles must be a `uml:Package`, not a `uml:Profile`. The CHESS project wizard applies every nested profile, and a profile with no Ecore definition stops the wizard.
- Each new subprofile needs the `URI` attribute equal to its Ecore `nsURI`, so UML2 finds the static definition.
- Each new subprofile must be registered in `plugin.xml` under `org.eclipse.uml2.uml.generated_package`. Without it, models get a dynamic definition and Papyrus may ask to repair stereotypes.
- Properties typed by data types must use concrete types (`ASIL`, `CAL`). Papyrus cannot create values of an abstract type.
- Generating one package can legitimately change other `*PackageImpl` classes, because package initialization is shared.
- After a new subprofile is added, test with a new CHESS project. Models created before the change keep the old profile application.

## Build with Maven/Tycho

The plugins depend on most of CHESS, so the build runs on the whole CHESS tree, with these plugins in place of the originals. A separate working copy keeps `upstream/` untouched:

```bash
git -C upstream worktree add --detach ../chess-build HEAD
# copy each plugin from plugins/ over the plugin with the same name in ../chess-build
# (without target/ and bin/)
cd ../chess-build/org.polarsys.chess.parent
mvn clean install -P Eclipse-2021-03-Java11-devel -fae -DskipTests
```

The build profiles are defined in `releng/org.polarsys.chess.configuration/pom.xml` and inherited by all modules. A successful build also produces the update site zip in `releng/org.polarsys.chess.repository.2021-03/target/`.

## License

Eclipse CHESS is distributed under the Eclipse Public License 2.0 (EPL-2.0). The modified plugins in this repository keep that license and their original headers.

Eclipse CHESS resources: [repository](https://gitlab.eclipse.org/eclipse/chess/chess), [wiki](https://gitlab.eclipse.org/eclipse/chess/chess/-/wikis/home), [contributor guide](https://gitlab.eclipse.org/eclipse/chess/chess/-/blob/devel/CONTRIBUTING.md).
