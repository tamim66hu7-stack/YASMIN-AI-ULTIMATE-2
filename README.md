# YASMIN AI ULTIMATE

A JARVIS-style, Bengali-first AI companion for Android.

**Current status:** Phase 0 (build pipeline and minimal app).

---

## How this project gets built

You never build the app on your phone. The workflow is:

1. You get the project files onto your phone (Part 1).
2. You push them to GitHub from Termux (Part 3).
3. GitHub's cloud computer builds the APK (Part 4).
4. You download the APK and install it (Part 5).

Termux is only your editor and Git tool. Building Android apps needs a lot of memory and an Android SDK, which a phone can't handle reliably.

---

## Part 1: Install Termux and get the project onto your phone

### 1.1 Install Termux

Install Termux from **F-Droid**, not the Play Store. The Play Store version is old and no longer updated.

1. Open the browser on your phone and go to https://f-droid.org.
2. Download and install the F-Droid app.
3. Open F-Droid, search for **Termux**, and install it.

### 1.2 Set up Termux (first time only)

Open Termux and type these commands one at a time. Press Enter after each one.

```bash
pkg update -y && pkg upgrade -y
```

If Termux asks a question such as "Do you want to continue? [Y/n]", type `y` and press Enter.

```bash
termux-setup-storage
```

A popup appears. Tap **Allow**. This lets Termux read your Downloads folder.

```bash
pkg install -y git openssh openjdk-17 unzip zip gh
```

- `git` saves and uploads your code.
- `unzip` opens the project zip.
- `openjdk-17` includes `keytool`, which is needed only for release signing (Part 8).
- `gh` is the GitHub command-line tool. If `gh` says "not found" or "unable to locate", run the same command without `gh`, then use the SSH option in Part 2.

Set your name and email for Git. Use the same email as your GitHub account:

```bash
git config --global user.name "Your Name"
git config --global user.email "you@example.com"
git config --global init.defaultBranch main
```

### 1.3 Download the project zip to your phone

1. In this chat, tap the file card for **yasmin-phase0.zip** and download it.
2. Open your phone's **Files** app and confirm the file is in **Downloads**.

### 1.4 Unzip the project in Termux

```bash
cp ~/storage/downloads/yasmin-phase0.zip ~/
unzip ~/yasmin-phase0.zip -d ~/
cd ~/YasminAIUltimate
ls -la
```

You should see folders named `app`, `gradle`, and `.github`, plus files such as `settings.gradle.kts` and `README.md`. The `.github` folder starts with a dot, so `ls -la` is needed to see it.

If `cp` says "No such file or directory", the download didn't land in Downloads. Find the zip in the Files app and move it to Downloads, then run the `cp` command again.

---

## Part 2: Connect Termux to GitHub

### Option A: GitHub CLI (easiest)

```bash
gh auth login
```

Answer the prompts this way:

1. `What account do you want to log into?` → **GitHub.com**
2. `What is your preferred protocol for Git operations?` → **HTTPS**
3. `Authenticate Git with your GitHub credentials?` → **Y**
4. `How would you like to authenticate?` → **Login with a web browser**

Termux shows a one-time code and a web address. Open the address in your phone browser, paste the code, and approve. Return to Termux when it says you're logged in.

### Option B: SSH key (if `gh` isn't available)

```bash
ssh-keygen -t ed25519 -C "you@example.com"
```

Press Enter three times to accept the defaults. Then show the public key:

```bash
cat ~/.ssh/id_ed25519.pub
```

Long-press the text to copy it. In your phone browser, go to github.com, then **Settings → SSH and GPG keys → New SSH key**, paste it, and save.

---

## Part 3: Create the repository and push the code

Make sure you are still inside the project folder:

```bash
cd ~/YasminAIUltimate
```

Create the Git history:

```bash
git init
git add .
git commit -m "Phase 0: build pipeline and minimal app"
```

Create the GitHub repository and upload it (Option A, using `gh`):

```bash
gh repo create YasminAIUltimate --private --source=. --remote=origin --push
```

