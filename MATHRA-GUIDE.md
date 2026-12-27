# Mathra Music: APK එක හදා ගන්න හැටි

## පළවෙනි පාර විතරක්
1. GitHub එකේ **public** repository එකක් හදලා මේ folder එකේ ඔක්කොම files upload කරන්න (`.github` folder එකත් එක්ක).
2. Signing key එකක් හදන්න (JDK තියෙන computer එකක):

       keytool -genkeypair -v -keystore release.keystore -alias mathra -keyalg RSA -keysize 2048 -validity 10000
       base64 -w0 release.keystore      # Mac: base64 -i release.keystore

3. Repository → Settings → Secrets and variables → Actions වල මේවා දාන්න:
   `KEYSTORE_BASE64`, `STORE_PASSWORD`, `KEY_ALIAS` (mathra), `KEY_PASSWORD`
4. `release.keystore` සහ password එක ආරක්ෂිතව තියාගන්න. ඒක නැති වුණොත් පරණ app එක update කරන්න බෑ. ඒක repository එකට upload කරන්න එපා.

## Release එකක් දාන්න
    git tag v1.0.0
    git push origin v1.0.0

GitHub Actions එකෙන් APK එක build කරලා Releases වලට දානවා.

## Auto update
`app/build.gradle.kts` එකේ `versionCode` සහ `versionName` වැඩි කරන්න (උදා: 2, "1.0.1"), ඊට පස්සේ `v1.0.1` tag එක push කරන්න.
App එක open කරද්දී අලුත් version එක පෙන්නනවා. Download කරලා Install ඔබන්න ඕන (Android විසින් user ගේ අවසරය නැතුව install කරන්න දෙන්නේ නැහැ).

## License
මේක GPL-3.0 code. App එක වෙන අයට දෙනවා නම් source code එකත් දෙන්න ඕන, `LICENSE` සහ `NOTICE` මකන්න බෑ.