Or, if you used Option B (SSH), create an empty **private** repository named `YasminAIUltimate` on github.com first, then run:

```bash
git remote add origin git@github.com:YOUR_USERNAME/YasminAIUltimate.git
git branch -M main
git push -u origin main
```

Replace `YOUR_USERNAME` with your GitHub username.

Keep the repository **private**. It will hold your app code and, later, configuration you don't want public.

To check it worked, open `https://github.com/YOUR_USERNAME/YasminAIUltimate` in your browser. You should see your files.

---

## Part 4: Watch the build run

1. Open your repository on github.com.
2. Tap the **Actions** tab.
3. Tap **Android CI** in the left list, then the newest run.
4. Wait for the green check mark. The first run takes about 5 to 10 minutes because GitHub downloads Gradle and the Android SDK.

If you see a red X, tap the failed step, scroll to the first red error line, and send it to me. Don't change files until we've looked at it together.

---

## Part 5: Download and install the APK

### 5.1 Download

1. On the finished run's page, scroll to **Artifacts**.
2. Tap **yasmin-apk**. It downloads as a zip file.
3. Open the zip in your Files app and extract it. Inside is an `.apk` file, usually `app-debug.apk`.

### 5.2 Allow installs from your file app

On OPPO / ColorOS, Android blocks installing apps from outside the Play Store until you allow it:

1. Open the **Files** app (or Chrome, whichever you used to download).
2. Try to open the APK. A message will say installs from this source are blocked.
3. Tap **Settings** in that message, then turn on **Allow from this source**.
4. Go back and tap the APK again.

Path if the message doesn't show: **Settings → Apps → Special app access → Install unknown apps**, then enable it for Files or Chrome.

### 5.3 Install

1. Tap **Install**.
2. If Play Protect warns about an unknown developer, tap **Install anyway**. This is expected for a personal app you built yourself.
3. Tap **Open** or find **YASMIN AI ULTIMATE** in your app drawer.

You should see a purple and pink screen with the Bengali greeting **নমস্কার, আমি ইয়াসমিন।**

---

## Part 6: Gradle wrapper (optional, recommended before Phase 1)

The Gradle wrapper is a small set of files (`gradlew`, `gradlew.bat`, and `gradle/wrapper/gradle-wrapper.jar`) that lets anyone run the same Gradle version with one command. Phase 0 builds without it, because the workflow installs Gradle 9.1.0 directly. Add it when you're ready for local command-line builds.

The wrapper jar is a binary file. It can't be written in a text file, so generate it once in **GitHub Codespaces**, which is a Linux computer in your browser:

1. On your repository page, tap the green **Code** button, then the **Codespaces** tab, then **Create codespace on main**.
2. Wait for the editor to load. Open the terminal with **Terminal → New Terminal** (or the `` ` `` key).
3. Copy and paste these lines one at a time:

```bash
curl -LO https://services.gradle.org/distributions/gradle-9.1.0-bin.zip
unzip -q gradle-9.1.0-bin.zip
./gradle-9.1.0/bin/gradle wrapper --gradle-version 9.1.0
ls gradlew gradle/wrapper/
```

You should see `gradlew`, `gradlew.bat`, `gradle-wrapper.jar`, and `gradle-wrapper.properties`.

4. Commit and push from the terminal:

```bash
git add gradlew gradlew.bat gradle/wrapper/
git commit -m "Add Gradle wrapper 9.1.0"
git push
```

5. Stop the Codespace when finished: open the Codespaces menu and choose **Stop**, so you don't use up your free monthly allowance.

After this, you can run builds with `./gradlew :app:assembleDebug` inside a Codespace. The CI workflow keeps working unchanged.

---

## Part 7: Updating the project later

When a new phase is ready, the process is the same: you get new or changed files, copy them into `~/YasminAIUltimate` (or unzip a new zip over it), then run:

```bash
cd ~/YasminAIUltimate
git add .
git commit -m "Phase N: short description"
git push
```

Then check the Actions tab again (Part 4).

---

## Part 8: Release signing (optional)

Debug APKs install without this part. Do this once if you want a signed release APK.

### 8.1 Create the keystore in Termux

Store the keystore **outside** the project folder:

```bash
cd ~
keytool -genkeypair -v -keystore ~/yasmin-release.jks \
  -alias yasmin -keyalg RSA -keysize 2048 -validity 10000
```

`keytool` asks you to type a keystore password, then a key password, then some personal details (any answers are fine). Write the passwords down somewhere safe.

**Important:** If you lose this file or its passwords, you can never publish an update that installs over the existing app. Back up `yasmin-release.jks` (for example, copy it to your Downloads folder and to a cloud drive).

### 8.2 Turn the keystore into one line of text

```bash
base64 -w 0 ~/yasmin-release.jks > ~/yasmin-release.b64
cat ~/yasmin-release.b64
```

Long-press the printed text and copy all of it.

### 8.3 Add the secrets to GitHub

On github.com, open your repository: **Settings → Secrets and variables → Actions → New repository secret**. Create these four secrets:

| Name | Value |
|---|---|
| `KEYSTORE_BASE64` | the long text you copied in 8.2 |
| `KEYSTORE_PASSWORD` | the keystore password you chose |
| `KEY_ALIAS` | `yasmin` |
| `KEY_PASSWORD` | the key password you chose |

Then delete the temporary `.b64` file so the secret text isn't left on your phone:

```bash
rm ~/yasmin-release.b64
```

Never commit `.jks` files or passwords to the repository. The `.gitignore` blocks `.jks` and `.b64` files, but it can't protect passwords you paste into other files.

### 8.4 Get a signed release APK

Go to **Actions → Android CI → Run workflow → Run workflow**. The new run also produces `app-release.apk`.

---

## Troubleshooting

| Problem | What to do |
|---|---|
| `cp: cannot stat ... yasmin-phase0.zip` | The download isn't in Downloads. Move it there in the Files app, then retry. |
| `unzip: command not found` | Run `pkg install -y unzip`. |
| `gh: command not found` | Use Option B (SSH) in Part 2. |
| `ls -la` doesn't show `.github` | Make sure you ran `ls -la`, not `ls`. |
| `git push` asks for a password | Use `gh auth login` (Part 2, Option A) instead. GitHub doesn't accept account passwords. |
| Actions run is red | Open the failed step, copy the first red error line, and send it to me. |
| "App not installed" on your phone | Uninstall any older copy of YASMIN first, then install the new APK. |
| "Install blocked" | Follow Part 5.2 to allow installs from your file app. |

---

## Project layout (Phase 0)

```
YasminAIUltimate/
├── .github/workflows/android-build.yml   CI: builds the APK on GitHub
├── app/
│   ├── build.gradle.kts                  Android module configuration
│   ├── proguard-rules.pro                Shrinking rules (empty in Phase 0)
│   └── src/main/
│       ├── AndroidManifest.xml           App declaration (no permissions yet)
│       ├── java/com/yasmin/ultimate/
│       │   ├── YasminApp.kt
│       │   ├── MainActivity.kt
│       │   └── ui/
│       │       ├── Phase0Screen.kt
│       │       └── theme/{Color.kt, Theme.kt}
│       └── res/
│           ├── drawable/ic_launcher_foreground.xml
│           ├── mipmap-anydpi-v26/{ic_launcher.xml, ic_launcher_round.xml}
│           └── values/{strings.xml, colors.xml, themes.xml}
├── gradle/
│   ├── libs.versions.toml                All dependency versions in one place
│   └── wrapper/gradle-wrapper.properties
├── build.gradle.kts                      Root build file
├── settings.gradle.kts                   Project name and repositories
├── gradle.properties                     Build settings
├── .gitignore
└── README.md
```

---

## Security notes

- No API keys are in the code or the APK. Phase 2 adds the Gemini and Claude keys. The planned approach is a small backend proxy, so the keys never reach your phone.
- Phase 0 requests no permissions. Each later phase requests only what it needs.
- Release signing uses environment variables and GitHub Secrets, not files in the repository.
